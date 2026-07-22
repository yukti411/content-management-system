/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pages;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author HP
 */
@WebServlet("/layout")
public class LayoutServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    response.setContentType("text/plain;charset=UTF-8");
    PrintWriter out = response.getWriter();

    StringBuilder text = new StringBuilder();
    String direction = "horizontal"; // default now matches DB default

    try (Connection con = DBUtil.getConnection()) {

        try (Statement st2 = con.createStatement();
             ResultSet rs2 = st2.executeQuery("SELECT direction FROM layout_config LIMIT 1")) {
            if (rs2.next()) direction = rs2.getString("direction");
        }
        text.append("direction\t").append(direction).append("\n");

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                "SELECT section_name, bg_color, content FROM layout_config "
                + "WHERE visible = true ORDER BY display_order")) {

            while (rs.next()) {
                text.append(rs.getString("section_name")).append("\t")
                    .append(rs.getString("bg_color")).append("\t")
                    .append(escape(rs.getString("content"))).append("\n");
            }
        }
        out.write(text.toString());

    } catch (Exception e) {
        e.printStackTrace();
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        out.write("direction\thorizontal\n");
    }
    out.flush();
}

private String escape(String value) {
    if (value == null) return "";
    return value.replace("\n", "\\n").replace("\r", "");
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
