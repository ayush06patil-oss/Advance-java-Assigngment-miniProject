@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        if ("admin".equals(user) && "1234".equals(pass)) {
            req.setAttribute("name", user);
            req.getRequestDispatcher("/welcome").forward(req, resp); // success
        } else {
            req.setAttribute("error", "Invalid username or password");
            req.getRequestDispatcher("/login.jsp").forward(req, resp); // back to form
        }
    }
}