package br.com.fiap.assistencia.models;

public class ServicoTrocaPeca extends Servico {
    private String nomePeca;
    private double valorPeca;

    public ServicoTrocaPeca(String nomePeca, double valorPeca, double valor) {
        super(valor);
        this.nomePeca = nomePeca;
        this.valorPeca = valorPeca;
    }

    @Override
    public double calcularValor(){
        return getValor() + valorPeca;
    }
}
