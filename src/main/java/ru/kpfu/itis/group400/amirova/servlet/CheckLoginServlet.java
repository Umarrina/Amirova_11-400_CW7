package ru.kpfu.itis.group400.amirova.servlet;

import ru.kpfu.itis.group400.amirova.dao.UserDao;
import ru.kpfu.itis.group400.amirova.dao.impl.UserDaoImpl;
import ru.kpfu.itis.group400.amirova.entity.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/checkLogin")
public class CheckLoginServlet extends HttpServlet {

    private UserDao userDao = new UserDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain");
        resp.setCharacterEncoding("UTF-8");
        String login = req.getParameter("login");
        boolean userExists = false;
        for (User user : userDao.getAll()) {
            System.out.println(user.getLogin());
            if (user.getLogin().equalsIgnoreCase(login)) {
                userExists = true;
                break;
            }
        }
        if (userExists) {
            resp.getWriter().write("exist");
        } else {
            resp.getWriter().write("free");
        }
    }
}
