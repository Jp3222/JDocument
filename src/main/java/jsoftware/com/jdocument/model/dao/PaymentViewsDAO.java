package jsoftware.com.jdocument.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import jsoftware.com.jdocument.model.dto.CrossedWaterIntakePaymentsDTO;
import jsoftware.com.jdocument.model.dto.PaymentDetailDocDTO;
import jsoftware.com.jdocument.model.dto.PaymentHeaderDocDTO;
import jsoftware.com.jutil.db.JDBConnection;

/**
 * DAO de consulta sobre vistas de documentos y pagos en {@code jdocument}.
 *
 * @author juanp
 */
public class PaymentViewsDAO {

    public Optional<CrossedWaterIntakePaymentsDTO> getPayment(JDBConnection connection, int folio) throws SQLException {
        if (connection == null) {
            return Optional.empty();
        }
        String query = """
                       SELECT *
                       FROM vwr_pym_pagos_cruzados_agua_potable
                       WHERE FOLIO = ?
                       """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, folio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(setCrossPayments(rs));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<PaymentHeaderDocDTO> getPaymentHeader(JDBConnection connection, int folio) throws SQLException {
        if (connection == null) {
            return Optional.empty();
        }
        String query = """
                       SELECT *
                       FROM vwr_pym_cabezera_pago
                       WHERE FOLIO = ?
                       """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, folio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(setHeader(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<PaymentDetailDocDTO> getPaymentDetail(JDBConnection connection, int folio) throws SQLException {
        List<PaymentDetailDocDTO> res = new ArrayList<>();
        String query = """
                       SELECT *
                       FROM vwr_pym_detalles_pago
                       WHERE FOLIO = ?
                       """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, folio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    res.add(setDetail(rs));
                }
            }
        }
        return res;
    }

    private CrossedWaterIntakePaymentsDTO setCrossPayments(ResultSet rs) throws SQLException {
        CrossedWaterIntakePaymentsDTO dto = new CrossedWaterIntakePaymentsDTO();
        dto.setFolio(rs.getString("FOLIO"));
        dto.setOperationNumber(rs.getString("NO_OPERACION"));
        dto.setUserName(rs.getString("USUARIO"));
        dto.setPaymentType(rs.getString("TIPO_PAGO"));
        dto.setPaymentMethod(rs.getString("METODO_PAGO"));
        dto.setSequence(rs.getString("SECUENCIA"));
        dto.setFiscalYear(rs.getString("AÑO_FISCAL"));
        dto.setWaterIntakeNumber(rs.getString("NUMERO_TOMA"));
        dto.setRecordId(rs.getString("ID_REGISTRO"));
        dto.setLastPaidYear(rs.getString("ULTIMO_AÑO_PAGADO"));
        dto.setLastPaidMonth(rs.getString("ULTIMO_MES_PAGADO"));
        dto.setLastPaidAmount(rs.getString("ULTIMO_IMPORTE_PAGADO"));
        dto.setPaymentAmount(rs.getString("PAGO"));
        dto.setStatus(rs.getString("ESTATUS"));
        dto.setCommittee(rs.getString("COMITE"));
        dto.setOffice(rs.getString("OFICINA"));
        dto.setAdministration(rs.getString("ADMINISTRACION"));
        dto.setRegisteredByEmployee(rs.getString("EMPLEADO_REGISTRA"));
        dto.setRegistrationDate(rs.getString("FECHA_REGISTRO"));
        dto.setPaymentDate(rs.getString("FECHA_PAGO"));
        return dto;
    }

    private PaymentHeaderDocDTO setHeader(ResultSet rs) throws SQLException {
        PaymentHeaderDocDTO dto = new PaymentHeaderDocDTO();
        dto.setId(rs.getString("ID"));
        dto.setFolio(rs.getString("FOLIO"));
        dto.setUuid(rs.getString("UUID"));
        dto.setIssuedFiscalYear(rs.getString("AÑO_FISCAL_EMITIDO"));
        dto.setCashierShift(rs.getString("TURNO_CAJA"));
        dto.setTransactionAuthorizer(rs.getString("AUTORIZA_TRANSACCION"));
        dto.setAppliesDiscount(rs.getString("APLICA_DESCUENTO"));
        dto.setAppliesSurcharge(rs.getString("APLICA_RECARGO"));
        dto.setSubTotal(rs.getString("SUB_TOTAL"));
        dto.setDiscounts(rs.getString("DESCUENTOS"));
        dto.setSurcharges(rs.getString("RECARGOS"));
        dto.setTotal(rs.getString("TOTAL"));
        dto.setReceivedAmount(rs.getString("RECIBIDO"));
        dto.setChangeAmount(rs.getString("CAMBIO"));
        dto.setBankReference(rs.getString("REFERENCIA_BANCARIA"));
        return dto;
    }

    private PaymentDetailDocDTO setDetail(ResultSet rs) throws SQLException {
        PaymentDetailDocDTO dto = new PaymentDetailDocDTO();
        dto.setId(rs.getString("ID"));
        dto.setFolio(rs.getString("FOLIO"));
        dto.setSequenceNumber(rs.getString("NO"));
        dto.setConcept(rs.getString("CONCEPTO"));
        dto.setDescription(rs.getString("DESCRIPCION"));
        dto.setObservations(rs.getString("OBSERVACIONES"));
        dto.setPeriod(rs.getString("PERIODO"));
        dto.setPaidFiscalYear(rs.getString("AÑO_FISCAL_PAGADO"));
        dto.setUnits(rs.getString("UNIDADES"));
        dto.setPrice(rs.getString("PRECIO"));
        dto.setSubTotal(rs.getString("SUB_TOTAL"));
        dto.setDiscounts(rs.getString("DESCUENTOS"));
        dto.setSurcharges(rs.getString("RECARGOS"));
        dto.setTotal(rs.getString("TOTAL"));
        return dto;
    }
}
