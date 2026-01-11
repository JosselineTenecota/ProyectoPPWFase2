package com.portafolio.servicios;

import org.springframework.stereotype.Service;

@Service
public class NotificacionService {
    public void enviarCorreo(String destinatario, String asunto, String cuerpo) {
        System.out.println(">> Correo a " + destinatario + ": " + asunto);
    }
}