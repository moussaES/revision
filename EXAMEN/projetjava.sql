-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 13, 2025 at 10:49 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `projetjava`
--

-- --------------------------------------------------------

--
-- Table structure for table `bureau`
--

CREATE TABLE `bureau` (
  `id` int(11) NOT NULL,
  `nom` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bureau`
--

INSERT INTO `bureau` (`id`, `nom`) VALUES
(1, 'Bureau Finance'),
(2, 'Direction Générale'),
(3, 'Salle d’Attente'),
(4, 'Service Technique');

-- --------------------------------------------------------

--
-- Table structure for table `visiteur`
--

CREATE TABLE `visiteur` (
  `id` int(11) NOT NULL,
  `nom` varchar(100) DEFAULT NULL,
  `prenom` varchar(100) DEFAULT NULL,
  `bureau` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `visiteur`
--

INSERT INTO `visiteur` (`id`, `nom`, `prenom`, `bureau`) VALUES
(1, 'Diop', 'Bass', 'Bureau Finance'),
(8, 'Faye', 'Modou', 'Direction Générale'),
(9, 'kffjf', 'hbvcjn', 'Direction Générale'),
(10, 'rewqod', ' ncmx,', 'Salle d’Attente'),
(11, 'tghfdsjakml', 'vbncdsm', 'Direction Générale'),
(12, 'ghfdjsk', 'dfdtr4', 'Bureau Finance'),
(13, 'hgfjk', '4gfik', 'Bureau Finance'),
(14, 'ww', 'ww', 'Bureau Finance'),
(15, 'io', 'hh', 'Bureau Finance'),
(16, 'jfckm', 'bnvmc', 'Bureau Finance'),
(17, 'ytjf', 'fj', 'Bureau Finance'),
(18, 'okk', 'ijjj', 'Bureau Finance'),
(19, 'yiy', 'nb', 'Bureau Finance'),
(20, 'hghfdj', 'ffy', 'Bureau Finance'),
(21, 'okk', 'ujuu', 'Bureau Finance'),
(22, 'aaa', 'aaa', 'Bureau Finance'),
(23, 'fkdkvjjg', 'fnfnjj', 'Bureau Finance'),
(24, 'chchjc', 'cdd', 'Direction Générale'),
(25, 'bcbdh', 'sdjjd', 'Salle d’Attente'),
(26, 'fjfjf', 'jcjjc', 'Bureau Finance'),
(27, 'jchjbcc', 'cjjjc', 'Bureau Finance');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bureau`
--
ALTER TABLE `bureau`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `visiteur`
--
ALTER TABLE `visiteur`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bureau`
--
ALTER TABLE `bureau`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `visiteur`
--
ALTER TABLE `visiteur`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
