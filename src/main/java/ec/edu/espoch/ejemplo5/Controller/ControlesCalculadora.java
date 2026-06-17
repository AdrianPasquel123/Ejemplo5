package ec.edu.espoch.ejemplo5.Controller;

import ec.edu.espoch.ejemplo5.View.View;
import ec.edu.espoch.ejemplo5.model.acceso.Calculadoras;
import ec.edu.espoch.ejemplo5.model.interfaces.InterCalculadora;
import ec.edu.espoch.ejemplo5.model.objetos.Calculadora;

public class ControlesCalculadora {


   private Calculadora calculadora;
    private View view;
    
    public ControlesCalculadora(View view){
        calculadora = new Calculadora();
        this.view=view;
    }
    
    Calculadoras metodosCalcu = new Calculadoras();
    private Calculadora cal = new Calculadora();
    
    public void controller(){
        try {
            
            double numeroUno = Double.parseDouble(view.getNumeroUno());
            double numeroDos = Double.parseDouble(view.getNumeroDos());
            calculadora.setNumeroUno(numeroUno);
            calculadora.setNumeroDos(numeroDos);
            double resultado =calculadora.sumar();
            view.mostrar(resultado);
            
        } catch (Exception e) {
            view.mostraError();
        }
        
    }

    }
  

