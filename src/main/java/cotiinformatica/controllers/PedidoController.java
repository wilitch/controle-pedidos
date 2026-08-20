package cotiinformatica.controllers;

import cotiinformatica.entities.ItemPedido;
import cotiinformatica.entities.Pedido;
import cotiinformatica.interfaces.PedidoService;
import cotiinformatica.services.PedidoJsonService;
import cotiinformatica.services.PedidoXmlService;

import javax.swing.*;

public class PedidoController {

    public void gerarPedido() {

        //Criando o pedido
        var pedido = new Pedido();

        //Preencher os dados do cliente do pedido
        pedido.getCliente().setNome("Ana Maria");
        pedido.getCliente().setEmail("anamaria@gmail.com");

        //Criando um primeiro item de pedido
        var item1 = new ItemPedido();
        item1.getProduto().setNome("Notebook Dell");
        item1.getProduto().setPreco(5000.0);
        item1.setQuantidade(2);

        //Criando um segundo item de pedido
        var item2 = new ItemPedido();
        item2.getProduto().setNome("Mouse sem fio");
        item2.getProduto().setPreco(150.0);
        item2.setQuantidade(2);

        //Adicionando os itens de pedido ao pedido
        pedido.getItensPedido().add(item1);
        pedido.getItensPedido().add(item2);

        //Calcular o total do pedido
        pedido.setValor(
                (item1.getProduto().getPreco() * item1.getQuantidade()) +
                (item2.getProduto().getPreco() * item2.getQuantidade())
        );

        //Perguntar ao usuário se ele deseja exportar como JSON ou XML
        var opcao = JOptionPane.showInputDialog("Escolha (1) JSON ou (2) XML:");

        PedidoService service; //Interface (abstração)

        switch (Integer.parseInt(opcao)) {
            case 1:
                service = new PedidoJsonService(); //Polimorfismo
                break;
            case 2:
                service = new PedidoXmlService(); //Polimorfismo
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opção inválida!");
                return; //Saír do método
        }

        //Exportando o pedido
        try {
            service.exportar(pedido);
            JOptionPane.showMessageDialog(null, "Pedido salvo com sucesso!");
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}
