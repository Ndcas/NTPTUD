package servlets;

import java.io.IOException;
import javax.annotation.Resource;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "MessageDrivenBeanServlet", urlPatterns = {"/MDB"})
public class MessageDrivenBeanServlet extends HttpServlet {

    @Resource(mappedName = "ntptud_dr")
    private Queue destinationResource;

    @Resource(mappedName = "ntptud_cf")
    private ConnectionFactory connectionFactory;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String status = request.getParameter("status");
        if (status != null) {
            switch (status) {
                case "0":
                    request.setAttribute("message", "Hãy nhập đầy đủ");
                    break;
                case "-1":
                    request.setAttribute("message", "Không được nhập toàn khoảng trắng");
                    break;
            }
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("mdb.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String hoTen = request.getParameter("hoTen");
        String email = request.getParameter("email");
        String noiDung = request.getParameter("noiDung");
        if (hoTen == null || email == null || noiDung == null) {
            response.sendRedirect("/MDB?status=0");
            return;
        }
        hoTen = hoTen.trim();
        email = email.trim();
        noiDung = noiDung.trim();
        if (hoTen.isEmpty() || email.isEmpty() || noiDung.isEmpty()) {
            response.sendRedirect("/MDB?status=-1");
            return;
        }
        Connection connection = null;
        Session session = null;
        MessageProducer producer = null;
        try {
            connection = connectionFactory.createConnection();
            session = connection.createSession();
            producer = session.createProducer(destinationResource);
            TextMessage message = session.createTextMessage();
            message.setText("Thêm phản hồi");
            message.setStringProperty("hoTen", hoTen);
            message.setStringProperty("email", email);
            message.setStringProperty("noiDung", noiDung);
            producer.send(message);
        } catch (JMSException ex) {
            System.out.println(ex);
        } finally {
            if (producer != null) {
                try {
                    producer.close();
                } catch (JMSException ex) {
                    System.out.println(ex);
                }
            }
            if (session != null) {
                try {
                    session.close();
                } catch (JMSException ex) {
                    System.out.println(ex);
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (JMSException ex) {
                    System.out.println(ex);
                }
            }
        }
        response.sendRedirect("/");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
