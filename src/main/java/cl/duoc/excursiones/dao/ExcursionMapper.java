package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ExcursionMapper {

    public static Excursion mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int tipo = rs.getInt("id_tipo");
        String codigo = rs.getString("codigo");
        int participantes = rs.getInt("participantes");
        double distanciaKm = rs.getDouble("distancia_km");

        Excursion excursion;

        if (tipo == 1) {
            double desnivelMetros = rs.getDouble("desnivel_metros");
            boolean guiaBilingue = rs.getBoolean("guia_bilingue");
            boolean seguroIncluido = rs.getBoolean("seguro_incluido");

            Trekking trekking = new Trekking(
                    codigo, participantes, distanciaKm, desnivelMetros, guiaBilingue, seguroIncluido
            );

            trekking.setSeguroIncluido(seguroIncluido);
            excursion = trekking;

        } else if (tipo == 2) {
            double duracionHoras = rs.getDouble("duracion_horas");

            Kayak kayak = new Kayak(
                    codigo, participantes, distanciaKm, duracionHoras
            );
            excursion = kayak;

        } else {
            throw new SQLException("Tipo de Excursion desconocido en DB: id_tipo = " + tipo);
        }
        excursion.setId(id);
        return excursion;
    }
}