package com.example.javatesting.contacto;

import java.time.LocalDateTime;

public record MensajeContacto(Long id, String nombre, String email, String mensaje, LocalDateTime fecha) {
}
