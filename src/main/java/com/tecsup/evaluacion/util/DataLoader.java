package com.tecsup.evaluacion.util;

import com.tecsup.evaluacion.model.Role;
import com.tecsup.evaluacion.model.Usuario;
import com.tecsup.evaluacion.repository.RoleRepository;
import com.tecsup.evaluacion.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(UsuarioRepository userRepo,
                               RoleRepository roleRepo,
                               PasswordEncoder encoder) {
        return args -> {

            Role roleUser = roleRepo.findByName("ROLE_USER").orElseGet(() -> {
                Role r = new Role(); r.setName("ROLE_USER"); return roleRepo.save(r);
            });

            Role roleAdmin = roleRepo.findByName("ROLE_ADMIN").orElseGet(() -> {
                Role r = new Role(); r.setName("ROLE_ADMIN"); return roleRepo.save(r);
            });

            if (userRepo.findByUsername("user").isEmpty()) {
                Usuario u = new Usuario();
                u.setUsername("user");
                u.setPassword(encoder.encode("user123"));
                u.setRoles(Set.of(roleUser));
                userRepo.save(u);
            }

            if (userRepo.findByUsername("admin").isEmpty()) {
                Usuario a = new Usuario();
                a.setUsername("admin");
                a.setPassword(encoder.encode("admin123"));
                a.setRoles(Set.of(roleAdmin));
                userRepo.save(a);
            }

            System.out.println("✔ Usuarios y roles cargados correctamente");
        };
    }
}
