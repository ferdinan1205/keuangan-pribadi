package com.latihan.backend.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pengeluaran extends Transaksi {
    public Pengeluaran(BigDecimal jumlah, String kategori, LocalDate tanggal) {
        super(jumlah, kategori, tanggal);
    }

    @Override
    public BigDecimal pengaruhiSaldo(BigDecimal saldoSekarang) {
        return saldoSekarang.subtract(getJumlah());
    }
}