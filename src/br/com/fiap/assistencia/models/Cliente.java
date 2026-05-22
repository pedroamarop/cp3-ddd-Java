package br.com.fiap.assistencia.models;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Assistencia {
    private String cpf;
    private String nome;
    private List<Equipamento> equipamentos;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.equipamentos = new ArrayList<>();
    }

    public void adicionarEquipamento(Equipamento e){
        equipamentos.add(e);
    }

    public boolean removerEquipamento(String numeroSerie){
        return equipamentos.removeIf(e -> e.getNumeroSerie().equals(numeroSerie));
    }

    public Equipamento buscarEquipamento(String numeroSerie) {
        for (Equipamento e : equipamentos) {
            if (e.getNumeroSerie().equals(numeroSerie)) {
                return e;
            }
        }
        return null;
    }

    public List<Equipamento> listarEquipamentos() {
        return equipamentos;
    }

    public int quantidadeEquipamentos(){
        return equipamentos.size();
    }

    public String exibirDetalhes(){
        return "Cliente: " +
                "Cpf: " + cpf +
                ", nome: " + nome +
                ", equipamentos: " + equipamentos;
    }

    @Override
    public String toString() {
        return "Cliente: " +
                "Cpf: " + cpf +
                ", nome: " + nome +
                ", equipamentos: " + equipamentos;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public List<Equipamento> getEquipamentos() {
        return equipamentos;
    }
}
