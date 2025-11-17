package edu.infnet.calculadorarest.controller;

import edu.infnet.calculadorarest.facade.CalculadoraFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculadora")
public class CalculadoraController {

    @Autowired
    private CalculadoraFacade calculadoraFacade;

    @RequestMapping(value = "/somar/{a}/{b}", method = {RequestMethod.GET, RequestMethod.POST})
    public double somar(@PathVariable double a, @PathVariable double b) {
        return calculadoraFacade.somar(a, b);
    }

    @RequestMapping(value = "/subtrair/{a}/{b}", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtrair(@PathVariable double a, @PathVariable double b) {
        return calculadoraFacade.subtrair(a, b);
    }

    @RequestMapping(value = "/multiplicar/{a}/{b}", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiplicar(@PathVariable double a, @PathVariable double b) {
        return calculadoraFacade.multiplicar(a, b);
    }

    @RequestMapping(value = "/dividir/{a}/{b}", method = {RequestMethod.GET, RequestMethod.POST})
    public double dividir(@PathVariable double a, @PathVariable double b) {
        return calculadoraFacade.dividir(a, b);
    }

    @RequestMapping(value = "/potencia/{base}/{expoente}", method = {RequestMethod.GET, RequestMethod.POST})
    public double potencia(@PathVariable double base, @PathVariable double expoente) {
        return calculadoraFacade.potencia(base, expoente);
    }
}
