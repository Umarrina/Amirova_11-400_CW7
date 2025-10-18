package ru.kpfu.itis.group400.amirova.servlet;

import ru.kpfu.itis.group400.amirova.dao.UserDao;
import ru.kpfu.itis.group400.amirova.dao.impl.UserDaoImpl;
import ru.kpfu.itis.group400.amirova.entity.User;
import ru.kpfu.itis.group400.amirova.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;

@WebServlet(name = "SignUp", urlPatterns = "/sign_up")
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class SignUpServlet extends HttpServlet {

    public UserDao userDao = new UserDaoImpl();
    public static final String FILE_PREFIX = "profilePhoto";
    public static final int DIRECTORIES_COUNT = 100;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher("sign_up.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // registration
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        String name = req.getParameter("name");
        String lastName = req.getParameter("lastName");

        String webappPath = getServletContext().getRealPath("/");
        String profilePhotoPath = webappPath + FILE_PREFIX;

        Part part = req.getPart("file");

        if (checkType(part, req, resp)) {
            String filename = Paths.get(part.getSubmittedFileName()).getFileName().toString();

            String relativePath = Math.abs(filename.hashCode() % DIRECTORIES_COUNT) + "/" + filename;
            String fullPath = profilePhotoPath + File.separator + relativePath;

            File file = new File(fullPath);

            InputStream content = part.getInputStream();
            file.getParentFile().mkdirs();
            file.createNewFile();
            FileOutputStream outputStream = new FileOutputStream(file);
            byte[] buffer = new byte[content.available()];
            content.read(buffer);
            outputStream.write(buffer);
            outputStream.close();

            boolean userExists = false;
            for (User user : userDao.getAll()) {
                if (user.getLogin().equalsIgnoreCase(login)) {
                    userExists = true;
                    break;
                }
            }

            if (userExists) {
                req.getRequestDispatcher("sign_up.ftl").forward(req, resp);
            } else {
                userDao.save(new User(name, lastName, login, PasswordUtil.encrypt(password), relativePath));
                resp.sendRedirect("/login");
            }
        }

    }

    public boolean checkType(Part part, HttpServletRequest req,  HttpServletResponse resp) throws ServletException, IOException {
        String contentType = part.getContentType();
        Set<String> allowedTypes = Set.of("image/jpeg", "image/png", "image/gif");
        if (!allowedTypes.contains(contentType)) {
            req.setAttribute("error", "Разрешены только изображения (JPEG, PNG, GIF)");
            req.getRequestDispatcher("sign_up.ftl").forward(req, resp);
            return false;
        }
        return true;
    }
}