package com.emily.aplicacionweb.manejosesiones.services;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;
import java.util.OptionalInt;

public class ProductoServiceImpl  implements LoginService{
    @Override
    public Optional<String> getUsername(HttpServletRequest request){
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");
        if(username != null){
            return Optional.of(username);
        }
        return Optional.empty();
    }
}