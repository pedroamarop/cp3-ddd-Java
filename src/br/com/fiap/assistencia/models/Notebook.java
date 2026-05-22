package br.com.fiap.assistencia.models;

public class Notebook extends Equipamento {
    private int memoriaRam;

    public Notebook(String numeroSerie, String marca, String modelo, int memoriaRam){
        super(numeroSerie, marca, modelo);
        this.memoriaRam = memoriaRam;
    }
    public String exibirDetalhes(){
        return "Marca do Notebook: " + getMarca() +
                "\n Numero de série: " + getNumeroSerie() +
                "\n Modelo: " + getModelo() +
                "\n Memoria Ram: " + memoriaRam + "GB";
    }
}
