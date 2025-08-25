package Exercicio02;

public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        int somaDoisNuemeros = calculadora.soma(1 , 2);
        System.out.println(somaDoisNuemeros);



        int somaTresNumeros = calculadora.soma(1 , 2, 3);
        System.out.println(somaTresNumeros);


        double SomaDoisNumerosDouble = calculadora.soma(1.1 , 2.2);
        System.out.println(SomaDoisNumerosDouble);

    }

}
