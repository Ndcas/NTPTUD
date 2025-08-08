package messagedrivenbeans;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;
import utils.Database;

@MessageDriven(activationConfig = {
    @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "ntptud_dr"),
    @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue")
})
public class PhanHoiMDB implements MessageListener {

    public PhanHoiMDB() {
    }

    @Override
    public void onMessage(Message message) {
        TextMessage textMessage = (TextMessage) message;
        Connection connection = null;
        PreparedStatement statement = null;
        try {
            String hoTen = textMessage.getStringProperty("hoTen");
            String email = textMessage.getStringProperty("email");
            String noiDung = textMessage.getStringProperty("noiDung");
            connection = Database.getConnection();
            if (connection == null) {
                return;
            }
            String sql = "insert into PhanHoi(hoTen, email, noiDung) values (?, ?, ?)";
            statement = connection.prepareStatement(sql);
            statement.setString(1, hoTen);
            statement.setString(2, email);
            statement.setString(3, noiDung);
            statement.executeUpdate();
        } catch (Exception ex) {
            System.out.println(ex);
        } finally {
            Database.quickClose(connection, statement, null);
        }
    }

}
