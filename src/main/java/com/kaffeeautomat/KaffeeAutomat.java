package com.kaffeeautomat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class KaffeeAutomat {



//    defekt, kaffeeBestand (2000 Gramm Kaffeebohnen), milchBestand (200 Gramm Milchpulver), tassen, transaktionsHistorie, auffuellen()

    private boolean defekt;
    private int kaffeeBestand = 2000;
    private int milchBestand = 200;
    private int tassen; //todo need to be discussed
    private List<String> transaktionsHistorie; //todo need to create class for Transaction
    private Random random = new Random();

    public void auffuellen() {}

    public void getraenkZubereiten(boolean defekt) {
        // 1. Deffekt erzeugen
        if(this.defekt) {
            return;
        }
        // 2. Mahlwerk-Simulation (2% Wahrscheinlichkeit)
        if (random.nextInt(100) < 2) {
            this.defekt = true;
            System.out.println("Achtung, das Gerät ist defekt.");
            return;
        }
    }



//todo add functions - bestandPruefen(), transaktionSpeichern(), anzahlKaffeeAusgabe()

}

// 2. Mahlwerk-Simulation (2% Wahrscheinlichkeit)
//    public void getraenkZubereiten(boolean mitMilch) {
//        if (this.defekt) {
//            return;
//        }
//        if (random.nextInt(100) > 2) {
//            this.defekt = true;
//            String massage = "Automat ist defekt, bitte repariere es";
//            System.out.printf(massage);
////            transaktionSpeichern(massage);
//            return;
//        }
//        if (kaffeeBestand >= 25 && (!mitMilch || milchBestand >= 10) {
//            kaffeeBestand -= 25;
//            if (mitMilch) {
//                milchBestand -= 10;
//            }
//            tassen++;
//            System.out.println("Kaffee wird ausgegeben...");
//            transaktionSpeichern("Tasse Kaffee erzeugt" + (mitMilch ? " mit Milch" : ""));
//
//        private void transaktionSpeichern(String eintrag) {
//            transaktionsHistorie.add(eintrag);
////        }
////
////        private void anzahlKaffeeAusgabe() {
////            System.out.println("Gesamtzahl der ausgegebenen Tassen: " + tassen);
//        }
//
//
//}

