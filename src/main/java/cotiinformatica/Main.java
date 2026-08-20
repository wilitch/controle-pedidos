package cotiinformatica;

import cotiinformatica.controllers.PedidoController;

public class Main {

    static void main() {

        var pedidoController = new PedidoController();

        pedidoController.gerarPedido();
    }
}
