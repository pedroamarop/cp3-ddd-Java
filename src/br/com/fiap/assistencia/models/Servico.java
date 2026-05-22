package br.com.fiap.assistencia.models;

public abstract class Servico{
    private String descricao;
    private double valor;

    public Servico(double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;

    }

    public double calcularValor(){
        return this.valor;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Serviço:" +
                " descricao: " + descricao +
                ", valor: " + valor;
    }
}
