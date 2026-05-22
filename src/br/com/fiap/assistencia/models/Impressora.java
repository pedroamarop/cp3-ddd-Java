package br.com.fiap.assistencia.models;

public class Impressora extends Equipamento {
    private String tipoImpressao;

    public Impressora (String numeroSerie, String marca, String modelo, String tipoImpressao){
        super(numeroSerie, marca, modelo);
        this.tipoImpressao = tipoImpressao;
    }

    public String exibirDetalhes(){
        return "Marca do Notebook: " + getMarca() +
                "\n Numero de série: " + getNumeroSerie() +
                "\n Modelo: " + getModelo() +
                "\n Tipo de impressão: " + tipoImpressao;
    }
}
