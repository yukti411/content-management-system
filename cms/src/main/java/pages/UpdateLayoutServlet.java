/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author HP
 */
@WebServlet("/updateLayout")
public class UpdateLayoutServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param req servlet request
     * @param resp servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
          String section = req.getParameter("section");
        String visible = req.getParameter("visible");   // "true" or "false"
        String order = req.getParameter("order");
        String bgColor = req.getParameter("bgColor");
        String content = req.getParameter("content");
        String direction = req.getParameter("direction");
        
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "UPDATE layout_config SET visible=?, display_order=?, bg_color=?, content=? " +
                 "WHERE section_name=?")) {

            ps.setBoolean(1, Boolean.parseBoolean(visible));
            ps.setInt(2, Integer.parseInt(order));
            ps.setString(3, bgColor);
            ps.setString(4, content);
            ps.setString(5, section);
            ps.executeUpdate();
            
             if (direction != null && !direction.isEmpty()) {
                try (PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE layout_config SET direction=?")) {
                    ps2.setString(1, direction);
                    ps2.executeUpdate();
                }
            }
 

        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.sendRedirect("admin.html");
    }


    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
