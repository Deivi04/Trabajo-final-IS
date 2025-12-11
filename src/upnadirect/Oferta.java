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
public class Oferta {
    
    Cliente cliente;
    Bien bien;
    String aseguradora;
    
    public Oferta(Cliente clnt, Bien bn, String asg){
        this.aseguradora=asg;
        this.bien=bn;
        this.cliente=clnt;
    }
    
    
    public String getAseguradora(){
        return this.aseguradora;
    }
    
    public float precio(){
        
        if(this.aseguradora.equals("Mafre")){
            if(this.bien.tipo.equals("coche") && this.cliente.Edad()<20){
                return (float)0.05*this.bien.Valor();
            }
            else if(this.bien.tipo.equals("vivienda") && this.bien.Valor() > 200000 && this.cliente.Salario() < 20000){
                return (float)0.02*this.bien.Valor();
            }
            else{
                return (float)0.03*this.bien.Valor();
            }
        }
        else if(this.aseguradora.equals("Linea Indirecta")){
            if((this.bien.tipo.equals("coche")&& this.bien.Valor() < 20000) ||
                    (this.bien.tipo.equals("vivienda")&& this.bien.Valor() < 150000)){
                
                return (float)0.04*this.bien.Valor();
            }
            else if(this.bien.tipo.equals("coche") && this.cliente.Edad()>60 && this.bien.Valor() >= 20000 ){
                return (float)0.06*this.bien.Valor();
            }
            else{
                return (float)0.03*this.bien.Valor();
            }
        }
        else{//Adasles
            if(this.bien.tipo.equals("coche")&& (this.cliente.Edad()>60 || this.cliente.Edad()<20)){
                return (float)0.06*this.bien.Valor();
            }
            else{
                return (float)0.03*this.bien.Valor();
            }
        }
    }
    
    public int comision(float precio){
        
        if(precio<=1000){
            return (int) ((float)0.01*precio);
        }
        else{
            if(this.aseguradora.equals("Mafre")){
                return (int) ((float)0.03*precio);
            }
            else if(this.aseguradora.equals("Linea Indirecta")){
                return (int) ((float)0.04*precio);
            }
            else{//Adeslas
                return (int) ((float)0.05*precio);
            }
        }
    }
}
