package com.latihan.backend.controller;

import com.latihan.backend.dto.TransaksiRequest;
import com.latihan.backend.dto.TransaksiResponse;
import com.latihan.backend.model.Transaksi;
import com.latihan.backend.service.DompetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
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

    // POST /transaksi -> 201 Created
    @PostMapping("/transaksi")
    @ResponseStatus(HttpStatus.CREATED)
    public TransaksiResponse tambahTransaksi(@Valid @RequestBody TransaksiRequest request) {
        Transaksi t = dompetService.catat(
                request.tipe(), request.jumlah(), request.kategori(), request.tanggal());
        return TransaksiResponse.from(t);
    }

    // GET /ringkasan/2026-12 -> {"Makanan": 25000}
    @GetMapping("/ringkasan/{bulan}")
    public Map<String, BigDecimal> ringkasan(@PathVariable String bulan) {
        return dompetService.ringkasanPengeluaran(YearMonth.parse(bulan));
    }
}