package filehashevaluator;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.*;
import java.io.File;
import java.util.List;

public class FileHashEvaluator_DragAndDrop extends JFrame {
    static final String[] TYPES = {"SHA-256", "MD5", "SHA-1", "SHA-512", "SHA-384"};
    final JComboBox<String> algorithms = new JComboBox<>(TYPES);
    final JLabel zone = new JLabel("Перетащите файл сюда", JLabel.CENTER);
    final JTextArea result = new JTextArea(3, 64);
    final JButton browse = new JButton("Выбрать файл…");
    boolean busy;

    public FileHashEvaluator_DragAndDrop() {
        super("FileHashEvaluator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        var bar = new JPanel();
        bar.add(new JLabel("Алгоритм"));
        bar.add(algorithms);
        bar.add(browse);
        add(bar, BorderLayout.NORTH);
        zone.setBorder(BorderFactory.createDashedBorder(Color.GRAY));
        zone.setPreferredSize(new Dimension(560, 130));
        add(zone);
        result.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        result.setEditable(false);
        result.setLineWrap(true);
        add(result, BorderLayout.SOUTH);
        browse.addActionListener(e -> {
            var dialog = new JFileChooser();
            if (dialog.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
                compute(dialog.getSelectedFile());
        });
        zone.setTransferHandler(new TransferHandler() {
            public boolean canImport(TransferSupport s) {
                return !busy && s.isDataFlavorSupported(DataFlavor.javaFileListFlavor);
            }

            public boolean importData(TransferSupport s) {
                if (!canImport(s)) return false;
                try {
                    var files = (List<?>) s.getTransferable()
                            .getTransferData(DataFlavor.javaFileListFlavor);
                    if (files.size() != 1) {
                        zone.setText("Выберите один файл");
                        return false;
                    }
                    compute((File) files.get(0));
                    return true;
                } catch (Exception ex) {
                    zone.setText("Не удалось принять файл");
                    return false;
                }
            }
        });
        pack();
        setLocationRelativeTo(null);
    }

    void compute(File file) {
        if (busy) return;
        busy = true;
        algorithms.setEnabled(false);
        browse.setEnabled(false);
        result.setText("");
        zone.setText("Вычисление…");
        String alg = (String) algorithms.getSelectedItem();
        new SwingWorker<String, Void>() {
            protected String doInBackground() throws Exception {
                return FileHashEvaluator.digest(file.toPath(), alg);
            }
            protected void done() {
                try {
                    String hash = get();
                    result.setText(hash);
                    var clip = Toolkit.getDefaultToolkit().getSystemClipboard();
                    clip.setContents(new StringSelection(hash), null);
                    zone.setText(file.getName() + "  •  Хеш скопирован");
                } catch (Exception ex) {
                    zone.setText(result.getText().isEmpty()
                            ? "Ошибка чтения файла" : "Скопируйте хеш вручную");
                } finally {
                    busy = false;
                    algorithms.setEnabled(true);
                    browse.setEnabled(true);
                }
            }
        }.execute();
    }
}
