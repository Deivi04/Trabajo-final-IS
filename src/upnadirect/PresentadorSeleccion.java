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
public class PresentadorSeleccion {
    private IVistaSeleccion vista;
    private Oferta[] ofertas;
    
    
    public PresentadorSeleccion(IVistaSeleccion vista) {
        this.vista = vista;
        ofertas = new Oferta[3];
    }
    
    public void seleccionarBienYCliente(){
        int i=0;
        
        String nombre = this.vista.consultarNombre();
        String apellido = this.vista.consultarApellido();
        Integer anno = this.vista.consultarAnnoNacimiento();
        float salario = this.vista.consultarSalario();
        Cliente cliente = new Cliente(nombre, apellido, salario, anno);
        
        String tipo = this.vista.consultarTipoBien();
        float valor = this.vista.consultarValor();
        Bien bien = new Bien(tipo,valor);
        
        
        Oferta oferta = new Oferta(cliente,bien,"Mafro") ;
        this.ofertas[0] = oferta;
        
        oferta = new Oferta(cliente,bien,"Linea Indirecta") ;
        this.ofertas[1] = oferta;
        
        oferta = new Oferta(cliente,bien,"Adasles") ;
        this.ofertas[2] = oferta;
        
    }
    public void mejorOferta(){
        float precio1=ofertas[0].precio();
        float precio2=ofertas[1].precio();
        float precio3=ofertas[2].precio();
        
        int comision1=ofertas[0].comision(precio1);
        int comision2=ofertas[1].comision(precio2);
        int comision3=ofertas[2].comision(precio3);
        
        if(precio1 > precio2 && precio1 > precio3){
            this.vista.mostrarMejor(ofertas[0], precio1, comision1);
        }
        else if(precio2 > precio1 && precio2 > precio3){
            this.vista.mostrarMejor(ofertas[1], precio2, comision2);
        }
        else if(precio3 > precio2 && precio3 > precio1){
            this.vista.mostrarMejor(ofertas[2], precio3, comision3);
        }
        //Empate
        else if(precio1==precio2){
            if (comision1>comision2){
                this.vista.mostrarMejor(ofertas[0], precio1, comision1);
            }
            else{
                this.vista.mostrarMejor(ofertas[1], precio2, comision2);
            }
        }
        else if(precio1==precio3){
            if (comision1>comision3){
                this.vista.mostrarMejor(ofertas[0], precio1, comision1);
            }
            else{
                this.vista.mostrarMejor(ofertas[2], precio3, comision3);
            }
        }
        else{//comision2==comision3
            if (comision2>comision3){
                this.vista.mostrarMejor(ofertas[1], precio2, comision2);
            }
            else{
                this.vista.mostrarMejor(ofertas[2], precio3, comision3);
            }
        }
    }
}
