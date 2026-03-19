package model;

import lombok.Builder;
import lombok.Builder.Default;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class Orden {
    @Builder.Default
    private String id = UUID.randomUUID().toString();
    private Jugador creador;
    private Item item;
    private int cantidad;
    private double precioUnit;
    private TipoOrden tipo;
    @Builder.Default
    private LocalDateTime fechaCreacion = LocalDateTime.now();

}
