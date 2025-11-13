package com.emily.aplicacionweb.manejosesiones.controllers;

import com.emily.aplicacionweb.manejosesiones.services.LoginService;
import com.emily.aplicacionweb.manejosesiones.services.LoginServiceSessionImpl;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        if (usernameOptional.isPresent()) {
            HttpSession session = req.getSession(false);
            String username = usernameOptional.get();

            // Obtener contador global de usuarios desde el contexto
            ServletContext context = getServletContext();
            Map<String, Integer> contadores = (Map<String, Integer>) context.getAttribute("contadores");

            if (contadores == null) {
                contadores = new HashMap<>();
                context.setAttribute("contadores", contadores);
            }

            // Obtener cuántas veces ha ingresado el usuario
            int contador = contadores.getOrDefault(username, 0);

            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset='utf-8'>");
                out.println("<title>Hola " + username + "</title>");
                out.println("</head>");
                out.println("<body>");
                out.println("<h1>Hola " + username + ", has iniciado sesión con éxito!</h1>");
                out.println("<h3>Has ingresado " + contador + " vec" + (contador > 1 ? "es" : "") + " al sistema.</h3>");
                out.println("<p><a href='" + req.getContextPath() + "/index.html'>Volver</a></p>");
                out.println("<p><a href='" + req.getContextPath() + "/logout'>Cerrar sesión</a></p>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);

            // Obtener o crear mapa global de contadores
            ServletContext context = getServletContext();
            Map<String, Integer> contadores = (Map<String, Integer>) context.getAttribute("contadores");

            if (contadores == null) {
                contadores = new HashMap<>();
                context.setAttribute("contadores", contadores);
            }

            // Aumentar contador para este usuario
            int contador = contadores.getOrDefault(username, 0);
            contador++;
            contadores.put(username, contador);

            // Guardar el mapa actualizado en el contexto
            context.setAttribute("contadores", contadores);

            resp.sendRedirect(req.getContextPath() + "/login.html");
        } else {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Lo sentimos, no está autorizado para ingresar a esta página!");
        }
    }
}
