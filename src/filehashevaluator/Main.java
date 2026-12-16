package filehashevaluator;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            var chooser = new JFileChooser();
            if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
            String alg = "SHA-256";
            try {
                var file = chooser.getSelectedFile().toPath();
                var hash = FileHashEvaluator.digest(file, alg);
                JOptionPane.showMessageDialog(null, new JTextField(hash), alg, 1);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        });
    }
}
