-- XAMPP-Lite
-- version 8.4.1
-- https://xampplite.sf.net/
--
-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : mar. 06 mai 2025 à 20:48
-- Version du serveur : 11.4.4-MariaDB-log
-- Version de PHP : 8.4.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `sysrec_db`
--

-- --------------------------------------------------------

--
-- Structure de la table `interaction`
--

CREATE TABLE `interaction` (
  `id` int(11) NOT NULL,
  `note` int(11) DEFAULT NULL CHECK (`note` >= 1 and `note` <= 5),
  `id_utilisateur` int(11) DEFAULT NULL,
  `id_ressource` int(11) DEFAULT NULL,
  `dateConsultation` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `interaction`
--

INSERT INTO `interaction` (`id`, `note`, `id_utilisateur`, `id_ressource`, `dateConsultation`) VALUES
(7, 5, 1, 1, '2024-01-20'),
(8, 4, 2, 2, '2024-02-22'),
(9, 3, 3, 3, '2024-03-12'),
(10, 4, 1, 4, '2024-04-05'),
(11, 5, 2, 5, '2024-04-16'),
(12, 2, 3, 6, '2024-03-26'),
(13, 5, 7, 7, '2024-03-01'),
(14, 5, 1, 1, '2024-01-20'),
(15, 4, 2, 2, '2024-02-22'),
(16, 3, 3, 3, '2024-03-12'),
(17, 4, 1, 4, '2024-04-05'),
(18, 5, 2, 5, '2024-04-16'),
(19, 2, 3, 6, '2024-03-26'),
(20, 5, 7, 7, '2024-03-01'),
(21, 3, 1, 2, '2024-05-01'),
(22, 4, 1, 3, '2024-05-02'),
(23, 5, 1, 5, '2024-05-03'),
(24, 2, 2, 3, '2024-05-01'),
(25, 3, 2, 6, '2024-05-02'),
(26, 5, 3, 1, '2024-05-01'),
(27, 4, 3, 4, '2024-05-02'),
(28, 3, 3, 7, '2024-05-03'),
(29, 5, 4, 2, '2024-05-01'),
(30, 4, 4, 3, '2024-05-02'),
(31, 3, 4, 5, '2024-05-03'),
(32, 4, 1, 2, '2024-01-15'),
(33, 5, 1, 3, '2024-01-18'),
(34, 4, 2, 2, '2024-01-20'),
(35, 3, 2, 3, '2024-02-01'),
(36, 5, 2, 6, '2024-02-10'),
(37, 4, 3, 3, '2024-02-12'),
(38, 2, 3, 6, '2024-03-05'),
(40, 4, 1, 2, '2024-01-15'),
(41, 5, 1, 3, '2024-01-18'),
(42, 4, 2, 2, '2024-01-20'),
(43, 3, 2, 3, '2024-02-01'),
(44, 5, 2, 6, '2024-02-10'),
(45, 4, 3, 3, '2024-02-12'),
(46, 2, 3, 6, '2024-03-05'),
(47, 5, 3, 8, '2024-03-20'),
(48, 3, 4, 2, '2024-02-28'),
(49, 4, 4, 6, '2024-03-10'),
(50, 5, 4, 8, '2024-03-22'),
(51, 4, 5, 2, '2024-03-01'),
(52, 3, 5, 3, '2024-03-05'),
(53, 4, 5, 8, '2024-03-28'),
(54, 3, 6, 3, '2024-03-30'),
(55, 4, 6, 6, '2024-04-01'),
(56, 5, 6, 8, '2024-04-05');

-- --------------------------------------------------------

--
-- Structure de la table `ressource`
--

CREATE TABLE `ressource` (
  `id` int(11) NOT NULL,
  `categorie` varchar(50) DEFAULT NULL,
  `difficulte` varchar(50) DEFAULT NULL,
  `titre` varchar(150) DEFAULT NULL,
  `description` text DEFAULT NULL,
  `type` varchar(50) DEFAULT NULL,
  `motCle` varchar(255) DEFAULT NULL,
  `datePublication` date DEFAULT NULL,
  `dateSoumise` date DEFAULT NULL,
  `statut` varchar(50) DEFAULT NULL,
  `id_utilisateur` int(11) DEFAULT NULL,
  `lien` varchar(255) DEFAULT NULL,
  `moyennedesnotes` double DEFAULT 0,
  `nbvues` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `ressource`
--

INSERT INTO `ressource` (`id`, `categorie`, `difficulte`, `titre`, `description`, `type`, `motCle`, `datePublication`, `dateSoumise`, `statut`, `id_utilisateur`, `lien`, `moyennedesnotes`, `nbvues`) VALUES
(1, 'Programmation', 'Facile', 'Introduction à Python', 'Cours basique pour débuter avec Python.', 'PDF', 'python,débutant', '2024-01-15', '2024-01-10', 'publiée', 4, 'https://exemple.com/python_intro.pdf', 5, 1),
(2, 'Base de données', 'Moyen', 'SQL ', 'Requêtes SQL complexes.', 'Vidéo', 'sql,requête', '2024-02-20', '2024-02-18', 'en attente', 5, 'https://exemple.com/sql_avance.mp4', 4, 1),
(3, 'Mathématiques', 'Difficile', 'Algèbre Linéaire', 'Matrices, vecteurs et transformations.', 'PDF', 'maths,algèbre', '2024-03-10', '2024-03-05', 'publiée', 4, 'https://exemple.com/algebre.pdf', 3, 1),
(4, 'Développement Web', 'Facile', 'HTML & CSS', 'Créer des pages web simples.', 'Vidéo', 'html,css', '2024-04-01', '2024-03-28', 'Publié', 6, 'https://exemple.com/html_css.mp4', 4, 1),
(5, 'IA', 'Difficile', 'Introduction au Machine Learning', 'Concepts de base en ML.', 'PDF', 'ml,ia', '2024-04-15', '2024-04-12', 'publiée', 5, 'https://exemple.com/ml_intro.pdf', 5, 1),
(6, 'Gestion de projet', 'Moyen', 'Scrum et Agile', 'Méthodes agiles pour les projets.', 'Vidéo', 'scrum,agile,gestion', '2024-03-25', '2024-03-20', 'Publié', 6, 'https://exemple.com/scrum.mp4', 2, 1),
(7, 'Cybersécurité', 'Moyen', 'Bases de la cybersécurité', 'Comprendre les menaces et protections.', 'PDF', 'sécurité,réseaux', '2024-02-28', '2024-02-25', 'publiée', 4, 'https://exemple.com/securite.pdf', 5, 1),
(8, 'Java', 'Intermédiaire', 'java', 'Java', NULL, 'java', '1970-01-01', '2025-04-30', 'En attente', 5, 'H:\\Linux - RHEL - Linux Commands.pdf', 0, 0);

-- --------------------------------------------------------

--
-- Structure de la table `utilisateur`
--

CREATE TABLE `utilisateur` (
  `id` int(11) NOT NULL,
  `nom` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `mdp` varchar(100) NOT NULL,
  `role` enum('ETUDIANT','ENSEIGNANT') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `utilisateur`
--

INSERT INTO `utilisateur` (`id`, `nom`, `email`, `mdp`, `role`) VALUES
(1, 'ali', 'ali@gmail.com', '123', 'ETUDIANT'),
(2, 'Sara Gharbi', 'sara.g@example.com', 'mdp456', 'ETUDIANT'),
(3, 'mohamed', 'mohamed@gmail.com', '123', 'ETUDIANT'),
(4, 'Rim Trabelsi', 'rim.t@example.com', 'rimmdp', 'ENSEIGNANT'),
(5, 'Hichem Belhaj', 'hichem.b@example.com', 'pass123', 'ENSEIGNANT'),
(6, 'eya', 'eya@gmail.com', '123', 'ENSEIGNANT'),
(7, 'Omar Saidi', 'omar.s@example.com', 'omarpass', 'ETUDIANT'),
(14, 'sana', 'sana@gmail.com', 'sana', 'ETUDIANT'),
(15, 'islem', 'islem@gmail.com', '123', 'ETUDIANT'),
(16, 'test', 'test@gmail.com', 'test', 'ETUDIANT'),
(17, 'fr', 'fr@gmail.com', '123', 'ETUDIANT'),
(18, 'ff', 'ff@gmail.com', '123', 'ETUDIANT'),
(19, 'ss', 'ss@gmail.com', '123', 'ETUDIANT'),
(20, 'ahmed', 'ahmed@gmail.com', '123', 'ENSEIGNANT'),
(21, 'aa', 'aa@gmail.com', '123', 'ETUDIANT'),
(22, 'sana', 'sana1@gmail.com', '123', 'ENSEIGNANT');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `interaction`
--
ALTER TABLE `interaction`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_utilisateur` (`id_utilisateur`),
  ADD KEY `id_ressource` (`id_ressource`);

--
-- Index pour la table `ressource`
--
ALTER TABLE `ressource`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_utilisateur` (`id_utilisateur`);

--
-- Index pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `interaction`
--
ALTER TABLE `interaction`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=57;

--
-- AUTO_INCREMENT pour la table `ressource`
--
ALTER TABLE `ressource`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=41;

--
-- AUTO_INCREMENT pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `interaction`
--
ALTER TABLE `interaction`
  ADD CONSTRAINT `interaction_ibfk_1` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateur` (`id`),
  ADD CONSTRAINT `interaction_ibfk_2` FOREIGN KEY (`id_ressource`) REFERENCES `ressource` (`id`);

--
-- Contraintes pour la table `ressource`
--
ALTER TABLE `ressource`
  ADD CONSTRAINT `ressource_ibfk_1` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateur` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
