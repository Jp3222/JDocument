/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package jsoftware.com.jdocument;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import jsoftware.com.jblue.model.fab.ConnectionFactory;
import jsoftware.com.jblue.utils.TestUtils;
import jsoftware.com.jdocument.model.dto.PaymentDetailDocDTO;
import jsoftware.com.jdocument.model.dto.wrp.ReceiptWrapperDTO;
import jsoftware.com.jdocument.service.PaymentPdfReceiptService;
import jsoftware.com.jdocument.util.FuncSw;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.platf.So;

/**
 *
 * @author juanp
 */
public class JDocument {

    public static void main(String[] args) {

        Path outputPath = FuncSw.getPath(1000);
        if (Files.exists(outputPath)) {
            int overwrite = JOptionPane.showConfirmDialog(
                    null,
                    "El archivo ya existe. ¿Deseas reemplazarlo?",
                    "Confirmar guardado",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (overwrite != JOptionPane.YES_OPTION) {
                return;
            }
        }
        ConnectionFactory.getIntance();
        String taxpayerName = "JUAN PABLO CAMPOS CASASANERO";
        String waterIntakeNumber = "AP00000012";
        String waterIntakeIdentifier = "1";
        LocalDateTime issueDate = LocalDateTime.now();
        LocalDateTime paymentDate = LocalDateTime.now();
        String cashierEmployee = "DAVID CAMPOS TENANGO";
        String paymentNumber = "1";
        String operationNumber = "12";
        String reference = "0012";
        List<PaymentDetailDocDTO> concepts = new ArrayList<>();

        PaymentPdfReceiptService service = new PaymentPdfReceiptService(false, "log");
        try (JDBConnection connection = TestUtils.connection()){
            ReceiptWrapperDTO dto = new ReceiptWrapperDTO();
            service.export(connection, TestUtils.getSystemSession(), dto, outputPath);
            JOptionPane.showMessageDialog(null, "Archivo guardado correctamente en:\n" + outputPath);
        } catch (IOException ex) {
            System.getLogger(JDocument.class.getName())
                    .log(System.Logger.Level.ERROR, "Error al generar el recibo Excel", ex);
            JOptionPane.showMessageDialog(null, "Error al guardar el archivo:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            System.getLogger(JDocument.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }


}
