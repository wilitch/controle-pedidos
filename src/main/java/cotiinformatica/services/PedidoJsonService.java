package cotiinformatica.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import cotiinformatica.entities.Pedido;
import cotiinformatica.interfaces.PedidoService;

import java.nio.file.Files;
import java.nio.file.Paths;

public class PedidoJsonService implements PedidoService {

    @Override
    public void exportar(Pedido pedido) throws Exception {

        //Instanciando a biblioteca
        var objectMapper = new ObjectMapper();
        //var jsonMapper = new JsonMapper(); // Poderia utilizar a JsonMapper

        //Configurações da biblioteca:
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);

        //Criando a pasta para salvar o arquivo
        var path = Paths.get("pedidos", "json");
        Files.createDirectories(path);

        //Nome do arquivo
        var file = path.resolve("pedido_" + pedido.getId() + ".json");

        //Salvar os dados do pedido no arquivo
        objectMapper.writeValue(file.toFile(), pedido);
    }
}
