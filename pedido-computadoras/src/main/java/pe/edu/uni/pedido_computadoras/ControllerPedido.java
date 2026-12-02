package pe.edu.uni.pedido_computadoras;

import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ControllerPedido {

    @Autowired
    JmsTemplate jmsTemplate;

    @PostMapping("/enviar")
    public Map<String, Object> enviarPedido(@RequestBody Map<String, Object> entity) {

        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);

        jmsTemplate.convertAndSend("cola.pedidos.computadoras", json);

        System.out.println(">>> Pedido enviado correctamente a MQ");

        return entity;
    }
}