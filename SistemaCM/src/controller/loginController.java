package controller;

import data.loginData;
import modelo.*;

public class loginController {

    boolean validarDato = false;
    String userData;
    String passData;

    public loginModelo sqlData = new loginModelo();

    public boolean validar(String user, String pass) {

        loginData data = new loginData();

        data = sqlData.validarUsuarioSQL(user, pass);

        userData = data.getUsuario().toString();
        passData = data.getPassword().toString();

        if (user.equals(userData) & pass.equals(passData)) {
            validarDato = true;
        } else {
            validarDato = false;
        }

        return validarDato;
    }
}
