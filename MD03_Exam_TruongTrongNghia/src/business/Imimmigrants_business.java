package business;

import entity.Imimmigrants;
import util.ConnectionDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Imimmigrants_business {
    public static List<Imimmigrants> findAll(){
        Connection conn = null;
        CallableStatement stmt = null;
        List<Imimmigrants> imimmigrants = null;
        try {
            conn = ConnectionDatabase.getConnection();
            stmt = conn.prepareCall("{call db_get_all_imimmigrants()}");
            ResultSet rs = stmt.executeQuery();
            imimmigrants = new ArrayList<>();
            while (rs.next()){
                Imimmigrants imimmigrant = new Imimmigrants();
                imimmigrant.setIdenn_id(rs.getInt("idenn_id"));
                imimmigrant.setFull_name(rs.getString("full_name"));
                imimmigrant.setGender(rs.getBoolean("gender"));
                imimmigrant.setBirtrthday(rs.getDate("birtrthday"));
                imimmigrant.setNationality(rs.getString("nationality"));
                imimmigrant.setImmigrant__date(rs.getDate("immigrant__date"));
                imimmigrant.setAccom_status(rs.getInt("accom_status"));
                imimmigrants.add(imimmigrant);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDatabase.closeConnectioon(conn);
        }
        return  imimmigrants;
    }

    public static boolean addImimmigrant(Imimmigrants imimmigrants){
        Connection conn = null;
        CallableStatement stmt = null;
        try{
            conn = ConnectionDatabase.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call db_add_imimmigrants(?,?,?,?,?,?)}");
            stmt.setString(1,imimmigrants.getFull_name());
            stmt.setBoolean(2,imimmigrants.getGender());
            stmt.setDate(3, new java.sql.Date(imimmigrants.getBirtrthday().getTime()));
            stmt.setString(4,imimmigrants.getNationality());
            stmt.setDate(5,new java.sql.Date(imimmigrants.getImmigrant__date().getTime()));
            stmt.setInt(6,imimmigrants.getAccom_status());
            stmt.executeUpdate();
            conn.commit();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDatabase.closeConnectioon(conn);
        }
    }

    public static boolean updateImimmigrant(Imimmigrants imimmigrants){
        Connection conn = null;
        CallableStatement stmt = null;
        try{
            conn = ConnectionDatabase.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call db_update_imimmigrants(?,?,?,?,?,?,?)}");
            stmt.setInt(1,imimmigrants.getIdenn_id());
            stmt.setString(2,imimmigrants.getFull_name());
            stmt.setBoolean(3,imimmigrants.getGender());
            stmt.setDate(4, new java.sql.Date(imimmigrants.getBirtrthday().getTime()));
            stmt.setString(5,imimmigrants.getNationality());
            stmt.setDate(6,new java.sql.Date(imimmigrants.getImmigrant__date().getTime()));
            stmt.setInt(7,imimmigrants.getAccom_status());
            stmt.executeUpdate();
            conn.commit();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDatabase.closeConnectioon(conn);
        }
    }
}
