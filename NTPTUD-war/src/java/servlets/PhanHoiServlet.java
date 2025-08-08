package servlets;

import java.io.IOException;
import java.util.ArrayList;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import models.PhanHoi;
import sessionbeans.PhanHoiSBLocal;

@WebServlet(name = "PhanHoiServlet", urlPatterns = {"/"})
public class PhanHoiServlet extends HttpServlet {

    @EJB
    private PhanHoiSBLocal phanHoiSB;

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
        ArrayList<PhanHoi> phanHoi = phanHoiSB.find();
        request.setAttribute("phanHoi", phanHoi);
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String hoTen = request.getParameter("hoTen");
        String email = request.getParameter("email");
        String noiDung = request.getParameter("noiDung");
        if (hoTen == null || email == null || noiDung == null) {
            response.sendRedirect("/?status=0");
            return;
        }
        hoTen = hoTen.trim();
        email = email.trim();
        noiDung = noiDung.trim();
        if (hoTen.isEmpty() || email.isEmpty() || noiDung.isEmpty()) {
            response.sendRedirect("/?status=-1");
            return;
        }
        phanHoiSB.add(hoTen, email, noiDung);
        response.sendRedirect("/");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
