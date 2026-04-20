CREATE DATABASE gestion_paie;
USE gestion_paie;

CREATE TABLE employes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100),
    email VARCHAR(100),
    departement VARCHAR(50),
    date_embauche DATE,
    type VARCHAR(10),
    salaire_base DOUBLE,
    prime_performance DOUBLE,
    taux_horaire DOUBLE,
    heures_travaillees DOUBLE
);