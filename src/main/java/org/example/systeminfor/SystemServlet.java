package org.example.systeminfor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/system-info")
public class SystemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        String userAgent = request.getHeader("User-Agent");
        String language = request.getHeader("Accept-Language");

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String currentTime = now.format(formatter);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='vi'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>Thông tin hệ thống</title>");
        out.println("    <link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("    <link href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body class='bg-light'>");

        out.println("<div class='container py-5'>");
        out.println("    <div class='row justify-content-center'>");
        out.println("        <div class='col-lg-9'>");
        out.println("            <div class='card shadow border-0 rounded-4'>");
        out.println("                <div class='card-body p-4'>");
        out.println("                    <h2 class='text-success mb-4'>");
        out.println("                        <i class='bi bi-info-circle-fill'></i> Thông tin hệ thống");
        out.println("                    </h2>");

        out.println("                    <table class='table table-bordered table-hover align-middle'>");
        out.println("                        <thead class='table-dark'>");
        out.println("                            <tr>");
        out.println("                                <th style='width: 30%;'>Tên thông tin</th>");
        out.println("                                <th>Giá trị</th>");
        out.println("                            </tr>");
        out.println("                        </thead>");
        out.println("                        <tbody>");
        out.println("                            <tr>");
        out.println("                                <td><i class='bi bi-browser-chrome'></i> User-Agent</td>");
        out.println("                                <td>" + userAgent + "</td>");
        out.println("                            </tr>");
        out.println("                            <tr>");
        out.println("                                <td><i class='bi bi-translate'></i> Accept-Language</td>");
        out.println("                                <td>" + language + "</td>");
        out.println("                            </tr>");
        out.println("                            <tr>");
        out.println("                                <td><i class='bi bi-clock-history'></i> Server Time</td>");
        out.println("                                <td>" + currentTime + "</td>");
        out.println("                            </tr>");
        out.println("                        </tbody>");
        out.println("                    </table>");

        out.println("                    <div class='mt-4'>");
        out.println("                        <a href='index.jsp' class='btn btn-outline-primary rounded-pill'>");
        out.println("                            <i class='bi bi-arrow-left'></i> Quay lại trang chủ");
        out.println("                        </a>");
        out.println("                    </div>");

        out.println("                </div>");
        out.println("            </div>");
        out.println("        </div>");
        out.println("    </div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
