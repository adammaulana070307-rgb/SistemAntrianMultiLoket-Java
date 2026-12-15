/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject5.SistemAntrianMultiLoket;

import java.util.Scanner;

public class SistemAntrianMultiLoket {

    // ============================
    // 1. DATA PELANGGAN
    // ============================
    static class Pelanggan {

        private final String nomorAntrean;
        private int loket;
        private String status;

        public Pelanggan(String nomorAntrean) {
            this.nomorAntrean = nomorAntrean;
            this.loket = 0;
            this.status = "Menunggu";
        }

        public String getNomorAntrean() {
            return nomorAntrean;
        }

        public int getLoket() {
            return loket;
        }

        public void setLoket(int loket) {
            this.loket = loket;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public void tampilkanData() {
            System.out.println(
                    "Nomor: " + nomorAntrean
                    + " | Loket: " + loket
                    + " | Status: " + status
            );
        }
    }

    // ============================
    // 2. QUEUE ANTREAN FIFO
    // ============================
    static class QueueAntrian {

        private final Pelanggan[] data;
        private int front;
        private int rear;
        private int jumlah;

        public QueueAntrian(int kapasitas) {
            data = new Pelanggan[kapasitas];
            front = 0;
            rear = -1;
            jumlah = 0;
        }

        public void enqueue(Pelanggan pelanggan) {
            if (isFull()) {
                System.out.println("Antrean penuh!");
                return;
            }

            rear = (rear + 1) % data.length;
            data[rear] = pelanggan;
            jumlah++;
        }

        public Pelanggan dequeue() {
            if (isEmpty()) {
                return null;
            }

            Pelanggan pelanggan = data[front];
            data[front] = null;
            front = (front + 1) % data.length;
            jumlah--;

            return pelanggan;
        }

        public Pelanggan peek() {
            if (isEmpty()) {
                return null;
            }

            return data[front];
        }

        public int size() {
            return jumlah;
        }

        public boolean isEmpty() {
            return jumlah == 0;
        }

        public boolean isFull() {
            return jumlah == data.length;
        }

        public void tampilkan() {
            if (isEmpty()) {
                System.out.print("Kosong");
                return;
            }

            int posisi = front;

            for (int i = 0; i < jumlah; i++) {
                System.out.print(
                        data[posisi].getNomorAntrean()
                        + " (" + data[posisi].getStatus() + ")"
                );

                if (i < jumlah - 1) {
                    System.out.print(" -> ");
                }

                posisi = (posisi + 1) % data.length;
            }
        }
    }

    // ============================
    // 3. ARRAY LOKET
    // ============================
    static class ArrayLoket {

        private final QueueAntrian[] loket;

        public ArrayLoket(int jumlahLoket, int kapasitasPerLoket) {
            loket = new QueueAntrian[jumlahLoket];

            for (int i = 0; i < jumlahLoket; i++) {
                loket[i] = new QueueAntrian(kapasitasPerLoket);
            }
        }

        public int jumlahLoket() {
            return loket.length;
        }

        public QueueAntrian getLoket(int nomorLoket) {
            return loket[nomorLoket - 1];
        }

        public int cariLoketTerpendek() {
            int loketTerpilih = 0;

            for (int i = 1; i < loket.length; i++) {
                if (loket[i].size()
                        < loket[loketTerpilih].size()) {
                    loketTerpilih = i;
                }
            }

            return loketTerpilih + 1;
        }

        public void tampilkanSemuaLoket() {
            System.out.println("\n=== KONDISI SEMUA LOKET ===");

            for (int i = 0; i < loket.length; i++) {
                System.out.print(
                        "Loket " + (i + 1)
                        + " (" + loket[i].size() + " orang): "
                );

                loket[i].tampilkan();
                System.out.println();
            }
        }
    }

    // ============================
    // 4. STACK RIWAYAT LIFO
    // ============================
    static class StackRiwayat {

        private final Pelanggan[] data;
        private int top;

        public StackRiwayat(int kapasitas) {
            data = new Pelanggan[kapasitas];
            top = -1;
        }

        public void push(Pelanggan pelanggan) {
            if (isFull()) {
                System.out.println("Riwayat penuh!");
                return;
            }

            data[++top] = pelanggan;
        }

        public Pelanggan pop() {
            if (isEmpty()) {
                return null;
            }

            Pelanggan pelanggan = data[top];
            data[top--] = null;

            return pelanggan;
        }

        public Pelanggan peek() {
            if (isEmpty()) {
                return null;
            }

            return data[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public boolean isFull() {
            return top == data.length - 1;
        }

        public void tampilkan() {
            if (isEmpty()) {
                System.out.println(
                        "\nBelum ada riwayat layanan."
                );
                return;
            }

            System.out.println(
                    "\n=== RIWAYAT LAYANAN (LIFO) ==="
            );

            for (int i = top; i >= 0; i--) {
                data[i].tampilkanData();
            }
        }
    }

    // ============================
    // 5. VARIABEL PROGRAM
    // ============================
    static Scanner input = new Scanner(System.in);

    static ArrayLoket sistemLoket
            = new ArrayLoket(3, 50);

    static StackRiwayat riwayat
            = new StackRiwayat(100);

    static int nomorUrut = 1;

    // Pelanggan yang sedang dilayani
    static Pelanggan pelangganDilayani = null;

    // ============================
    // 6. PROGRAM UTAMA
    // ============================
    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=========================================");
            System.out.println("  SISTEM ANTRIAN MULTI LOKET - PROGRES 3");
            System.out.println("=========================================");
            System.out.println("1. Tambah Antrean (Distribusi Otomatis)");
            System.out.println("2. Panggil Pelanggan per Loket (FIFO)");
            System.out.println("3. Proses Pelayanan");
            System.out.println("4. Lihat Semua Antrean");
            System.out.println("5. Lihat Riwayat Layanan (LIFO)");
            System.out.println("6. Lihat Pelayanan Terakhir");
            System.out.println("7. Keluar");
            System.out.println("=========================================");
            System.out.print("Pilih menu: ");

            while (!input.hasNextInt()) {
                System.out.print("Masukkan angka menu: ");
                input.next();
            }

            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    tambahAntrean();
                    break;

                case 2:
                    panggilPelanggan();
                    break;

                case 3:
                    prosesPelayanan();
                    break;

                case 4:
                    sistemLoket.tampilkanSemuaLoket();
                    break;

                case 5:
                    riwayat.tampilkan();
                    break;

                case 6:
                    lihatPelayananTerakhir();
                    break;

                case 7:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilihan != 7);
    }

    // ============================
    // 7. TAMBAH ANTREAN
    // ============================
    static void tambahAntrean() {

        String nomor
                = String.format("A%03d", nomorUrut++);

        Pelanggan pelanggan
                = new Pelanggan(nomor);

        int nomorLoket
                = sistemLoket.cariLoketTerpendek();

        pelanggan.setLoket(nomorLoket);

        sistemLoket
                .getLoket(nomorLoket)
                .enqueue(pelanggan);

        System.out.println(
                "\nAntrean ditambahkan & diarahkan ke loket terpendek:"
        );

        pelanggan.tampilkanData();
    }

    // ============================
    // 8. PANGGIL PELANGGAN
    // ============================
    static void panggilPelanggan() {

        // Jika masih ada pelanggan yang sedang dilayani
        if (pelangganDilayani != null) {
            System.out.println(
                    "\nMasih ada pelanggan yang sedang dilayani:"
            );

            pelangganDilayani.tampilkanData();

            System.out.println(
                    "Selesaikan pelayanan terlebih dahulu "
                    + "melalui menu 3."
            );

            return;
        }

        System.out.print(
                "\nMasukkan nomor loket (1-"
                + sistemLoket.jumlahLoket()
                + "): "
        );

        while (!input.hasNextInt()) {
            System.out.print("Masukkan angka loket: ");
            input.next();
        }

        int nomorLoket = input.nextInt();

        if (nomorLoket < 1
                || nomorLoket > sistemLoket.jumlahLoket()) {

            System.out.println(
                    "Nomor loket tidak valid!"
            );

            return;
        }

        QueueAntrian queue
                = sistemLoket.getLoket(nomorLoket);

        if (queue.isEmpty()) {

            System.out.println(
                    "Tidak ada pelanggan di Loket "
                    + nomorLoket + "."
            );

            return;
        }

        // FIFO: mengambil pelanggan paling depan
        pelangganDilayani
                = queue.dequeue();

        // Status berubah menjadi sedang dilayani
        pelangganDilayani.setStatus(
                "Sedang Dilayani"
        );

        System.out.println(
                "\nPelanggan berhasil dipanggil:"
        );

        pelangganDilayani.tampilkanData();

        System.out.println(
                "\nPelanggan sekarang sedang dilayani "
                + "di Loket " + nomorLoket + "."
        );

        System.out.println(
                "Gunakan menu 3 untuk menyelesaikan pelayanan."
        );
    }

    // ============================
    // 9. PROSES PELAYANAN
    // ============================
    static void prosesPelayanan() {

        // Mengecek apakah ada pelanggan yang sedang dilayani
        if (pelangganDilayani == null) {

            System.out.println(
                    "\nTidak ada pelanggan yang sedang dilayani."
            );

            System.out.println(
                    "Silakan panggil pelanggan terlebih dahulu "
                    + "melalui menu 2."
            );

            return;
        }

        System.out.println(
                "\n========================================="
        );

        System.out.println(
                "          PROSES PELAYANAN"
        );

        System.out.println(
                "========================================="
        );

        System.out.println(
                "\nPelanggan yang sedang dilayani:"
        );

        pelangganDilayani.tampilkanData();

        System.out.println(
                "\nPetugas sedang memproses pelayanan..."
        );

        System.out.println(
                "Memeriksa data pelanggan..."
        );

        System.out.println(
                "Memproses kebutuhan pelanggan..."
        );

        System.out.println(
                "Pelayanan sedang berlangsung..."
        );

        System.out.println(
                "Pelayanan selesai."
        );

        // Mengubah status menjadi selesai
        pelangganDilayani.setStatus(
                "Selesai"
        );

        System.out.println(
                "\n=== PELAYANAN SELESAI ==="
        );

        pelangganDilayani.tampilkanData();

        // Memasukkan pelanggan ke Stack
        riwayat.push(pelangganDilayani);

        System.out.println(
                "\nData berhasil dicatat ke "
                + "riwayat layanan."
        );

     

        // Mengosongkan pelanggan yang sedang dilayani
        pelangganDilayani = null;
    }

    // ============================
    // 10. LIHAT PELAYANAN TERAKHIR
    // ============================
    static void lihatPelayananTerakhir() {

        Pelanggan pelanggan
                = riwayat.peek();

        if (pelanggan == null) {

            System.out.println(
                    "\nBelum ada pelanggan "
                    + "yang selesai dilayani."
            );

            return;
        }

        System.out.println(
                "\n=== PELAYANAN TERAKHIR ==="
        );

        pelanggan.tampilkanData();
    }
}