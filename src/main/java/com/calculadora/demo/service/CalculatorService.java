package com.calculadora.demo.service;

import com.calculadora.demo.strategy.DivisaoStrategy;
import com.calculadora.demo.strategy.MultiplicacaoStrategy;
import com.calculadora.demo.strategy.SomaStrategy;
import com.calculadora.demo.strategy.SubtracaoStrategy;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import org.springframework.stereotype.Component;

@Component
@WebService(name = "CalculatorService")
@SOAPBinding(style = SOAPBinding.Style.RPC)
public class CalculatorService {
    private SomaStrategy somaStrategy;
    private SubtracaoStrategy subtracaoStrategy;
    private MultiplicacaoStrategy multiplicacaoStrategy;
    private DivisaoStrategy divisaoStrategy;

    public CalculatorService(SomaStrategy somaStrategy, SubtracaoStrategy subtracaoStrategy, MultiplicacaoStrategy multiplicacaoStrategy, DivisaoStrategy divisaoStrategy) {
        this.somaStrategy = somaStrategy;
        this.subtracaoStrategy = subtracaoStrategy;
        this.multiplicacaoStrategy = multiplicacaoStrategy;
        this.divisaoStrategy = divisaoStrategy;
    }

    @WebMethod
    public double somar(double a, double b) {
        return somaStrategy.calcular(a, b);
    }

    @WebMethod
    public double subtrair(double a, double b) {
        return subtracaoStrategy.calcular(a, b);
    }

    @WebMethod
    public double multiplicar(double a, double b) {
        return multiplicacaoStrategy.calcular(a, b);
    }

    @WebMethod
    public double dividir(double a, double b) {
        return divisaoStrategy.calcular(a, b);
    }
}
