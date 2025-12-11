/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package upnadirect;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class VistaConsola implements IVistaSeleccion{
    private final String ANSI_PURPLE = "\u001B[35m";
    private final String ANSI_BLUE = "\u001B[34m";
    private final String ANSI_RESET = "\u001B[0m";
    private final Scanner scanner = new Scanner(System.in);
    @Override
    public String consultarNombre() {
        System.out.print(ANSI_PURPLE + "//Nombre> " + ANSI_RESET);
        String nombre = scanner.nextLine();
        return nombre;
    }
    @Override
    public String consultarApellido() {
        System.out.print(ANSI_PURPLE + "//Apellido> " + ANSI_RESET);
        String apellido = scanner.nextLine();
        return apellido;
    }
    @Override
    public Integer consultarAnnoNacimiento() {
        System.out.print(ANSI_PURPLE + "//Año de Nacimiento> " + ANSI_RESET);
        String respuesta = scanner.nextLine();
        return Integer.parseInt(respuesta);
    }
    @Override
    public float consultarSalario() {
        //ToDo. Aquí su código
        System.out.print(ANSI_PURPLE + "//Salario> " + ANSI_RESET);
        String respuesta = scanner.nextLine();
        return Integer.parseInt(respuesta);
        
    }
    
    @Override
    public String consultarTipoBien() {
        System.out.print(ANSI_PURPLE + "//¿De que tipo es el bien?> " + ANSI_RESET);
        String tipo = scanner.nextLine();
        return tipo;
    }
    @Override
    public float consultarValor() {
        //ToDo. Aquí su código
        System.out.print(ANSI_PURPLE + "//Valor del bien> " + ANSI_RESET);
        String respuesta = scanner.nextLine();
        return Integer.parseInt(respuesta);
        
    }
    @Override
    public void mostrarMejor(Oferta oferta,float precio,int comision) {
        System.out.println(ANSI_BLUE + "//La mejor oferta es la enviada por " + oferta.aseguradora + ANSI_RESET);
        System.out.println(ANSI_BLUE + "//Su precio es de:  " + precio + ANSI_RESET);
        System.out.println(ANSI_BLUE + "//La comision de la correduría es de:  " + comision + ANSI_RESET);
    }
}