/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jdocument.model.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author juanp
 */
public class PaymentHeaderDocDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String folio;
    private String uuid;
    private String issuedFiscalYear;
    private String cashierShift;
    private String transactionAuthorizer;
    private String appliesDiscount;
    private String appliesSurcharge;
    private String subTotal;
    private String discounts;
    private String surcharges;
    private String total;
    private String receivedAmount;
    private String changeAmount;
    private String bankReference;

    public PaymentHeaderDocDTO() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getIssuedFiscalYear() {
        return issuedFiscalYear;
    }

    public void setIssuedFiscalYear(String issuedFiscalYear) {
        this.issuedFiscalYear = issuedFiscalYear;
    }

    public String getCashierShift() {
        return cashierShift;
    }

    public void setCashierShift(String cashierShift) {
        this.cashierShift = cashierShift;
    }

    public String getTransactionAuthorizer() {
        return transactionAuthorizer;
    }

    public void setTransactionAuthorizer(String transactionAuthorizer) {
        this.transactionAuthorizer = transactionAuthorizer;
    }

    public String getAppliesDiscount() {
        return appliesDiscount;
    }

    public void setAppliesDiscount(String appliesDiscount) {
        this.appliesDiscount = appliesDiscount;
    }

    public String getAppliesSurcharge() {
        return appliesSurcharge;
    }

    public void setAppliesSurcharge(String appliesSurcharge) {
        this.appliesSurcharge = appliesSurcharge;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }

    public String getDiscounts() {
        return discounts;
    }

    public void setDiscounts(String discounts) {
        this.discounts = discounts;
    }

    public String getSurcharges() {
        return surcharges;
    }

    public void setSurcharges(String surcharges) {
        this.surcharges = surcharges;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getReceivedAmount() {
        return receivedAmount;
    }

    public void setReceivedAmount(String receivedAmount) {
        this.receivedAmount = receivedAmount;
    }

    public String getChangeAmount() {
        return changeAmount;
    }

    public void setChangeAmount(String changeAmount) {
        this.changeAmount = changeAmount;
    }

    public String getBankReference() {
        return bankReference;
    }

    public void setBankReference(String bankReference) {
        this.bankReference = bankReference;
    }

    @Override
    public String toString() {
        return "PaymentReceiptDTO{"
                + "id='" + id + '\''
                + ", folio='" + folio + '\''
                + ", uuid='" + uuid + '\''
                + ", issuedFiscalYear='" + issuedFiscalYear + '\''
                + ", cashierShift='" + cashierShift + '\''
                + ", transactionAuthorizer='" + transactionAuthorizer + '\''
                + ", appliesDiscount='" + appliesDiscount + '\''
                + ", appliesSurcharge='" + appliesSurcharge + '\''
                + ", subTotal='" + subTotal + '\''
                + ", discounts='" + discounts + '\''
                + ", surcharges='" + surcharges + '\''
                + ", total='" + total + '\''
                + ", receivedAmount='" + receivedAmount + '\''
                + ", changeAmount='" + changeAmount + '\''
                + ", bankReference='" + bankReference + '\''
                + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentHeaderDocDTO that)) {
            return false;
        }
        return Objects.equals(id, that.id)
                && Objects.equals(folio, that.folio)
                && Objects.equals(uuid, that.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, folio, uuid);
    }
}
