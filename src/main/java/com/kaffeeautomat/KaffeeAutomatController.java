package com.kaffeeautomat;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.TilePane;

import javax.swing.*;
import java.util.Arrays;
import java.util.List;

public class KaffeeAutomatController {

    // Verbindung zur FXML Datei
    @FXML private Label preisLabel;
    @FXML private Label guthabenLabel;
    @FXML private TextArea logArea;
    @FXML private Button bezahlenButton;

    // Deine Backend-Klassen
    private DbManager dbManager;
    private MunzenRechner munzenRechner;
    private Kasse kasse;


    @FXML private TilePane kaffeeSortesList;
    private List<Kaffeesorte> kaffeeSortes;

    // Status
    private KaffeeAutomat aktuelleWahl;
    private double eingeworfenesGeld = 0.0;

    // Diese Methode wird automatisch gestartet, wenn das Fenster öffnet
    @FXML
    public void initialize() {

        setKaffeeSortesView();
    }

    private void setKaffeeSortesView() {
        kaffeeSortes = Arrays.asList(Kaffeesorte.values());

        kaffeeSortesList.setAlignment(Pos.CENTER);
        kaffeeSortesList.getChildren().clear();
        for (Kaffeesorte sorte : kaffeeSortes) {
            Button btn = new Button(sorte.getName() + " \n " + sorte.getPreis() + " Euro");
            btn.setPrefWidth(200);
            btn.setPrefHeight(60);
            btn.setAlignment(Pos.CENTER);

            btn.setOnAction(event -> onItemClicked(sorte.name()));

            kaffeeSortesList.getChildren().add(btn);
        }
    }

    private void onItemClicked(String text) {
        System.out.println(text);
    }

}