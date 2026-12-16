package filehashevaluator;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            var chooser = new JFileChooser();
            if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
            String[] list = {"SHA-256","MD5","SHA-1","SHA-512","SHA-384"};
            String alg = (String) JOptionPane.showInputDialog(null, "Алгоритм",
                    "Хеш", 3, null, list, list[0]);
            if (alg == null) return;
            try {
                var file = chooser.getSelectedFile().toPath();
                var hash = FileHashEvaluator.digest(file, alg);
                var clip = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
                clip.setContents(new java.awt.datatransfer.StringSelection(hash), null);
                JOptionPane.showMessageDialog(null, new JTextField(hash), alg, 1);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
    }
}
