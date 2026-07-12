package ecommerce.usuarios.util;

import java.security.SecureRandom;

public class TokenUtil {

    private static final String CARACTERES =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generarToken() {

        StringBuilder token = new StringBuilder(40);

        for (int i = 0; i < 40; i++) {

            int indice = RANDOM.nextInt(CARACTERES.length());

            token.append(CARACTERES.charAt(indice));

        }

        return token.toString();
    }

}