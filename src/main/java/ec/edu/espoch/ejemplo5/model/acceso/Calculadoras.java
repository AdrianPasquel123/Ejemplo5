package ec.edu.espoch.ejemplo5.model.acceso;

import ec.edu.espoch.ejemplo5.model.interfaces.InterCalculadora;
import ec.edu.espoch.ejemplo5.model.objetos.Calculadora;

public class Calculadoras extends InterCalculadora{
    public double sumar(Calculadora calculadora){
        
        return calculadora.getNumeroUno() + calculadora.getNumeroDos();
    }
    
}
