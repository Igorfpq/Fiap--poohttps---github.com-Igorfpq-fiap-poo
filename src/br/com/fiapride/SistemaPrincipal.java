package br.com.fiapride;

import br.com.fiapride.model.Garrafa;

public class SistemaPrincipal {

    public static void main(String[] args) {

        Garrafa minhaGarrafa = new Garrafa("Azul","Plástico",1000);

        Garrafa garrafaProfessor = new Garrafa("Metálica","Alumínio",750);

        System.out.println("Minha garrafa é: " + minhaGarrafa.getCor());
        System.out.println("A do professor é: " + garrafaProfessor.getCor());

        minhaGarrafa.beber(200);

        minhaGarrafa.encher(100);

        minhaGarrafa.setCapacidadeEmMl(5000);

    }

}