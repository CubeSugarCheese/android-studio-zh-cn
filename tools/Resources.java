import com.google.gson.Gson;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/** Read and verify resource bundles using the same escaping rules as the IDE. */
class Resources {
    static Properties read(ZipFile file, String name) throws IOException {
        var props = new Properties();
        var entry = file.getEntry(name);
        if (entry != null) {
            try (var input = new InputStreamReader(file.getInputStream(entry), StandardCharsets.UTF_8)) {
                props.load(input);
            }
        }
        return props;
    }

    static Map<String, Path> indexStudioBundles(Path studioHome) throws IOException {
        var index = new HashMap<String, Path>();
        for (String rootName : List.of("lib", "plugins")) {
            Path root = studioHome.resolve(rootName);
            if (!Files.isDirectory(root)) {
                continue;
            }
            try (var stream = Files.walk(root)) {
                for (Path jarPath : stream.filter(p -> p.toString().endsWith(".jar")).sorted().toList()) {
                    try (var jar = new ZipFile(jarPath.toFile())) {
                        Enumeration<? extends ZipEntry> entries = jar.entries();
                        while (entries.hasMoreElements()) {
                            String entryName = entries.nextElement().getName();
                            if (entryName.endsWith(".properties") && !index.containsKey(entryName)) {
                                index.put(entryName, jarPath);
                            }
                        }
                    } catch (IOException ignored) {
                        // Skip unreadable or non-standard jars
                    }
                }
            }
        }
        return index;
    }

    public static void main(String[] args) throws IOException {
        if (args[0].equals("verify")) {
            var expected = JsonParser.parseString(Files.readString(Path.of(args[1]))).getAsJsonObject();
            int count = 0;
            try (var jar = new ZipFile(args[2])) {
                for (var entry : expected.entrySet()) {
                    var props = read(jar, entry.getKey());
                    for (var kv : entry.getValue().getAsJsonObject().entrySet()) {
                        if (!kv.getValue().getAsString().equals(props.get(kv.getKey()))) {
                            throw new IOException(entry.getKey() + " / " + kv.getKey());
                        }
                        count++;
                    }
                }
            }
            System.out.printf("Verified %d bundles, %d keys%n", expected.size(), count);
            return;
        }

        Path studioHome = Path.of(args[0]);
        Path baseJarPath = Path.of(args[1]);
        Path outputPath = Path.of(args[2]);
        boolean strict = args.length > 3 && args[3].equals("--strict");

        var sources = new TreeMap<String, List<String>>();
        for (var row : Files.readAllLines(Path.of("translations/bundles.tsv"))) {
            if (row.isBlank()) {
                continue;
            }
            String[] pair = row.split("\t", 2);
            sources.computeIfAbsent(pair[0], key -> new ArrayList<>()).add(pair[1]);
        }

        var en = new TreeMap<String, Properties>();
        var zh = new TreeMap<String, Properties>();
        var resolvedPaths = new TreeMap<String, String>();
        var missingNames = new ArrayList<String>();
        Map<String, Path> fullIndex = null;

        try (var base = new ZipFile(baseJarPath.toFile())) {
            for (var source : sources.entrySet()) {
                Path jarPath = studioHome.resolve(source.getKey());
                if (Files.isRegularFile(jarPath)) {
                    try (var file = new ZipFile(jarPath.toFile())) {
                        for (var name : source.getValue()) {
                            if (file.getEntry(name) != null) {
                                en.put(name, read(file, name));
                                zh.put(name, read(base, name));
                                resolvedPaths.put(name, source.getKey());
                            } else {
                                missingNames.add(name);
                            }
                        }
                    }
                } else {
                    missingNames.addAll(source.getValue());
                }
            }

            if (!missingNames.isEmpty()) {
                if (strict) {
                    throw new IOException("Missing bundle(s) in strict mode: " + missingNames);
                }
                fullIndex = indexStudioBundles(studioHome);
                int relocated = 0;
                int skipped = 0;
                for (String name : missingNames) {
                    Path movedJar = fullIndex.get(name);
                    if (movedJar != null) {
                        try (var file = new ZipFile(movedJar.toFile())) {
                            en.put(name, read(file, name));
                            zh.put(name, read(base, name));
                            resolvedPaths.put(name, studioHome.relativize(movedJar).toString().replace('\\', '/'));
                            relocated++;
                        }
                    } else {
                        skipped++;
                    }
                }
                if (relocated > 0 || skipped > 0) {
                    System.out.printf(
                        "Cross-version bundle resolution: %d relocated, %d absent/skipped%n",
                        relocated,
                        skipped
                    );
                }
            }

            // In non-strict mode, also pick up new bundles present in both BASE_JAR and STUDIO_HOME
            if (!strict) {
                Set<String> extraCandidates = new HashSet<>();
                Enumeration<? extends ZipEntry> baseEntries = base.entries();
                while (baseEntries.hasMoreElements()) {
                    String entryName = baseEntries.nextElement().getName();
                    if (entryName.endsWith(".properties") && !en.containsKey(entryName)) {
                        extraCandidates.add(entryName);
                    }
                }
                if (!extraCandidates.isEmpty() && fullIndex != null) {
                    int discovered = 0;
                    for (String name : extraCandidates) {
                        Path jarPath = fullIndex.get(name);
                        if (jarPath != null) {
                            try (var file = new ZipFile(jarPath.toFile())) {
                                en.put(name, read(file, name));
                                zh.put(name, read(base, name));
                                resolvedPaths.put(name, studioHome.relativize(jarPath).toString().replace('\\', '/'));
                                discovered++;
                            }
                        }
                    }
                    if (discovered > 0) {
                        System.out.printf("Discovered %d additional bundle(s) for target Studio%n", discovered);
                    }
                }
            }
        }

        if (en.isEmpty()) {
            throw new IOException("No resource bundles found under " + studioHome);
        }
        Files.writeString(outputPath, new Gson().toJson(List.of(en, zh, resolvedPaths)));
    }
}
