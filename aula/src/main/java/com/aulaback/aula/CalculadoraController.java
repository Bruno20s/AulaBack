package com.aulaback.aula;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

/*
@RestController()
@RequestMapping("/aula1")
public class Aula1 {
    @GetMapping()
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping("/nome/{nome}")
    public String getNome(@PathVariable String nome) {
        return "Hello, " + nome + "!";
    }
}
*/

/*
@RestController()
@RequestMapping("/aula1")
public class Aula1In {
    
    @GetMapping("/divisao/{num1}/{num2}")
    public String divisao(@PathVariable double num1, @PathVariable double num2) {
        if (num2 == 0) {
            return "Não é possível dividir por zero.";
        } else {
            double resultado = num1 / num2;
            return "O resultado da divisão é: " + resultado;
        }
    }

    public String cumprimento (@RequestParam String sexo, @RequestParam String nome) {
        if ("masculino".equals(sexo)) {
            return "Olá, senhor " + nome + "!";
        } 
        else {
            return "Olá, senhora " + nome + "!";
        }
    }
}
*/

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    // 1) Soma via PathVariable
    // Exemplo: /calculadora/soma/5/3
    @GetMapping("/soma/{a}/{b}")
    public String soma(@PathVariable double a, @PathVariable double b) {
        double resultado = a + b;
        return "Resultado da soma: " + resultado;
    }

    // 2) Subtração via RequestParam
    // Exemplo: /calculadora/subtrair?a=10&b=4
    @GetMapping("/subtrair")
    public String subtrair(@RequestParam double a, @RequestParam double b) {
        double resultado = a - b;
        return "Resultado da subtração: " + resultado;
    }

    // 3) Multiplicação via PathVariable
    @GetMapping("/multiplicar/{a}/{b}")
    public String multiplicar(@PathVariable double a, @PathVariable double b) {
        double resultado = a * b;
        return "Resultado da multiplicação: " + resultado;
    }

    // 4) Divisão via RequestParam
    @GetMapping("/dividir")
    public String dividir(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            return "Não é possível dividir por zero.";
        }
        double resultado = a / b;
        return "Resultado da divisão: " + resultado;
    }

    // 5) Número ao quadrado
    @GetMapping("/quadrado/{num}")
    public String quadrado(@PathVariable double num) {
        double resultado = num * num;
        return "O número ao quadrado é: " + resultado;
    }

    // 6) Celsius para Fahrenheit
    @GetMapping("/celsius-para-fahrenheit")
    public String celsiusParaFahrenheit(@RequestParam double celsius) {
        double f = (celsius * 9/5) + 32;
        return "Temperatura em Fahrenheit: " + f;
    }

    // 7) Cálculo do IMC
    @GetMapping("/imc")
    public String calcularImc(@RequestParam double peso, @RequestParam double altura) {
        double imc = peso / (altura * altura);
        return "Seu IMC é: " + imc;
    }

    // 8) Antecessor e sucessor
    @GetMapping("/antecessor-sucessor/{num}")
    public String antecessorSucessor(@PathVariable int num) {
        int antecessor = num - 1;
        int sucessor = num + 1;
        return "Antecessor: " + antecessor + " | Sucessor: " + sucessor;
    }

    // 9) Valor com desconto
    @GetMapping("/desconto")
    public String calcularDesconto(@RequestParam double valor, @RequestParam double percentual) {
        double valorFinal = valor - (valor * percentual / 100);
        return "Valor final com desconto: " + valorFinal;
    }

    // 10) Tabuada
    @GetMapping("/tabuada/{num}")
    public String tabuada(@PathVariable int num) {
        String resultado = "";

        for (int i = 1; i <= 10; i++) {
            resultado += num + " x " + i + " = " + (num * i) + "<br>";
        }

        return resultado;
    }
}