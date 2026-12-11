package jsoftware.com.jdocument.model.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * DTO de transporte en texto plano para PAGOS_CRUZADOS_AGUA_POTABLE.
 */
public class CrossedWaterIntakePaymentsDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String folio;
    private String operationNumber;
    private String userName;
    private String paymentType;
    private String paymentMethod;
    private String sequence;
    private String fiscalYear;
    private String waterIntakeNumber;
    private String recordId;
    private String lastPaidYear;
    private String lastPaidMonth;
    private String lastPaidAmount;
    private String paymentAmount;
    private String status;
    private String committee;
    private String office;
    private String administration;
    private String registeredByEmployee;
    private String registrationDate;
    private String paymentDate;

    public CrossedWaterIntakePaymentsDTO() {
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getOperationNumber() {
        return operationNumber;
    }

    public void setOperationNumber(String operationNumber) {
        this.operationNumber = operationNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getSequence() {
        return sequence;
    }

    public void setSequence(String sequence) {
        this.sequence = sequence;
    }

    public String getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(String fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public String getWaterIntakeNumber() {
        return waterIntakeNumber;
    }

    public void setWaterIntakeNumber(String waterIntakeNumber) {
        this.waterIntakeNumber = waterIntakeNumber;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getLastPaidYear() {
        return lastPaidYear;
    }

    public void setLastPaidYear(String lastPaidYear) {
        this.lastPaidYear = lastPaidYear;
    }

    public String getLastPaidMonth() {
        return lastPaidMonth;
    }

    public void setLastPaidMonth(String lastPaidMonth) {
        this.lastPaidMonth = lastPaidMonth;
    }

    public String getLastPaidAmount() {
        return lastPaidAmount;
    }

    public void setLastPaidAmount(String lastPaidAmount) {
        this.lastPaidAmount = lastPaidAmount;
    }

    public String getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(String paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCommittee() {
        return committee;
    }

    public void setCommittee(String committee) {
        this.committee = committee;
    }

    public String getOffice() {
        return office;
    }

    public void setOffice(String office) {
        this.office = office;
    }

    public String getAdministration() {
        return administration;
    }

    public void setAdministration(String administration) {
        this.administration = administration;
    }

    public String getRegisteredByEmployee() {
        return registeredByEmployee;
    }

    public void setRegisteredByEmployee(String registeredByEmployee) {
        this.registeredByEmployee = registeredByEmployee;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "CrossedWaterIntakePaymentsDTO{"
                + "folio='" + folio + '\''
                + ", operationNumber='" + operationNumber + '\''
                + ", userName='" + userName + '\''
                + ", paymentType='" + paymentType + '\''
                + ", paymentMethod='" + paymentMethod + '\''
                + ", sequence='" + sequence + '\''
                + ", fiscalYear='" + fiscalYear + '\''
                + ", waterIntakeNumber='" + waterIntakeNumber + '\''
                + ", recordId='" + recordId + '\''
                + ", lastPaidYear='" + lastPaidYear + '\''
                + ", lastPaidMonth='" + lastPaidMonth + '\''
                + ", lastPaidAmount='" + lastPaidAmount + '\''
                + ", paymentAmount='" + paymentAmount + '\''
                + ", status='" + status + '\''
                + ", committee='" + committee + '\''
                + ", office='" + office + '\''
                + ", administration='" + administration + '\''
                + ", registeredByEmployee='" + registeredByEmployee + '\''
                + ", registrationDate='" + registrationDate + '\''
                + ", paymentDate='" + paymentDate + '\''
                + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CrossedWaterIntakePaymentsDTO that)) {
            return false;
        }
        return Objects.equals(folio, that.folio)
                && Objects.equals(operationNumber, that.operationNumber)
                && Objects.equals(recordId, that.recordId)
                && Objects.equals(sequence, that.sequence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(folio, operationNumber, recordId, sequence);
    }
}