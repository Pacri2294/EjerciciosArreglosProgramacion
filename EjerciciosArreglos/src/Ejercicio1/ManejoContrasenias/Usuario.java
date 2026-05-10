package Ejercicio1.ManejoContrasenias;

import javax.swing.*;

public class Usuario {
    private String nombreUsuario;
    private String correo;
    private String contrasenia;

    public Usuario(String nombreUsuario, String correo, String contrasenia) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contrasenia = contrasenia;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public String getCorreo() {
        return correo;
    }
    public String getContrasenia() {
        return contrasenia;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public void setContrasenia(String contrasenia) {
        if (contrasenia.length() >= 8) {
            this.contrasenia = contrasenia;
        } else {
            JOptionPane.showMessageDialog(null, "¡Advertencia! La contraseña debe tener al menos 8 caracteres.");
            this.contrasenia = " ";
        }
    }

    public void mostrarDatos(){
        System.out.println("El correo es: "+correo);
        System.out.println("El usuario es: "+nombreUsuario);
    }

}
