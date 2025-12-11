/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package upnadirect;

import java.time.LocalDate;
/**
 *
 * @author alumno
 */
public class Cliente {
    String nombre;
    String apellido;
    float salario;
    int fechaNac;
    
    public Cliente(String n, String a, float s, int f){
        this.salario=s;
        this.apellido=a;
        this.nombre=n;
        this.fechaNac=f;
    }
    
    public int Edad(){
        return LocalDate.now().getYear()-fechaNac;
    }
    
    public float Salario(){
        return this.salario;
    }
}
