import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name  = req.getParameter("name");
        String email = req.getParameter("email");
        HttpSession session = req.getSession();
        session.setAttribute("userName",name);
        session.setAttribute("userEmail",email);

        String encodeName = URLEncoder.encode(name, StandardCharsets.UTF_8.toString());//data ko encode kar rahe ho directly data nhi dal rahe ho
        System.out.println(encodeName);
        Cookie cookie = new Cookie("user",encodeName);
        cookie.setMaxAge(60*60);//1hr
        resp.addCookie(cookie);
        //login servlet se maine cookie nikali
        // redirect to welcome servlet
        resp.sendRedirect("Welcome");
    }
}
