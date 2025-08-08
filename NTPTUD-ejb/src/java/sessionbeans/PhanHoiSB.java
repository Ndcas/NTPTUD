package sessionbeans;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.ejb.Stateless;
import models.PhanHoi;
import utils.Database;

@Stateless
public class PhanHoiSB implements PhanHoiSBLocal {

    @Override
    public PhanHoi add(String hoTen, String email, String noiDung) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet rs = null;
        PhanHoi result = new PhanHoi();
        result.setHoTen(hoTen);
        result.setEmail(email);
        result.setNoiDung(noiDung);
        try {
            connection = Database.getConnection();
            if (connection == null) {
                return null;
            }
            String sql = "insert into PhanHoi(hoTen, email, noiDung) values (?, ?, ?)";
            statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, hoTen);
            statement.setString(2, email);
            statement.setString(3, noiDung);
            statement.executeUpdate();
            rs = statement.getGeneratedKeys();
            if (rs.next()) {
                result.setMaPhanHoi(rs.getInt(1));
            }
        } catch (SQLException ex) {
            System.out.println(ex);
            return null;
        } finally {
            Database.quickClose(connection, statement, rs);
        }
        return result;
    }

    public ArrayList<PhanHoi> find() {
        Connection connection = null;
        Statement statement = null;
        ResultSet rs = null;
        ArrayList<PhanHoi> result = new ArrayList<PhanHoi>();
        try {
            connection = Database.getConnection();
            statement = connection.createStatement();
            String sql = "select * from PhanHoi";
            rs = statement.executeQuery(sql);
            while (rs.next()) {
                PhanHoi phanHoi = new PhanHoi();
                phanHoi.setMaPhanHoi(rs.getInt("maPhanHoi"));
                phanHoi.setHoTen(rs.getString("hoTen"));
                phanHoi.setEmail(rs.getString("email"));
                phanHoi.setNoiDung(rs.getString("noiDung"));
                result.add(phanHoi);
            }
        } catch (SQLException ex) {
            System.out.println(ex);
            return null;
        } finally {
            Database.quickClose(connection, statement, rs);
        }
        return result;
    }
}
