package com.latihan.backend.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Validasi @Valid gagal (misalnya jumlah kosong atau negatif)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidasi(MethodArgumentNotValidException ex) {
        Map<String, String> detail = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> detail.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Validasi input gagal", "detail", detail));
    }

    // JSON rusak atau tipe data tidak cocok (misalnya tanggal salah format)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleJsonRusak(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Format JSON tidak valid atau tipe data salah"));
    }

    // Tipe transaksi salah, atau data tidak valid dari service
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleArgumenSalah(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }

    // Format bulan salah, misalnya /ringkasan/desember
    @ExceptionHandler(DateTimeParseException.class)
    public ResponseEntity<Map<String, String>> handleFormatTanggal(DateTimeParseException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Format bulan harus yyyy-MM, contoh 2026-12"));
    }

    // Saldo tidak cukup
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleSaldoKurang(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(Map.of("error", ex.getMessage()));
    }

    // Alamat tidak ditemukan
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Map<String, String>> handleTidakDitemukan(NoResourceFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Alamat tidak ditemukan"));
    }

    // Metode HTTP salah, misalnya GET ke /transaksi
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, String>> handleMetodeSalah(HttpRequestMethodNotSupportedException ex) {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(Map.of("error", "Metode HTTP tidak didukung untuk alamat ini"));
    }

    // Jaring pengaman terakhir: error tak terduga tidak membuat aplikasi crash
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleLainnya(Exception ex) {
        log.error("Error tak terduga", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Terjadi kesalahan di server"));
    }
}