package filehashevaluator;

import java.nio.file.*;

public class Check {
    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("hash", ".txt");
        try {
            Files.writeString(file, "abc");
            String[] types = FileHashEvaluator_DragAndDrop.TYPES;
            int[] sizes = {64,32,40,128,96};
            for (int i = 0; i < sizes.length; i++) {
                String s = FileHashEvaluator.digest(file, types[i]);
                assert s.length() == sizes[i];
                System.out.println(types[i] + " " + s);
            }
            assert FileHashEvaluator.digest(file, "SHA-256").equals(
                "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad");
        } finally {
            Files.delete(file);
        }
    }
}
