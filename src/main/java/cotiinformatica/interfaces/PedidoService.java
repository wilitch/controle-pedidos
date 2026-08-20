package cotiinformatica.interfaces;

import cotiinformatica.entities.Pedido;

import java.io.IOException;

public interface PedidoService {

    //Método abstrato
    void exportar(Pedido pedido) throws Exception;
}
