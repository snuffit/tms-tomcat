package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@WebServlet("/load-book")
@MultipartConfig(maxFileSize = 1024 * 1024 * 10)
public class LoadBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        Part filePart = req.getPart("file");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        String appPath = getServletContext().getRealPath("/");
        String uploadPath = appPath + "WEB-INF/classes/input";

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            boolean created = uploadDir.mkdirs();
            if (!created) {
                throw new IOException("Не удалось создать директорию: " + uploadPath);
            }
            System.out.println("Создана директория: " + uploadPath);
        }

        String filePath = uploadPath + File.separator + fileName;
        filePart.write(filePath);

        resp.getWriter().println("Файл успешно загружен: " + fileName);
        resp.getWriter().println("Путь: " + filePath);
    }
}
