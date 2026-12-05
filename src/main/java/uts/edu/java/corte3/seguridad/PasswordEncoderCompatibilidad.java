
package uts.edu.java.corte3.seguridad;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoderCompatibilidad implements PasswordEncoder {

    private final BCryptPasswordEncoder bcrypt =
            new BCryptPasswordEncoder();

    @Override
    public String encode(CharSequence rawPassword) {
        return bcrypt.encode(rawPassword);
    }

    @Override
    public boolean matches(
            CharSequence rawPassword,
            String encodedPassword) {

        if (encodedPassword == null) {
            return false;
        }

        // Contraseñas antiguas guardadas como texto normal.
        if (!esBCrypt(encodedPassword)) {
            return rawPassword.toString().equals(encodedPassword);
        }

        // Contraseñas que ya están protegidas con BCrypt.
        return bcrypt.matches(rawPassword, encodedPassword);
    }

    @Override
    public boolean upgradeEncoding(String encodedPassword) {
        // Solicita actualizar las contraseñas antiguas a BCrypt.
        return encodedPassword == null || !esBCrypt(encodedPassword);
    }

    private boolean esBCrypt(String clave) {
        return clave.startsWith("$2a$")
                || clave.startsWith("$2b$")
                || clave.startsWith("$2y$");
    }
}
