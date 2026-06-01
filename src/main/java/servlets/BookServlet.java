package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.nio.file.Files;
import java.time.LocalTime;

@WebServlet("/book")
public class BookServlet extends HttpServlet {

    private static final String UPLOAD_FILE = "/WEB-INF/classes/uploads/book-from-server.txt";

    @Override
    public void init() throws ServletException {
        System.out.println("Servlet /book running");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.service(req, resp);
        System.out.println("The /book servlet was called in " + LocalTime.now());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_FILE;
        File file = new File(uploadPath);

        resp.setContentType("application/octet-stream");
        resp.setHeader("Content-Disposition", "attachment; filename=\"book-from-server.txt\"");
        resp.setContentLengthLong(file.length());

        try (InputStream in = Files.newInputStream(file.toPath());
             OutputStream out = resp.getOutputStream()) {

            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
        }
    }
}
