package br.com.fiap.assistencia.models;

import java.util.ArrayList;
import java.util.List;

public abstract class Equipamento {
    private String numeroSerie;
    private String modelo;
    private String status;
    private String marca;
    private List<Servico> servicos;

    public Equipamento(String numeroSerie, String marca, String modelo) {
        this.numeroSerie = numeroSerie;
        this.marca = marca;
        this.modelo = modelo;
        this.servicos = new ArrayList<>();
    }

    public void adicionarServico(Servico s){
        servicos.add(s);
    }

    public boolean removerServico(String descricao){
        return servicos.removeIf(s -> s.getDescricao().equals(descricao));
    }

    public Servico buscarServico(String descricao){
        for (Servico s : servicos) {
            if (s.getDescricao().equals(descricao)) {
                return s;
            }
        }
        return null;
    }

    public List<Servico> getServicos() {
        return servicos;
    }

    public double calcularValorTotalServicos(){
        double total = 0;
        for (Servico s : servicos) {
            total += s.calcularValor();
        }
        return total;
    }

    public String exibirDetalhes(){
        return "Equipamento:" +
                "numeroSerie: " + numeroSerie +
                "marca: " + marca +
                ", modelo: " + modelo +
                ", servicos:" ;
    }

    @Override
    public String toString() {
        String mensagem = "Equipamento:" +
                "numeroSerie: " + numeroSerie +
                "marca: " + marca +
                ", modelo: " + modelo +
                ", servicos:" ;

        return  mensagem;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public String getModelo() {
        return modelo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMarca() {
        return marca;
    }
}
