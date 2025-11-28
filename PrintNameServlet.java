package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/print")
public class PrintNameServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Configura o tipo de resposta como HTML
        response.setContentType("text/html;charset=UTF-8");
        
        // Obtém o parâmetro 'name' do formulário
        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "Unknown User";
        }
        
        // Armazena o nome em um cookie
        Cookie nameCookie = new Cookie("userName", name);
        nameCookie.setMaxAge(24 * 60 * 60); // Cookie válido por 24 horas//Cada cookie armazeena um par de chave valor
        response.addCookie(nameCookie);
        
        // Cria a resposta HTML
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Name Processed</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Hello, " + name + "!</h1>");
        out.println("<p>Your name has been successfully processed.</p>");
        out.println("<a href=\"index.html\">Back to Form</a>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Configura o tipo de resposta como HTML
        response.setContentType("text/html;charset=UTF-8");
        
        // Recupera o cookie 'userName'
        String savedName = "Unknown User";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("userName".equals(cookie.getName())) {
                    savedName = cookie.getValue();
                    break;
                }
            }
        }
        
        // Redireciona para o formulário com o nome salvo
        response.sendRedirect("index.html?name=" + savedName);
    }
}