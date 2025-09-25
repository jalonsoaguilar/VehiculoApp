package com.garage.persistence;

import com.garage.model.Vehicle;
import java.sql.*;
import java.util.*;

/**
 * VehiculoDAO realiza operaciones CRUD sobre la tabla vehiculos.
 */
public class VehiculoDAO {
    private final Connection con;

    /**
     * Inicializa con una conexión JDBC ya creada.
     * @param con conexión activa a MySQL
     */
    public VehiculoDAO (Connection con) {
        this.con = con;
    }

    /**
     * Busca todos los vehículos en la base de datos.
     * @return Lista de Vehiculo o lista vacía.
     * @throws SQLException si hay error de conexión BID.
     */
    public List<Vehicle> listar() throws SQLException {
        List<Vehicle> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Vehicle v = new Vehicle(
                    rs.getInt("id"),
                    rs.getString("plate"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getString("color"),
                    rs.getString("owner")
                );
                lista.add(v);
            }
        } catch (SQLException ex) {
            System.err.println("Error al listar vehículos: " + ex.getMessage());
            throw ex;
        }
        return lista;
    }

    /**
     * Busca un vehículo por ID.
     * @param id
     * @return 
     * @throws java.sql.SQLException
     */
    public Vehicle buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM vehicles WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Vehicle(
                    rs.getInt("id"),
                    rs.getString("plate"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getInt("year"),
                    rs.getString("color"),
                    rs.getString("owner")
                );
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar vehículo por id: " + ex.getMessage());
            throw ex;
        }
        return null;
    }

    /**
     * Verifica si ya existe una placa registrada. Útil para reglas de negocio.
     * @param placa placa a buscar
     * @return true si existe, false si no
     * @throws java.sql.SQLException
     */
    public boolean existePlaca(String placa) throws SQLException {
        String sql = "SELECT COUNT(*) FROM vehicles WHERE plate=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, placa);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException ex) {
            System.err.println("Error al verificar placa: " + ex.getMessage());
            throw ex;
        }
        return false;
    }

    /**
     * Agrega un nuevo vehículo si la placa no existe. Lanzar SQLException si falla.
     * @param v
     * @throws java.sql.SQLException
     */
public void agregar(Vehicle v) throws SQLException {
    // La consulta debe incluir el campo 'anio'
    String sql = "INSERT INTO vehicles (plate, brand, model, year, owner, color) VALUES (?, ?, ?, ?, ?, ?)"; 

    try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, v.getPlate()); // <- Usa getPlate()
        ps.setString(2, v.getBrand()); // <- Usa getBrand()
        ps.setString(3, v.getModel()); // <- Usa getModel()
        ps.setInt(4, v.getYear());    // <- Agrega el año
        ps.setString(5, v.getOwner()); // <- Usa getOwner()
        ps.setString(6, v.getColor()); // <- Usa getColor()
        ps.executeUpdate();
    } catch (SQLException ex) {
        System.err.println("Error al agregar vehículo: " + ex.getMessage());
        throw ex;
    }
}

    /** Actualiza todos los datos de un vehículo existente por id.
     * @param v
     * @throws java.sql.SQLException */
    public void actualizar(Vehicle v) throws SQLException {
        String sql = "UPDATE vehicles SET plate=?, brand=?, model=?, color=?, owner=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getPlate());
            ps.setString(2, v.getBrand());
            ps.setString(3, v.getModel());
            ps.setString(4, v.getColor());
            ps.setString(5, v.getOwner());
            ps.setInt(6, v.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al actualizar vehículo: " + ex.getMessage());
            throw ex;
        }
    }

    /** Borra un vehículo por id.
     * @param id
     * @throws java.sql.SQLException */
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM vehicles WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al eliminar vehículo: " + ex.getMessage());
            throw ex;
        }
    }
}