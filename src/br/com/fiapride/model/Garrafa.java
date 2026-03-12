package br.com.fiapride.model;

public class Garrafa {

    private String cor;
    private String material;
    private int capacidadeEmMl;

    public Garrafa(String cor, String material, int capacidadeEmMl){
        this.cor = cor;
        this.material = material;
        this.capacidadeEmMl = capacidadeEmMl;
    }

    public void beber(int quantidadeMl){

        if(quantidadeMl <= 0){
            System.out.println("Quantidade inválida.");
            return;
        }

        if(quantidadeMl > capacidadeEmMl){
            System.out.println("Não há água suficiente.");
        }else{
            capacidadeEmMl -= quantidadeMl;
            System.out.println("Você bebeu " + quantidadeMl + "ml");
        }

    }

    public void encher(int quantidadeMl){

        if(quantidadeMl <= 0){
            System.out.println("Quantidade inválida.");
            return;
        }

        capacidadeEmMl += quantidadeMl;

        System.out.println("Garrafa agora possui " + capacidadeEmMl + "ml");

    }

    public String getCor(){
        return cor;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    public String getMaterial(){
        return material;
    }

    public void setMaterial(String material){
        this.material = material;
    }

    public int getCapacidadeEmMl(){
        return capacidadeEmMl;
    }

    public void setCapacidadeEmMl(int capacidadeEmMl){

        if(capacidadeEmMl < 0 || capacidadeEmMl > 3000){
            System.out.println("Capacidade inválida");
        }else{
            this.capacidadeEmMl = capacidadeEmMl;
        }

    }

}