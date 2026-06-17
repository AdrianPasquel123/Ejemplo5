package ec.edu.espoch.ejemplo5.View;

import ec.edu.espoch.ejemplo5.Controller.ControlesCalculadora;

public class View {
    
   private ControlesCalculadora controlador;
    private String numeroUno;
    private String numeroDos;
   
    public View(){
        
        controlador = new ControlesCalculadora(this);
    }

    public String getNumeroUno() {
        return numeroUno;
    }

    public void setNumeroUno(String numeroUno) {
        this.numeroUno = numeroUno;
    }

    public String getNumeroDos() {
        return numeroDos;
    }

    public void setNumeroDos(String numeroDos) {
        this.numeroDos = numeroDos;
    }
    
    public  String enviarNumeroUno(String numeroUno){
        
        return numeroUno;
    }
    
    public String enviarNumeroDos (String numeroDos){
        
        return numeroDos;
    }
    
    
    public void mostrar (double resultado){
        System.out.println("El resultado es:"+ resultado);  
    }
    
    public void boton(){
        controlador.controller();
    }
    
    public void mostraError(){
        System.out.println("Error, datos incorrectos");
    }
    
}
