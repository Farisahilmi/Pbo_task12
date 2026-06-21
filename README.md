# Java CRUD - Mahasiswa Management System

Project sederhana Java CRUD yang terhubung ke MySQL database menggunakan JDBC.

## 📌 Deskripsi
Aplikasi ini dibuat untuk melakukan operasi dasar CRUD (Create, Read, Delete) data mahasiswa menggunakan Java Console Application.

## ⚙️ Teknologi yang digunakan
- Java (JDK 8+)
- MySQL Database
- JDBC (MySQL Connector)
- CLI (Command Line Interface)

## 🗄️ Struktur Database

Database: `java_crud`

Tabel: `mahasiswa`

```sql
CREATE TABLE mahasiswa (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100),
    nim VARCHAR(50),
    jurusan VARCHAR(100)
);