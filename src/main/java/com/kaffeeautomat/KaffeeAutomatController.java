package com.kaffeeautomat;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.TilePane;

import java.util.Arrays;
import java.util.List;

public class KaffeeAutomatController {

    // Verbindung zur FXML Datei
    @FXML private Label preisLabel;
    @FXML private Label guthabenLabel;
    @FXML private TextArea logArea;
    @FXML private Button bezahlenButton;

    // Deine Backend-Klassen
    private SupabaseClient supabaseClient;
    private MunzenRechner munzenRechner;
    private Kasse kasse;


    @FXML private TilePane kaffeeSortesList;
    private List<Kaffeesorte> kaffeeSortes;

    // Status
    private KaffeeAutomat aktuelleWahl;
    private double eingeworfenesGeld = 0.0;

    // Diese Methode wird automatisch gestartet, wenn das Fenster Ã¶ffnet
    @FXML
    public void initialize() {
        this.munzenRechner = new MunzenRechner();
        this.supabaseClient = createSupabaseClient();
        this.kasse = new Kasse(munzenRechner, supabaseClient);

        setKaffeeSortesView();
    }

    private SupabaseClient createSupabaseClient() {
        SupabaseClient client = new SupabaseClient();
        if (!client.isConfigured() && logArea != null) {
            logArea.appendText("Supabase configuration missing; disable the sale log until required environment variables are provided.\n");
        }
        return client;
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

