-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 03 Des 2025 pada 15.00
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `toko_gym`
--

CREATE DATABASE IF NOT EXISTS toko_gym;
USE toko_gym;

CREATE USER IF NOT EXISTS 'owner'@'localhost';
CREATE USER IF NOT EXISTS 'kasir'@'localhost';

-- --------------------------------------------------------

--
-- Struktur dari tabel `detail_transaksi`
--

CREATE TABLE IF NOT EXISTS `detail_transaksi` (
  `id_detail_transaksi` char(10) NOT NULL,
  `id_transaksi` char(10) NOT NULL,
  `id_produk` char(10) DEFAULT NULL,
  `quantity` int(11) NOT NULL,
  `harga_satuan` decimal(12,2) NOT NULL,
  `subtotal` decimal(12,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `detail_transaksi`
--

INSERT INTO `detail_transaksi` (`id_detail_transaksi`, `id_transaksi`, `id_produk`, `quantity`, `harga_satuan`, `subtotal`) VALUES
('DTR0001', 'TR0001', 'PRD0001', 1, 313000.00, 313000.00),
('DTR0002', 'TR0001', 'PRD0006', 1, 105000.00, 105000.00),
('DTR0003', 'TR0001', 'PRD0007', 1, 55000.00, 55000.00),
('DTR0004', 'TR0002', 'PRD0011', 1, 120000.00, 120000.00),
('DTR0005', 'TR0002', 'PRD0012', 1, 50000.00, 50000.00),
('DTR0006', 'TR0003', 'PRD0012', 1, 50000.00, 50000.00),
('DTR0007', 'TR0004', 'PRD0004', 1, 250000.00, 250000.00),
('DTR0008', 'TR0004', 'PRD0008', 1, 25000.00, 25000.00),
('DTR0009', 'TR0004', 'PRD0013', 3, 30000.00, 90000.00),
('DTR0010', 'TR0005', 'PRD0003', 1, 220000.00, 220000.00),
('DTR0011', 'TR0005', 'PRD0005', 1, 420000.00, 420000.00),
('DTR0012', 'TR0006', 'PRD0014', 1, 70000.00, 70000.00),
('DTR0013', 'TR0007', 'PRD0002', 2, 285000.00, 570000.00),
('DTR0014', 'TR0008', 'PRD0011', 1, 120000.00, 120000.00),
('DTR0015', 'TR0009', 'PRD0008', 1, 25000.00, 25000.00),
('DTR0016', 'TR0010', 'PRD0001', 1, 313000.00, 313000.00),
('DTR0017', 'TR0011', 'PRD0003', 1, 220000.00, 220000.00),
('DTR0018', 'TR0012', 'PRD0005', 1, 420000.00, 420000.00),
('DTR0019', 'TR0013', 'PRD0004', 1, 250000.00, 250000.00),
('DTR0020', 'TR0014', 'PRD0006', 1, 105000.00, 105000.00),
('DTR0021', 'TR0015', 'PRD0001', 1, 313000.00, 313000.00),
('DTR0022', 'TR0016', 'PRD0012', 1, 50000.00, 50000.00),
('DTR0023', 'TR0017', 'PRD0006', 1, 105000.00, 105000.00),
('DTR0024', 'TR0018', 'PRD0002', 1, 285000.00, 285000.00),
('DTR0025', 'TR0019', 'PRD0007', 1, 55000.00, 55000.00),
('DTR0026', 'TR0020', 'PRD0005', 1, 420000.00, 420000.00),
('DTR0027', 'TR0021', 'PRD0001', 1, 313000.00, 313000.00),
('DTR0028', 'TR0022', 'PRD0002', 1, 285000.00, 285000.00),
('DTR0029', 'TR0023', 'PRD0003', 1, 220000.00, 220000.00),
('DTR0030', 'TR0024', 'PRD0004', 1, 250000.00, 250000.00),
('DTR0031', 'TR0025', 'PRD0006', 1, 105000.00, 105000.00),
('DTR0032', 'TR0026', 'PRD0007', 1, 55000.00, 55000.00),
('DTR0033', 'TR0027', 'PRD0008', 1, 35000.00, 35000.00),
('DTR0034', 'TR0028', 'PRD0008', 1, 25000.00, 25000.00),
('DTR0035', 'TR0029', 'PRD0011', 1, 120000.00, 120000.00),
('DTR0036', 'TR0030', 'PRD0012', 1, 50000.00, 50000.00),
('DTR0037', 'TR0031', 'PRD0013', 1, 30000.00, 30000.00),
('DTR0038', 'TR0032', 'PRD0014', 1, 70000.00, 70000.00),
('DTR0039', 'TR0033', 'PRD0015', 1, 15000.00, 15000.00),
('DTR0040', 'TR0034', 'PRD0001', 1, 313000.00, 313000.00),
('DTR0041', 'TR0034', 'PRD0010', 1, 45000.00, 45000.00),
('DTR0042', 'TR0035', 'PRD0010', 2, 45000.00, 90000.00);

-- --------------------------------------------------------

--
-- Struktur dari tabel `kategori_produk`
--

CREATE TABLE IF NOT EXISTS `kategori_produk` (
  `id_kategori_produk` char(10) NOT NULL,
  `nama_kategori` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kategori_produk`
--

INSERT INTO `kategori_produk` (`id_kategori_produk`, `nama_kategori`) VALUES
('KP0001', 'Suplemen'),
('KP0002', 'Vitamin'),
('KP0003', 'Alat Latihan'),
('KP0004', 'abcd');

-- --------------------------------------------------------

--
-- Struktur dari tabel `produk`
--

CREATE TABLE IF NOT EXISTS `produk` (
  `id_produk` char(10) NOT NULL,
  `id_kategori_produk` char(10) NOT NULL,
  `nama_produk` varchar(255) NOT NULL,
  `harga` decimal(12,2) NOT NULL,
  `is_available` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `produk`
--

INSERT INTO `produk` (`id_produk`, `id_kategori_produk`, `nama_produk`, `harga`, `is_available`) VALUES
('PRD0001', 'KP0001', 'L-Men Platinum Whey 500g', 313000.00, 1),
('PRD0002', 'KP0001', 'Evolene EvoWhey Protein 1kg', 285000.00, 1),
('PRD0003', 'KP0001', 'Rimbalife Whey Protein 1kg', 220000.00, 1),
('PRD0004', 'KP0001', 'Fitlife Whey Protein 1kg', 250000.00, 1),
('PRD0005', 'KP0001', 'Muscle First Whey Protein 2lbs', 420000.00, 1),
('PRD0006', 'KP0002', 'NutriMax Vitamin D3', 105000.00, 1),
('PRD0007', 'KP0002', 'Holisticare Ester C 30 Tablet', 55000.00, 1),
('PRD0008', 'KP0002', 'Fitlife Multivitamin Daily', 35000.00, 1),
('PRD0009', 'KP0002', 'Rimbalife Vitamin C Plus', 25000.00, 1),
('PRD0010', 'KP0002', 'Evolene Vita Boost Tablet', 45000.00, 1),
('PRD0011', 'KP0003', 'Dumbbell 10kg', 120000.00, 1),
('PRD0012', 'KP0003', 'Resistance Band', 50000.00, 1),
('PRD0013', 'KP0003', 'Jump Rope Aluminium Handle', 30000.00, 1),
('PRD0014', 'KP0003', 'Matras Yoga 10mm', 70000.00, 1),
('PRD0015', 'KP0003', 'Hand Grip', 15000.00, 0),
('PRD0016', 'KP0004', 'Fitlife Whey Protein 5Kg', 5000000.00, 0);

-- --------------------------------------------------------

--
-- Struktur dari tabel `stok`
--

CREATE TABLE IF NOT EXISTS `stok` (
  `id_stok` char(10) NOT NULL,
  `id_produk` char(10) NOT NULL,
  `jumlah_stok` int(11) NOT NULL,
  `last_update` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `stok`
--

INSERT INTO `stok` (`id_stok`, `id_produk`, `jumlah_stok`, `last_update`) VALUES
('STK0001', 'PRD0001', 117, '2025-12-03 19:41:08'),
('STK0002', 'PRD0002', 119, '2025-12-03 12:00:39'),
('STK0003', 'PRD0003', 120, '2025-11-18 22:08:47'),
('STK0004', 'PRD0004', 120, '2025-12-03 19:21:36'),
('STK0005', 'PRD0005', 119, '2025-12-03 19:23:14'),
('STK0006', 'PRD0006', 100, '2025-12-03 19:03:19'),
('STK0007', 'PRD0007', 100, '2025-11-18 22:08:47'),
('STK0008', 'PRD0008', 100, '2025-11-18 22:08:47'),
('STK0009', 'PRD0009', 100, '2025-11-18 22:08:47'),
('STK0010', 'PRD0010', 97, '2025-12-03 19:42:58'),
('STK0011', 'PRD0011', 50, '2025-11-18 22:08:47'),
('STK0012', 'PRD0012', 50, '2025-11-18 22:08:47'),
('STK0013', 'PRD0013', 50, '2025-11-18 22:08:47'),
('STK0014', 'PRD0014', 50, '2025-11-18 22:08:47'),
('STK0015', 'PRD0015', 50, '2025-11-18 22:08:47'),
('STK0016', 'PRD0016', 100, '2025-12-03 19:29:38');

-- --------------------------------------------------------

--
-- Struktur dari tabel `transaksi`
--

CREATE TABLE IF NOT EXISTS `transaksi` (
  `id_transaksi` char(10) NOT NULL,
  `id_user` char(10) NOT NULL,
  `total_harga` decimal(12,2) NOT NULL,
  `tanggal` datetime NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `transaksi`
--

INSERT INTO `transaksi` (`id_transaksi`, `id_user`, `total_harga`, `tanggal`) VALUES
('TR0001', 'USR0004', 473000.00, '2025-11-19 00:24:09'),
('TR0002', 'USR0004', 170000.00, '2025-11-19 00:24:09'),
('TR0003', 'USR0002', 397100.00, '2025-11-19 00:24:09'),
('TR0004', 'USR0002', 368000.00, '2025-11-23 10:15:00'),
('TR0005', 'USR0005', 490000.00, '2025-11-23 14:40:00'),
('TR0006', 'USR0003', 365000.00, '2025-11-23 19:25:00'),
('TR0007', 'USR0002', 570000.00, '2025-11-24 09:50:00'),
('TR0008', 'USR0005', 305000.00, '2025-11-24 16:35:00'),
('TR0009', 'USR0003', 170000.00, '2025-11-24 20:10:00'),
('TR0010', 'USR0002', 313000.00, '2025-11-25 11:00:00'),
('TR0011', 'USR0004', 220000.00, '2025-11-25 13:20:00'),
('TR0012', 'USR0003', 420000.00, '2025-11-25 18:45:00'),
('TR0013', 'USR0002', 250000.00, '2025-11-26 10:30:00'),
('TR0014', 'USR0004', 105000.00, '2025-11-26 15:55:00'),
('TR0015', 'USR0003', 313000.00, '2025-11-26 19:05:00'),
('TR0016', 'USR0002', 50000.00, '2025-11-27 12:15:00'),
('TR0017', 'USR0002', 105000.00, '2025-11-27 17:00:00'),
('TR0018', 'USR0003', 285000.00, '2025-11-27 21:00:00'),
('TR0019', 'USR0002', 55000.00, '2025-11-28 09:45:00'),
('TR0020', 'USR0003', 420000.00, '2025-11-28 14:10:00'),
('TR0021', 'USR0003', 313000.00, '2025-11-28 18:00:00'),
('TR0022', 'USR0002', 285000.00, '2025-11-29 11:30:00'),
('TR0023', 'USR0003', 220000.00, '2025-11-29 16:50:00'),
('TR0024', 'USR0003', 250000.00, '2025-11-29 20:30:00'),
('TR0025', 'USR0002', 105000.00, '2025-11-30 10:40:00'),
('TR0026', 'USR0003', 55000.00, '2025-11-30 15:10:00'),
('TR0027', 'USR0003', 35000.00, '2025-12-01 10:25:00'),
('TR0028', 'USR0002', 25000.00, '2025-12-01 14:35:00'),
('TR0029', 'USR0003', 120000.00, '2025-12-01 18:10:00'),
('TR0030', 'USR0003', 50000.00, '2025-12-02 09:00:00'),
('TR0031', 'USR0002', 30000.00, '2025-12-02 14:00:00'),
('TR0032', 'USR0002', 70000.00, '2025-12-02 18:00:00'),
('TR0033', 'USR0003', 15000.00, '2025-12-02 20:00:00'),
('TR0034', 'USR0002', 358000.00, '2025-12-03 19:41:08'),
('TR0035', 'USR0002', 90000.00, '2025-12-03 19:42:58');

-- --------------------------------------------------------

--
-- Struktur dari tabel `user`
--

CREATE TABLE IF NOT EXISTS `user` (
  `user_id` char(10) NOT NULL,
  `password` varchar(100) NOT NULL,
  `username` varchar(255) NOT NULL,
  `role` varchar(10) NOT NULL,
  `is_active` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `user`
--

INSERT INTO `user` (`user_id`, `password`, `username`, `role`, `is_active`) VALUES
('USR0001', 'admin1234', 'Syadeta Abid', 'Owner', 1),
('USR0002', 'kasir1234', 'Aldi Wijaya', 'Kasir', 1),
('USR0003', 'kasir1234', 'Kaoruko Waguri', 'Kasir', 0),
('USR0004', 'kasir1234', 'Zidane Akbari', 'Kasir', 1),
('USR0005', 'kasir1234', 'Dafi Ramadhan', 'Kasir', 1),
('USR0006', 'admin1234', 'ABCD', 'Owner', 0);

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `detail_transaksi`
--
ALTER TABLE `detail_transaksi`
  ADD PRIMARY KEY (`id_detail_transaksi`),
  ADD KEY `id_transaksi` (`id_transaksi`),
  ADD KEY `id_produk` (`id_produk`);

--
-- Indeks untuk tabel `kategori_produk`
--
ALTER TABLE `kategori_produk`
  ADD PRIMARY KEY (`id_kategori_produk`);

--
-- Indeks untuk tabel `produk`
--
ALTER TABLE `produk`
  ADD PRIMARY KEY (`id_produk`),
  ADD KEY `id_kategori_produk` (`id_kategori_produk`);

--
-- Indeks untuk tabel `stok`
--
ALTER TABLE `stok`
  ADD PRIMARY KEY (`id_stok`),
  ADD KEY `id_produk` (`id_produk`);

--
-- Indeks untuk tabel `transaksi`
--
ALTER TABLE `transaksi`
  ADD PRIMARY KEY (`id_transaksi`),
  ADD KEY `id_user` (`id_user`);

--
-- Indeks untuk tabel `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`);

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `detail_transaksi`
--
ALTER TABLE `detail_transaksi`
  ADD CONSTRAINT `detail_transaksi_ibfk_1` FOREIGN KEY (`id_transaksi`) REFERENCES `transaksi` (`id_transaksi`),
  ADD CONSTRAINT `detail_transaksi_ibfk_2` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`);

--
-- Ketidakleluasaan untuk tabel `produk`
--
ALTER TABLE `produk`
  ADD CONSTRAINT `produk_ibfk_1` FOREIGN KEY (`id_kategori_produk`) REFERENCES `kategori_produk` (`id_kategori_produk`);

--
-- Ketidakleluasaan untuk tabel `stok`
--
ALTER TABLE `stok`
  ADD CONSTRAINT `stok_ibfk_1` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`);

--
-- Ketidakleluasaan untuk tabel `transaksi`
--
ALTER TABLE `transaksi`
  ADD CONSTRAINT `transaksi_ibfk_1` FOREIGN KEY (`id_user`) REFERENCES `user` (`user_id`);


GRANT ALL PRIVILEGES ON toko_gym.* TO 'owner'@'localhost';

GRANT SELECT ON toko_gym.produk TO 'kasir'@'localhost';
GRANT SELECT ON toko_gym.kategori_produk TO 'kasir'@'localhost';
GRANT SELECT, INSERT ON toko_gym.transaksi TO 'kasir'@'localhost';
GRANT SELECT, INSERT ON toko_gym.detail_transaksi TO 'kasir'@'localhost';
GRANT SELECT, UPDATE ON toko_gym.stok TO 'kasir'@'localhost';
GRANT SELECT ON toko_gym.user TO 'kasir'@'localhost';

FLUSH PRIVILEGES;
  
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
