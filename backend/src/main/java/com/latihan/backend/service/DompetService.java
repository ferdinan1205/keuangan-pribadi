package com.latihan.backend.service;

import com.latihan.backend.model.Dompet;
import com.latihan.backend.model.Pemasukan;
import com.latihan.backend.model.Pengeluaran;
import com.latihan.backend.model.Transaksi;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
public class DompetService {

    private final Dompet dompet = new Dompet();

    public BigDecimal getSaldo() {
        return dompet.getSaldo();
    }

    public Transaksi catat(String tipe, BigDecimal jumlah, String kategori, LocalDate tanggal) {
        // Polymorphism: tipe menentukan subclass, lalu Dompet memanggil pengaruhiSaldo()
        Transaksi t = switch (tipe.toUpperCase()) {
            case "MASUK" -> new Pemasukan(jumlah, kategori, tanggal);
            case "KELUAR" -> new Pengeluaran(jumlah, kategori, tanggal);
            default -> throw new IllegalArgumentException("Tipe harus MASUK atau KELUAR");
        };
        dompet.catat(t);
        return t;
    }

    // Total pengeluaran per kategori untuk satu bulan
    public Map<String, BigDecimal> ringkasanPengeluaran(YearMonth bulan) {
        Map<String, BigDecimal> hasil = new TreeMap<>();
        for (Transaksi t : dompet.getRiwayat()) {
            if (t instanceof Pengeluaran && YearMonth.from(t.getTanggal()).equals(bulan)) {
                hasil.merge(t.getKategori(), t.getJumlah(), BigDecimal::add);
            }
        }
        return hasil;
    }
}