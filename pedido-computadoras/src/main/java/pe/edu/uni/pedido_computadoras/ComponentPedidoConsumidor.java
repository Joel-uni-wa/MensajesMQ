package pe.edu.uni.pedido_computadoras;

import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentPedidoConsumidor {

    @JmsListener(destination = "cola.pedidos.computadoras")
    public void recibirMensaje(String mensaje) {
        System.out.println("Mensaje recibido: " + mensaje);

        ObjectMapper om = new ObjectMapper();
        Map<String, Object> map = om.readValue(mensaje, Map.class);

        System.out.println("Pedido recibido: " + map);
    }
}