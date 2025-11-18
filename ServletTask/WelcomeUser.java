package ServletTask;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class WelcomeUser extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String s=req.getParameter("email");
        res.getWriter().println("Welcome user :"+s);
        System.out.println("Welcome..."+s);
    }
}
