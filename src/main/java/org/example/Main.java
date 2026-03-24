package org.example;


public class Main {
    public static void main(String[] args) {

        BancoComIndiceSimulado bancoComIndiceSimulado = new BancoComIndiceSimulado();
        //exemplo:
        int idBuscado = 450;
        //buscar um cliente
        Cliente cliente = bancoComIndiceSimulado.buscaClientePorId(idBuscado);
        System.out.println();

        if (cliente != null){
            System.out.println("Registro encontrado: ");
            System.out.println(cliente);
        }else{
            System.out.println("Cliente não encontrado");
        }
    }
}