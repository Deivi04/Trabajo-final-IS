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
public interface IVistaSeleccion {
    
    String consultarNombre();
    String consultarApellido();
    Integer consultarAnnoNacimiento();
    float consultarSalario();
    
    String consultarTipoBien();
    float consultarValor();
    
    void mostrarMejor(Oferta oferta, float precio, int comision);
   
}
