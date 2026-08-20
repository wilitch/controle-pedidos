package cotiinformatica.services;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import cotiinformatica.entities.Pedido;
import cotiinformatica.interfaces.PedidoService;

import java.nio.file.Files;
import java.nio.file.Paths;

public class PedidoXmlService implements PedidoService {

    @Override
    public void exportar(Pedido pedido) throws Exception {

        //Biblioteca para exportar dados em XML
        var xmlMapper = new XmlMapper();

        //Configurando a geração do XML
        xmlMapper.registerModule(new JavaTimeModule()); //Módulo da biblioteca para formatos de data e hora
        xmlMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); //Configuração para geração de data
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT); //Gerar o XML indentado

        //Criando uma pasta para salvar os arquivos XML (/pedidos/xml)
        var path = Paths.get("pedidos", "xml");
        Files.createDirectories(path);

        //Definindo o nome do arquivo
        var file = path.resolve("pedido_" + pedido.getId() + ".xml");

        //Gravando o arquivo
        xmlMapper.writeValue(file.toFile(), pedido);
    }
}
