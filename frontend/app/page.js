"use client";

import { useEffect, useState } from "react";

const API = "http://localhost:8080";

export default function Home() {
  const [saldo, setSaldo] = useState(null);
  const [error, setError] = useState("");
  const [form, setForm] = useState({
    tipe: "MASUK",
    jumlah: "",
    kategori: "",
    tanggal: new Date().toISOString().slice(0, 10),
  });

  async function muatSaldo() {
    try {
      const res = await fetch(`${API}/saldo`);
      if (!res.ok) throw new Error(`Gagal mengambil saldo (${res.status})`);
      const data = await res.json();
      setSaldo(data.saldo);
      setError("");
    } catch (e) {
      setError("Tidak bisa terhubung ke backend. Pastikan server di port 8080 berjalan.");
    }
  }

  useEffect(() => {
    muatSaldo();
  }, []);

  async function kirim(e) {
    e.preventDefault();
    try {
      const res = await fetch(`${API}/transaksi`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ ...form, jumlah: Number(form.jumlah) }),
      });
      const data = await res.json();
      if (!res.ok) {
        const pesan = data.error || "Transaksi gagal";
        setError(pesan);
        return;
      }
      setForm({ ...form, jumlah: "", kategori: "" });
      setError("");
      muatSaldo();
    } catch (e) {
      setError("Tidak bisa terhubung ke backend.");
    }
  }

  return (
    <main style={{ maxWidth: 480, margin: "40px auto", fontFamily: "sans-serif" }}>
      <h1>Keuangan Pribadi</h1>

      <section>
        <h2>Saldo</h2>
        <p style={{ fontSize: 28, fontWeight: "bold" }}>
          {saldo === null ? "..." : `Rp ${Number(saldo).toLocaleString("id-ID")}`}
        </p>
      </section>

      <section>
        <h2>Tambah Transaksi</h2>
        <form onSubmit={kirim} style={{ display: "grid", gap: 8 }}>
          <select
            value={form.tipe}
            onChange={(e) => setForm({ ...form, tipe: e.target.value })}
          >
            <option value="MASUK">Pemasukan</option>
            <option value="KELUAR">Pengeluaran</option>
          </select>
          <input
            type="number"
            placeholder="Jumlah"
            value={form.jumlah}
            onChange={(e) => setForm({ ...form, jumlah: e.target.value })}
          />
          <input
            type="text"
            placeholder="Kategori"
            value={form.kategori}
            onChange={(e) => setForm({ ...form, kategori: e.target.value })}
          />
          <input
            type="date"
            value={form.tanggal}
            onChange={(e) => setForm({ ...form, tanggal: e.target.value })}
          />
          <button type="submit">Simpan</button>
        </form>
      </section>

      {error && <p style={{ color: "red", marginTop: 16 }}>{error}</p>}
    </main>
  );
}