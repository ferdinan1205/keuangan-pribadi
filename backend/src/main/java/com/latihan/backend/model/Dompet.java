package com.latihan.backend.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Dompet {
    private BigDecimal saldo = BigDecimal.ZERO;
    private final List<Transaksi> riwayat = new ArrayList<>();

    public BigDecimal getSaldo() {
        return saldo;
    }

    // Salinan list, supaya riwayat tidak bisa diubah dari luar
    public List<Transaksi> getRiwayat() {
        return List.copyOf(riwayat);
    }

    public void catat(Transaksi t) {
        BigDecimal saldoBaru = t.pengaruhiSaldo(saldo);
        if (saldoBaru.signum() < 0) {
            throw new IllegalStateException("Saldo tidak cukup");
        }
        saldo = saldoBaru;
        riwayat.add(t);
    }
}