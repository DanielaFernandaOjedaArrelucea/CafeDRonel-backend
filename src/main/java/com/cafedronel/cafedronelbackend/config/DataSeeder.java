package com.cafedronel.cafedronelbackend.config;

import com.cafedronel.cafedronelbackend.data.model.Rol;
import com.cafedronel.cafedronelbackend.data.model.Usuario;
import com.cafedronel.cafedronelbackend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        seedAdminUser();
    }

    private void seedAdminUser() {
        String adminEmail = "admin@gmail.com";

        if (!usuarioRepository.existsByCorreo(adminEmail)) {
            Usuario admin = Usuario.builder()
                    .nombre("Admin")
                    .apellido("Sistema")
                    .correo(adminEmail)
                    .contrasena(passwordEncoder.encode("1234"))
                    .telefono("000000000")
                    .direccion("N/A")
                    .activo(true)
                    .rol(Rol.ADMINISTRADOR)
                    .build();

            usuarioRepository.save(admin);
            log.info("✅ Admin user created: {}", adminEmail);
        } else {
            log.info("ℹ️ Admin user already exists: {}", adminEmail);
        }
    }
}
