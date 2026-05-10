package Ejercicio1.ManejoContrasenias;

import javax.swing.*;
import java.util.Scanner;

public class MainUsuario {
    static void main(String[] args) {
        String Usuario;
        String Correo;
        String Contrasenia;
        int opc;

        final int MAX=4;
        Scanner sc= new Scanner(System.in);
        Usuario nuevosUsuarios[]= new Usuario[MAX];

        do {
            menu();
            opc= Integer.parseInt(sc.nextLine());
            switch (opc){
                case 1: {
                    for (int i=0; i<nuevosUsuarios.length; i++){
                        System.out.println("Ingrese el nombre del usuario "+ (i+1) + ":"  );
                        Usuario= sc.nextLine();
                        System.out.println("Ingrese el correo: ");
                        Correo= sc.nextLine();
                        System.out.println("Ingrese la contrasenia: ");
                        Contrasenia= sc.nextLine();
                        nuevosUsuarios[i]=new Usuario(Usuario,Correo,Contrasenia);
                    }
                }break;
                case 2: {
                    for (int i=0; i<nuevosUsuarios.length; i++) {
                        nuevosUsuarios[i].mostrarDatos();
                    }
                }break;
                case 3:{
                    System.out.println("Gracias por usar. adioosss");
                }break;
                default:
                    System.out.println("Opcion no valida");
            }

        }while(opc !=3 );

    }

    public static void menu(){
        System.out.println("******Menu******");
        System.out.println("1. Ingresar datos: ");
        System.out.println("2. Ver informacion: ");
        System.out.println("3. Salir");
        System.out.println("Ingrese una opcion: ");
    }
}
