/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jdocument.model.dto.wrp;

import java.util.ArrayList;
import java.util.List;
import jsoftware.com.jdocument.model.dto.CrossedWaterIntakePaymentsDTO;
import jsoftware.com.jdocument.model.dto.PaymentDetailDocDTO;
import jsoftware.com.jdocument.model.dto.PaymentHeaderDocDTO;

/**
 *
 * @author juanp
 */
public class ReceiptWrapperDTO {

    private int folio;
    private CrossedWaterIntakePaymentsDTO payment;
    private PaymentHeaderDocDTO header;
    private List<PaymentDetailDocDTO> detail;

    public ReceiptWrapperDTO() {
        payment = new CrossedWaterIntakePaymentsDTO();
        header = new PaymentHeaderDocDTO();
        detail = new ArrayList<>();
    }

    public int getFolio() {
        return folio;
    }

    public void setFolio(int folio) {
        this.folio = folio;
    }

    public CrossedWaterIntakePaymentsDTO getPayment() {
        return payment;
    }

    public void setPayment(CrossedWaterIntakePaymentsDTO payment) {
        this.payment = payment;
    }

    public PaymentHeaderDocDTO getHeader() {
        return header;
    }

    public void setHeader(PaymentHeaderDocDTO header) {
        this.header = header;
    }

    public List<PaymentDetailDocDTO> getDetail() {
        return detail;
    }

    public void setDetail(List<PaymentDetailDocDTO> detail) {
        this.detail = detail;
    }

    @Override
    public String toString() {
        return "ReceiptWrapperDTO{" + "header=" + header + ", detail=" + detail + '}';
    }

}
