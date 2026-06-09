import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Lista de Empleados</title></head>");
            out.println("<body>");
            out.println("<h1 style='color: #2c3e50;'>Empleados Registrados en la Empresa</h1>");
            out.println("<table border='1' cellpadding='10'><tr><th>ID</th><th>Nombre</th><th>Departamento</th></tr>");

          
            try (Connection conn = Database.getConnection();
                 PreparedStatement ps = conn.prepareStatement("SELECT id, nombre, departamento FROM empleados");
                 ResultSet rs = ps.executeQuery()) {
                
               
                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("id") + "</td>");
                    out.println("<td>" + rs.getString("nombre") + "</td>");
                    out.println("<td>" + rs.getString("departamento") + "</td>");
                    out.println("</tr>");
                }
                
            } catch (SQLException e) {
                out.println("<p style='color:red;'>Error al leer la base de datos: " + e.getMessage() + "</p>");
            }

            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
