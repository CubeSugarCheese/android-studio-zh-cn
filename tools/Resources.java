import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import com.google.gson.Gson;
import com.google.gson.JsonParser;

/** Read and verify bundles using the same escaping rules as the IDE. */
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
    public static void main(String[] args) throws IOException {
        if (args[0].equals("verify")) {
            var expected = JsonParser.parseString(Files.readString(Path.of(args[1]))).getAsJsonObject();
            int count = 0;
            try (var jar = new ZipFile(args[2])) {
                for (var entry : expected.entrySet()) {
                    var props = read(jar, entry.getKey());
                    for (var kv : entry.getValue().getAsJsonObject().entrySet()) {
                        if (!kv.getValue().getAsString().equals(props.get(kv.getKey())))
                            throw new IOException(entry.getKey() + " / " + kv.getKey());
                        count++;
                    }
                }
            }
            System.out.printf("Verified %d bundles, %d keys%n", expected.size(), count);
            return;
        }
        var sources = new TreeMap<String, List<String>>();
        for (var row : Files.readAllLines(Path.of("translations/bundles.tsv"))) {
            String[] pair = row.split("\t", 2);
            sources.computeIfAbsent(pair[0], key -> new ArrayList<>()).add(pair[1]);
        }
        var en = new TreeMap<String, Properties>();
        var zh = new TreeMap<String, Properties>();
        try (var base = new ZipFile(args[1])) {
            for (var source : sources.entrySet()) {
                try (var file = new ZipFile(Path.of(args[0],source.getKey()).toFile())) {
                    for (var name : source.getValue()) {
                        if (file.getEntry(name) == null) throw new IOException("Missing bundle " + name);
                        en.put(name,read(file,name));
                        zh.put(name,read(base,name));
                    }
                }
            }
        }
        Files.writeString(Path.of(args[2]), new Gson().toJson(List.of(en,zh)));
    }
}
