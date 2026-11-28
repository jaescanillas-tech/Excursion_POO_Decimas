package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.conexion.ConexionBD;
import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SQLExcursionDAO implements ExcursionDAO{
    private static final String SELECT_ALL = "SELECT * FROM excursion";
    private static final String INSERT_TK = "INSERT INTO excursion (id_tipo, codigo, participantes, distancia_km, desnivel_metros, guia_bilingue, seguro_incluido) VALUES(1,?,?,?,?,?,?,?)";
    private static final String INSERT_KY = "INSERT INTO excursion (id_tipo, codigo, participantes, distancia_km, duracion_horas) VALUES(2,?,?,?,?,?)";
    private static final String UPDATE_TK = "UPDATE excursion SET codigo = ?, participantes = ?, distancia_km = ?, desnivel_metros = ?, guia_bilingue = ?, seguro_incluido = ? WHERE id = ?";
    private static final String UPDATE_KY = "UPDATE excursion SET codigo = ?, participantes = ?, distancia_km = ?, duracion_horas = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM excursion WHERE id = ?";


    private final ExcursionMapper mapper = new ExcursionMapper();

    @Override
    public List<Excursion> obtenerTodos() throws PersistenciaException {
        List<Excursion> excursions = new ArrayList<>();
        String sql = SELECT_ALL;

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()
        ){
            while (rs.next()) {
                excursions.add(ExcursionMapper.mapear(rs));
            }
            return excursions;
        } catch (SQLException e){
            throw new PersistenciaException("ERROR AL LISTAR EXCURSIONES", e);
        }
    }

    @Override
    public void insertar(Excursion excursion) throws PersistenciaException {
        String sql;

        if (excursion instanceof Trekking) {
            sql = INSERT_TK;
        }else {
            sql = INSERT_KY;
        }

        try(
                Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ){
            ps.setString(1, excursion.getCodigo());
            ps.setInt(2, excursion.getParticipantes());
            ps.setDouble(3, excursion.getDistanciaKm());

            if (excursion instanceof Trekking) {
                Trekking trekking = (Trekking) excursion;
                ps.setDouble(4, trekking.getDesnivelMetros());
                ps.setBoolean(5, trekking.isGuiaBilingue());
                ps.setBoolean(6, trekking.isSeguroIncluido());
            } else {
                Kayak ky = (Kayak) excursion;
                ps.setDouble(4, ky.getDuracionHoras());
            }
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("Error al insertar la excursion: " + e.getMessage(), e);
        }

    }

    @Override
    public void actualizar(Excursion excursion) throws PersistenciaException {
        String sql = (excursion instanceof Trekking) ? UPDATE_TK : UPDATE_KY;

        try(
                Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ){
            ps.setString(1, excursion.getCodigo());
            ps.setInt(2, excursion.getParticipantes());
            ps.setDouble(3, excursion.getDistanciaKm());

            if (excursion instanceof Trekking) {
                Trekking trekking = (Trekking) excursion;
                ps.setDouble(4, trekking.getDesnivelMetros());
                ps.setBoolean(5, trekking.isGuiaBilingue());
                ps.setBoolean(6, trekking.isSeguroIncluido());
            } else {
                Kayak ky = (Kayak) excursion;
                ps.setDouble(4, ky.getDuracionHoras());
            }
            ps.executeUpdate();
        } catch (SQLException e){
            throw new PersistenciaException("Error al actualizar la excursion: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(DELETE);
        ){
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la excursion: " + e.getMessage(), e);
        }
    }

    public  void eliminar (Excursion excursion) throws PersistenciaException {
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(DELETE);
        ){
            ps.setInt(1, excursion.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la excursion: " + e.getMessage(), e);
        }
    }

}
