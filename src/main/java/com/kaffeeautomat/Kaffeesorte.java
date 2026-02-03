package com.kaffeeautomat;

public enum Kaffeesorte {
    KAFFEE(1, "Kaffee", 1.35, 25, 0 ),
    MILCHKAFFEE(2, "Milchkaffe", 1.80, 25, 10),
    ESPRESS(3, "Espresso", 1.50, 25, 0 ),
    CAPPUCCINO(4, "Cappuccino", 2.0, 25, 10 ),
    LATTE_MACCHIATO(5, "Latte Macchiato", 1.90,25,10),
    FILTERKAFFEE(6,"Filterkaffee", 1.60, 25, 0 );

    private final int id;
    private final String name;
    private final double preis;
    private final int kaffeeBestand;
    private final int milchBestand;

    Kaffeesorte(int id, String name, double preis, int kaffeeBestand, int milchBestand) {
        this.id = id;
        this.name = name;
        this.preis = preis;
        this.kaffeeBestand = kaffeeBestand;
        this.milchBestand = milchBestand;
    }

    public String getName(){
        return name;
    }

    public double getPreis() {
        return preis;
    }

    public int getKaffeeBestand() {
        return kaffeeBestand;
    }

    public int getMilchBestand() {
        return milchBestand;
    }
}

