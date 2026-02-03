package com.kaffeeautomat;


import java.util.HashMap;

public class MunzenRechner {

//    private HashMap<Integer, Integer> bestand = new HashMap<>();
//    public MunzenRechner(){
//
//        bestand.put(1, 20); // 20 Stuck X 1 Cent
//        bestand.put(2, 20);
//        bestand.put(5, 20);
//        bestand.put(10, 20); // 20 Stuck X 10 Cent
//        bestand.put(20, 20);
//        bestand.put(50, 20);
//        bestand.put(100, 20);
//        bestand.put(200, 20);
//    }
//
//
//    public double berechneRukgeld(double preis, double barZahlung){
//        double ergebnis = barZahlung - preis;
//        return ergebnis;
//    }
//
//    public void einzahlen(int wertInCent){
//        int alteAnzahl = bestand.getOrDefault(wertInCent, 0);
//        bestand.put(wertInCent, alteAnzahl + 1);
//    }
//    public boolean auszahlen(int wertInCent) {
//        int anzahl = bestand.getOrDefault(wertInCent, 0);
//        if (anzahl > 0){
//            bestand.put(wertInCent, anzahl - 1);
//            return true; // Erfolgreich asuzahlen
//        }
//        return false; // Munze nicht da!
//    }import com.sun.source.tree.BreakTree;
//
//import java.util.HashMap;
//
//    public class MunzenRechner {
//
//        private HashMap<Integer, Integer> bestand = new HashMap<>();
//        public MunzenRechner(){
//
//            bestand.put(1, 20); // 20 Stuck X 1 Cent
//            bestand.put(2, 20);
//            bestand.put(5, 20);
//            bestand.put(10, 20); // 20 Stuck X 10 Cent
//            bestand.put(20, 20);
//            bestand.put(50, 20);
//            bestand.put(100, 20);
//            bestand.put(200, 20);
//        }
//
//
//        public double berechneRukgeld(double preis, double barZahlung){
//            double ergebnis = barZahlung - preis;
//            return ergebnis;
//        }
//
//    public void zeigBestand() {
//        System.out.println("\n--- Aktueller Munzenbestand im Automaten ---");
//        // Sortieren fur schnoe Ausgabe (2 Euro zuerst)
//        int[] sorten = {200, 100, 50, 20, 10};
//        for (int munzen : sorten) {
//            int anzahl = bestand.getOrDefault(munzen, 0);
//            System.out.printf("Munze %.2f Euro : %d Stuck%n", (munzen / 100.0), anzahl);
//        }
//    }

}

