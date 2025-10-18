package ru.kpfu.itis.group400.amirova.servlet;

import ru.kpfu.itis.group400.amirova.dao.UserDao;
import ru.kpfu.itis.group400.amirova.dao.impl.UserDaoImpl;
import ru.kpfu.itis.group400.amirova.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;

@WebServlet(name = "MainServlet", urlPatterns = "/main")
public class MainServlet extends HttpServlet {

    UserDao userDao = new UserDaoImpl();

    public static final String FILE_PREFIX = "profilePhoto";

    @Override
    protected void doGet(HttpServletRequest req,  HttpServletResponse resp) throws IOException, ServletException {
        // we use false to avoid creating a new session.
        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect("login");
            return;
        }

        String sessionUser =  (String) session.getAttribute("user");
        String sessionId = session.getId();

        String cookieUser = "";
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("user".equalsIgnoreCase(cookie.getName())) {
                    cookieUser = cookie.getValue();
                }
            }
        }

        User user = userDao.getByLogin(sessionUser);
        String path = user.getImagePath();

        req.setAttribute("sessionUser", sessionUser);
        req.setAttribute("sessionId", sessionId);
        req.setAttribute("sessionCookie", cookieUser);
        req.setAttribute("image", FILE_PREFIX + File.separator + path);

        req.getRequestDispatcher("main.ftl").forward(req, resp);
    }
}
