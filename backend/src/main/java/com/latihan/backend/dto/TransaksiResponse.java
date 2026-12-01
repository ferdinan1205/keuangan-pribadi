package com.latihan.backend.dto;

import com.latihan.backend.model.Pemasukan;
import com.latihan.backend.model.Transaksi;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransaksiResponse(
        String id,
        String tipe,
        BigDecimal jumlah,
        String kategori,
        LocalDate tanggal
) {
    public static TransaksiResponse from(Transaksi t) {
        String tipe = (t instanceof Pemasukan) ? "MASUK" : "KELUAR";
        return new TransaksiResponse(t.getId(), tipe, t.getJumlah(), t.getKategori(), t.getTanggal());
    }
}