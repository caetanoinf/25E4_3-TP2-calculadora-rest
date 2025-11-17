package edu.infnet.calculadorarest.facade;

import org.springframework.stereotype.Component;

@Component
public class CalculadoraFacade {
    
    public double somar(double a, double b) {
        return a + b;
    }
    
    public double subtrair(double a, double b) {
        return a - b;
    }
    
    public double multiplicar(double a, double b) {
        return a * b;
    }
    
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida");
        }
        return a / b;
    }
    
    public double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }
}