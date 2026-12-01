package com.latihan.backend.controller;

import com.latihan.backend.dto.TransaksiRequest;
import com.latihan.backend.dto.TransaksiResponse;
import com.latihan.backend.model.Transaksi;
import com.latihan.backend.service.DompetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.Map;

@RestController
public class TransaksiController {

    private final DompetService dompetService;

    public TransaksiController(DompetService dompetService) {
        this.dompetService = dompetService;
    }

    // GET /saldo -> {"saldo": 475000}
    @GetMapping("/saldo")
    public Map<String, BigDecimal> lihatSaldo() {
        return Map.of("saldo", dompetService.getSaldo());
    }

    // POST /transaksi -> 201 Created, atau 400/422 jika gagal
    @PostMapping("/transaksi")
    public ResponseEntity<?> tambahTransaksi(@Valid @RequestBody TransaksiRequest request) {
        try {
            Transaksi t = dompetService.catat(
                    request.tipe(), request.jumlah(), request.kategori(), request.tanggal());
            return ResponseEntity.status(HttpStatus.CREATED).body(TransaksiResponse.from(t));
        } catch (IllegalArgumentException e) {
            // Tipe salah atau data tidak valid
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            // Saldo tidak cukup
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // GET /ringkasan/2026-12 -> {"Makanan": 25000, ...}
    @GetMapping("/ringkasan/{bulan}")
    public ResponseEntity<?> ringkasan(@PathVariable String bulan) {
        try {
            YearMonth ym = YearMonth.parse(bulan);
            return ResponseEntity.ok(dompetService.ringkasanPengeluaran(ym));
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Format bulan harus yyyy-MM, contoh 2026-12"));
        }
    }
}