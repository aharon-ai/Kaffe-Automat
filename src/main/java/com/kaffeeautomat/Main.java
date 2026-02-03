package com.kaffeeautomat;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        // --- Deine Initialisierungen ---
//        DbManager sqlDatenbank = new DbManager();
//        MunzenRechner munzenRechner = new MunzenRechner();
//
//        //        DB an die klasse Kasse ubergeben.
//        Kasse meineKasse = new Kasse(munzenRechner, sqlDatenbank);
//
//
//        double barZahlung = 0;
//        double kartenZahlung = 0;
//        KaffeeAutomat meinAuswahl = null; // Wichtig: Erstmal null setzen
//        boolean weitermahcen = true; // Schalter für die Schleife
//
//        Scanner scanner = new Scanner(System.in);
//
//
//        // Liste erstellen
//        ArrayList<KaffeeAutomat> kaffeAufwahl = new ArrayList<>();
//        kaffeAufwahl.add(new KaffeeAutomat(Kaffeesorte.KAFFEE));
//        kaffeAufwahl.add(new KaffeeAutomat(Kaffeesorte.MILCHKAFFEE));
//        kaffeAufwahl.add(new KaffeeAutomat(Kaffeesorte.ESPRESS));
//        kaffeAufwahl.add(new KaffeeAutomat(Kaffeesorte.CAPPUCCINO));
//        kaffeAufwahl.add(new KaffeeAutomat(Kaffeesorte.LATTE_MACCHIATO));
//        kaffeAufwahl.add(new KaffeeAutomat(Kaffeesorte.FILTERKAFFEE));
//
//        while (weitermahcen) {
//
//            System.out.println();
//            System.out.println("--- Willkommen beim Kaffee-Automat ---");
//            System.out.println("Bitte wählen Sie:");
//            System.out.println("0 - Exit");
//            System.out.println("1 - Kaffee");
//            System.out.println("2 - Milchkaffee");
//            System.out.println("3 - Espresso");
//            System.out.println("4 - Cappuccino");
//            System.out.println("5 - Latte Macchiatto");
//            System.out.println("6 - Filterkaffee");
//            System.out.print("Ihre Wahl: ");
//
//            int auswahl = 0;
//            try {
//                auswahl = scanner.nextInt();
//            } catch (InputMismatchException e) {
//                System.out.println("FEHLER: Sie haben einen Buchstaben eingegeben. Bitte nur Zahlen 1 bis 6!");
//                scanner.nextLine(); // WICHTIG: Puffer leeren, sonst Endlosschleife!
//                continue; // Springt sofort zum Anfang der while-Schleife zurück
//            }
//
//            if (auswahl == 0) {
//                System.out.println("Auf Wiedersehen! Der Automat schaltet ab.");
//                weitermahcen = false;
//                break;
//            } else if (auswahl < 1 || auswahl > 6) {
//                System.out.println("FEHLER: Bitte eine Zahl zwischen 1 und 6 wählen (oder 0 zum Beenden).");
//                continue;
//            }
//
//            meinAuswahl = kaffeAufwahl.get(auswahl - 1);
//            meineKasse.bezahlen(meinAuswahl.kaffeesorte.getAnzeigeName(), meinAuswahl.preis, barZahlung, kartenZahlung);
//
//            System.out.println("Deine Auswahl ist: ein " + meinAuswahl.kaffeesorte.getAnzeigeName());
//            System.out.printf("Bitte zahlen Sie %.2f Euro%n", meinAuswahl.preis);
//
////      Zahlungsmetode
//
//            boolean zahlunsErfolgreich = false;
//            scanner.nextLine();
//            while (!zahlunsErfolgreich) {
//                System.out.println("Zahlen Sie Bar? (ja-'j'/nein-'n') ");
//                String zahlungsMethode = scanner.nextLine();
//
//                try {
//                    if (zahlungsMethode.equalsIgnoreCase("j")) {
//                        System.out.println("Bitte Münzen einwerfen (Betrag eingeben): ");
//                        barZahlung = scanner.nextDouble();
//                        if (barZahlung < 0) {
//                            System.out.println("Fahler: Negavier eintrag ist nicht mooglich. ");
//                            scanner.nextLine();
//                            continue;
//                        }
//                        kartenZahlung = 0;
//                        zahlunsErfolgreich = true;
//                    } else if (zahlungsMethode.equalsIgnoreCase("n")) {
//                        System.out.println("Geben Sie Ihre (Betrag eingeben): ");
//                        kartenZahlung = scanner.nextDouble(); // Kann Fahler werfen!
//
//                        if (kartenZahlung < 0) {
//                            System.out.println("Fahler: Negativer Zahlung ist nicht moglich");
//                            continue;
//                        }
//                        barZahlung = 0;
//                        zahlunsErfolgreich = true;// Eine gultige Eingabe
//                    } else {
//                        System.out.println("ACHTUNG: Ungultige Betrag eingabe"); // Schleife läuft weiter, fragt erneut
//                    }
//                } catch (RuntimeException e) {
//                    System.out.println("FAHLER: Ungultige Geldbetrag!!!!");
//                    scanner.nextLine();
//                }
//            }
//
//            // Berechung des Ruckgelds!!!
//
//            double gesammtBetrag = barZahlung + kartenZahlung;
//            double differenz = munzenRechner.berechneRukgeld(meinAuswahl.preis, gesammtBetrag);
//
//            if (differenz >= 0) {
//                System.out.printf("Vielen Dank! Ihr Euckgeld: %.2f Euro%n ", differenz);
//                System.out.println("Kaffee wird zubereitet...");
//
//                if (differenz > 0) {
//                    differenz = Math.round(differenz * 100); // In Cent umwandeln und runden
//                    int[] munze = new int[]{200, 100, 50, 20, 10, 5, 2, 1};
//                    int i = 0;
//                    while (differenz > 0 && i < munze.length) {
//                        while (differenz >= munze[i]) {
//                            differenz = differenz - munze[i];
//                            System.out.println("Rückgeld Münze: " + (munze[i] / 100.00) + " Euro");
//                            munzenRechner.auszahlen(munze[i]);
//                        }
//                        i++;
//                    }
//                }
//
//            } else {
//                // Zu wenig gezahlt
//                System.out.printf("Das reicht nicht! Es Fehlt noch %.2f Euro%n", differenz);
//
//            }
//
//            System.out.printf("Die Kaffeebestand ist: %d Gramm%n", meinAuswahl.kaffeeBohneBestandBerechnen());
//            System.out.printf("Die Milchbestand ist: %d ml%n", meinAuswahl.milchBestandBerechnen());
////
////
////            int aktuellerBohnenRest = meinAuswahl.kaffeeBohneBestandBerechnen();
////            int aktuellerMilchRest = meinAuswahl.milchBestandBerechnen();
//
////            System.out.printf("Restbestand im Tank -> Bohnen: %d g | Milch: %d ml%n", aktuellerBohnenRest, aktuellerMilchRest);
//
//            // Bestände anzeigen
//            munzenRechner.zeigBestand();
//        }
//        scanner.close();
//    }
    }
}
