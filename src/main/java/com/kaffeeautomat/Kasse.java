package com.kaffeeautomat;

//todo Check is it required or not
public class Kasse {
    private MunzenRechner rechner;
    private DbManager db; // Die verbindung zur Datenbank

    // Konstruktor mit baide Werkzeuge entgegen
    public Kasse(MunzenRechner rechner, DbManager db) {
        this.rechner = rechner; // Recher verbindung
        this.db = db; // DB Verbindung
    }

    public boolean bezahlen(String produkt, double preis, double barZahlung,  double kartenZahlung) {
        db.speichereVerkauf(produkt, preis, barZahlung, kartenZahlung);

        return true;
    }
}
