/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package upnadirect;

/**
 *
 * @author alumno
 */
public class Bien {
    
    String tipo;
    float valor;
    
    public Bien(String t, float v){
        this.tipo=t;
        this.valor=v;
        
    }
    
    public String Tipo(){
        return this.tipo;
    }
    public float Valor(){
        return this.valor;
    }
    
}
