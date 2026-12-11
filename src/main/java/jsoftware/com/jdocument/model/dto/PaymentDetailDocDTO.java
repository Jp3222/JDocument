/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jdocument.model.dto;

import java.io.Serializable;
import java.util.Objects;


/**
 * DTO en texto plano para partidas o líneas de detalle de un pago.
 */
public class PaymentDetailDocDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String folio;
    private String sequenceNumber;
    private String concept;
    private String description;
    private String observations;
    private String period;
    private String paidFiscalYear;
    private String units;
    private String price;
    private String subTotal;
    private String discounts;
    private String surcharges;
    private String total;

    public PaymentDetailDocDTO() {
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

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getConcept() {
        return concept;
    }

    public void setConcept(String concept) {
        this.concept = concept;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public String getPaidFiscalYear() {
        return paidFiscalYear;
    }

    public void setPaidFiscalYear(String paidFiscalYear) {
        this.paidFiscalYear = paidFiscalYear;
    }

    public String getUnits() {
        return units;
    }

    public void setUnits(String units) {
        this.units = units;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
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

    @Override
    public String toString() {
        return "PaymentDetailItemDTO{"
                + "id='" + id + '\''
                + ", folio='" + folio + '\''
                + ", sequenceNumber='" + sequenceNumber + '\''
                + ", concept='" + concept + '\''
                + ", description='" + description + '\''
                + ", observations='" + observations + '\''
                + ", period='" + period + '\''
                + ", paidFiscalYear='" + paidFiscalYear + '\''
                + ", units='" + units + '\''
                + ", price='" + price + '\''
                + ", subTotal='" + subTotal + '\''
                + ", discounts='" + discounts + '\''
                + ", surcharges='" + surcharges + '\''
                + ", total='" + total + '\''
                + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentDetailDocDTO that)) {
            return false;
        }
        return Objects.equals(id, that.id)
                && Objects.equals(folio, that.folio)
                && Objects.equals(sequenceNumber, that.sequenceNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, folio, sequenceNumber);
    }
}
