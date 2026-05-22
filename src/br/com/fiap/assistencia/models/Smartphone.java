package br.com.fiap.assistencia.models;

public class Smartphone extends Equipamento {
    private String sistemaOperacional;

    public Smartphone (String numeroSerie, String marca, String modelo, String sistemaOperacional) {
        super(numeroSerie, marca, modelo);
        this.sistemaOperacional = sistemaOperacional;
    }

    public String exibirDetalhes(){
        return "Marca do Notebook: " + getMarca() +
                "\n Numero de série: " + getNumeroSerie() +
                "\n Modelo: " + getModelo() +
                "\n Sistema Operacional: " + sistemaOperacional;
    }
}

