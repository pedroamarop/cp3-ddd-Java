package br.com.fiap.assistencia.tests;

import br.com.fiap.assistencia.models.Assistencia;
import br.com.fiap.assistencia.models.Cliente;
import br.com.fiap.assistencia.models.Equipamento;
import br.com.fiap.assistencia.models.Servico;

public class TesteAssistencia {

    public static void main(String[] args) {


        Cliente cliente = new Cliente("1234", "João dos Santos");
     //   cliente.cadastrarEquipamento(equipamento);



        System.out.println(cliente);
        Assistencia assistencia = new Assistencia();
        assistencia.registrarCliente(cliente);


    }
}
