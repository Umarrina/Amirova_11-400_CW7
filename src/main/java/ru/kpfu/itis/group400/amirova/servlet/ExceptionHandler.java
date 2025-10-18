package ru.kpfu.itis.group400.amirova.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/handle")
public class ExceptionHandler extends HttpServlet {



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        handle(req, resp);
    }

    private void handle(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Throwable throwable = (Throwable)req.getAttribute("javax.servlet.error.exception");
        Integer code = (Integer)req.getAttribute("javax.servlet.error.status_code");
        String uri = (String) req.getAttribute("javax.servlet.error.request_uri");

        req.setAttribute("status_code", code);
        req.setAttribute("uri", uri == null ? "" : uri);
        if (code == 500) {
            req.setAttribute("message", throwable.getMessage());
        }

        req.getRequestDispatcher("exception.ftl").forward(req, resp);
    }
}
