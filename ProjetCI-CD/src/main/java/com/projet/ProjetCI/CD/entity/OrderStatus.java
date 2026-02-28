package com.projet.ProjetCI.CD.entity;

public enum OrderStatus {
    PENDING,        // Commande créée
    LOCKED,         // Verrouillée (stock réservé)
    PAYMENT_PENDING,// En attente de paiement
    CONFIRMED,      // Paiement validé
    CANCELLED,
    REFUNDED
}
