package mhung.chuong6_2;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
public class SurveyServlet extends HttpServlet  {
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        // lay du lieu tu form
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String contact = request.getParameter("contact");
        String heardFrom = request.getParameter("heardFrom"); // đúng với name trong form
        String updates = request.getParameter("updates");     // checkbox
        // gan vao bean
        Survey survey = new Survey();
        survey.setFirstName(firstName);
        survey.setLastName(lastName);
        survey.setEmail(email);
        survey.setContact(contact);
        survey.setHeardFrom(heardFrom);
        survey.setUpdate(updates != null ? "Yes" : "No");
        // Gửi lên request scope
        request.setAttribute("survey", survey);
        // Forward sang thanks.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
