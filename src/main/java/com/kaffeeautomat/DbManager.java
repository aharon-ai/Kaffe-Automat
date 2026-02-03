package com.kaffeeautomat;

import java.sql.*;
import java.util.List;

public class DbManager {

    // Der Pfad zur Datenbank-Datei. JDBC erstellt sie automatisch.
    private static final String URL = "jdbc:sqlite:kaffee_datenbank.db";

    // Konstruktor: Erstellt die Tabelle, falls sie noch nicht da ist
    public DbManager() {
        createNewTable();
    }

    private Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("FEHLER: Konnte keine Verbindung herstellen: " + e.getMessage());
        }
        return conn;
    }

    private void createNewTable() {
        // SQL-Befehl: Erstelle Tabelle "verkaeufe", wenn nicht existent
        String sql = "CREATE TABLE IF NOT EXISTS verkaeufe (\n"
                + " id integer PRIMARY KEY,\n"
                + " produkt text NOT NULL,\n"
                + " preis real,\n"
                + " barzahlung real,\n"  // Wir speichern die Liste der Münzen als Text (z.B. "[1.0, 0.5]")
                + " kartenzahlung real,\n"
                + " zeitstempel text\n"
                + ");";

        // Try-with-resources schließt die Verbindung automatisch
        try (Connection conn = this.connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql); // Befehl ausführen
            // System.out.println("Datenbank-Tabelle geprüft/erstellt.");

        } catch (SQLException e) {
            System.out.println("FEHLER beim Erstellen der Tabelle: " + e.getMessage());
        }
    }

    // Methode zum Speichern eines Verkaufs
    public void speichereVerkauf(String produkt, double preis, Double barZahlung, Double kartenZahlung) {
        String sql = "INSERT INTO verkaeufe(produkt, preis, barzahlung, kartenzahlung, zeitstempel) VALUES(?,?,?,?, datetime('now'))";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, produkt);
            pstmt.setDouble(2, preis);
            pstmt.setString(3, barZahlung.toString()); // Java Liste zu String konvertieren
            pstmt.setString(4, kartenZahlung.toString());

            pstmt.executeUpdate();
            System.out.println("-> (SQL) Verkauf in Datenbank gespeichert.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}

