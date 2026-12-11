/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jdocument.util;

import java.io.File;
import java.nio.file.Path;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import jsoftware.com.jutil.platf.So;

/**
 *
 * @author juanp
 */
public class FuncSw {

    public static Path getPath(int no) {
        FileNameExtensionFilter pdfFilter = new FileNameExtensionFilter("Documento PDF (*.pdf)", "pdf");
        FileNameExtensionFilter txtFilter = new FileNameExtensionFilter("Texto plano (*.txt)", "txt");
        FileNameExtensionFilter xlsxFilter = new FileNameExtensionFilter("Libro de Excel (*.xlsx)", "xlsx");

        JFileChooser fileChooser = new JFileChooser(So.USER_HOME);
        fileChooser.setDialogTitle("Guardar formato de pago");
        fileChooser.addChoosableFileFilter(pdfFilter);
        fileChooser.addChoosableFileFilter(txtFilter);
        fileChooser.addChoosableFileFilter(xlsxFilter);
        fileChooser.setFileFilter(pdfFilter);
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.setSelectedFile(new File(So.USER_HOME, "Recibo_Pago_" + no + ".pdf"));

        int option = fileChooser.showSaveDialog(null);
        if (option != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File selectedFile = fileChooser.getSelectedFile();
        String ext = resolveExtension(selectedFile, fileChooser.getFileFilter());
        Path outputPath = ensureExtension(selectedFile.toPath(), ext);
        return outputPath;
    }

    private static String resolveExtension(File file, javax.swing.filechooser.FileFilter activeFilter) {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".pdf")) {
            return "pdf";
        }
        if (name.endsWith(".txt")) {
            return "txt";
        }
        if (name.endsWith(".xlsx")) {
            return "xlsx";
        }
        if (activeFilter instanceof FileNameExtensionFilter filter && filter.getExtensions().length > 0) {
            return filter.getExtensions()[0].toLowerCase();
        }
        return "pdf";
    }

    private static Path ensureExtension(Path path, String ext) {
        String suffix = "." + ext;
        if (!path.toString().toLowerCase().endsWith(suffix)) {
            return path.resolveSibling(path.getFileName() + suffix);
        }
        return path;
    }
}
