package br.com.fiap.assistencia.models;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Assistencia {

    public Assistencia(){}

    private List<Cliente> clientes = new ArrayList<>();

    public void registrarCliente(Cliente c){
        clientes.add(c);
    }

    public Cliente buscarCliente(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }

    public boolean removerCliente(String cpf){
        return clientes.removeIf(cliente -> cliente.getCpf().equals(cpf));
    }

    public List<Cliente> listarClientes(){
        return this.clientes;
    }

}
