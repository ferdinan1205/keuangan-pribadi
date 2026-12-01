package com.latihan.backend.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pemasukan extends Transaksi {
    public Pemasukan(BigDecimal jumlah, String kategori, LocalDate tanggal) {
        super(jumlah, kategori, tanggal);
    }

    @Override
    public BigDecimal pengaruhiSaldo(BigDecimal saldoSekarang) {
        return saldoSekarang.add(getJumlah());
    }
}