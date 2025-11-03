# Program Perhitungan Faktorial

## Deskripsi Program
Program ini menghitung nilai faktorial dari sebuah bilangan bulat positif yang dimasukkan pengguna.

## Cara Kerja Program

### Input
Program meminta pengguna memasukkan:
- **Bilangan bulat positif** (integer)

### Proses
Program menghitung faktorial menggunakan perulangan `for`:
- Faktorial dari n = n! = 1 × 2 × 3 × ... × n
- Dimulai dari faktorial = 1
- Loop dari i = 1 sampai i = bilangan
- Setiap iterasi: faktorial = faktorial × i

### Formula Faktorial
```
n! = 1 × 2 × 3 × ... × n

Contoh:
7! = 1 × 2 × 3 × 4 × 5 × 6 × 7 = 5040
```

### Output
Program menampilkan hasil faktorial dalam bahasa Jawa:
- "Faktorial teko [bilangan] iku = [hasil]"
- Arti: "Faktorial dari [bilangan] adalah = [hasil]"

## Cara Menjalankan
```bash
javac OneDay/Soal2point1.java
java OneDay.Soal2point1
```

## Screenshot Output

![Screenshot Soal2point1] ![alt text](<Screenshot 2025-11-03 151121.png>)

### Hasil Eksekusi Program:
```
Masukkan Bilangan Bulat Positif: 
7
Faktorial dari 7 adalah: 5040.0
```

### Penjelasan Perhitungan:
```
7! = 1 × 2 × 3 × 4 × 5 × 6 × 7
   = 2 × 3 × 4 × 5 × 6 × 7
   = 6 × 4 × 5 × 6 × 7
   = 24 × 5 × 6 × 7
   = 120 × 6 × 7
   = 720 × 7
   = 5040
```

## Contoh Output Lainnya

### Faktorial 5:
```
Masukkan Bilangan Bulat Positif: 
5
Faktorial teko 5 iku = 120.0
```

### Faktorial 10:
```
Masukkan Bilangan Bulat Positif: 
10
Faktorial teko 10 iku = 3628800.0
```

### Faktorial 0:
```
Masukkan Bilangan Bulat Positif: 
0
Faktorial teko 0 iku = 1.0
```

## Catatan Teknis
- Menggunakan tipe data `double` untuk menampung hasil faktorial yang besar
- Faktorial 0! = 1 (sesuai definisi matematika)
- Untuk bilangan besar (>20), hasil akan menjadi sangat besar atau overflow
- Program menggunakan output dalam bahasa Jawa: "teko" (dari) dan "iku" (adalah)