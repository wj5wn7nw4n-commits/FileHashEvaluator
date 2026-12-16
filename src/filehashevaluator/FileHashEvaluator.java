package filehashevaluator;

import java.nio.file.*;
import java.security.*;
import java.io.*;
import java.util.HexFormat;

public class FileHashEvaluator {
    static String digest(Path file, String algorithm) throws IOException {
        try {
            var md = MessageDigest.getInstance(algorithm);
            try (var stream = new DigestInputStream(Files.newInputStream(file), md)) {
                stream.transferTo(OutputStream.nullOutputStream());
            }
            return HexFormat.of().formatHex(md.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException(algorithm, e);
        }
    }
}
