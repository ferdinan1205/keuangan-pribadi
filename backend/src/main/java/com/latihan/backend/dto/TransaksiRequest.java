package com.latihan.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransaksiRequest(
        @NotBlank(message = "Tipe tidak boleh kosong") String tipe,
        @NotNull(message = "Jumlah tidak boleh kosong") @Positive(message = "Jumlah harus lebih dari 0") BigDecimal jumlah,
        @NotBlank(message = "Kategori tidak boleh kosong") String kategori,
        LocalDate tanggal
) {}