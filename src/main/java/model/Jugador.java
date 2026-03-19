package model;

import lombok.Builder;
import lombok.Builder.Default;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class Jugador {
    private String nickname;
    private double saldoDisponible;
    private double saldoRetenido; //Dinero Congelado del Bazaar

    @Builder.Default
    private List<Item> inventario = new ArrayList<>();

    //Escrow
    public void retenerSaldo(double monto) {
        if (monto > saldoDisponible) {
            throw new IllegalArgumentException("Saldo insuficiente para crear la orden");
        }
        this.saldoDisponible -= monto;
        this.saldoRetenido += monto;
    }
}
