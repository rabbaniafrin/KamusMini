
package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    private Kamus kamus = new Kamus();

    @Override
    public void start(Stage stage) {

        // Judul aplikasi
        Label title = new Label("Kamus Mini");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        title.setTextFill(Color.web("#183B2B"));

        Label subtitle = new Label(
                "English - Indonesian Dictionary"
        );
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setTextFill(Color.GRAY);

        // Pilihan bahasa
        Label bahasaLabel = new Label("Pilih Arah Terjemahan");
        bahasaLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        ComboBox<String> pilihanBahasa = new ComboBox<>();

        pilihanBahasa.getItems().addAll(
                "English → Indonesia",
                "Indonesia → English"
        );

        pilihanBahasa.setValue("English → Indonesia");
        pilihanBahasa.setMaxWidth(Double.MAX_VALUE);
        pilihanBahasa.setPrefHeight(40);

        // Input pencarian
        Label searchLabel = new Label("Cari Kosakata");
        searchLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        TextField inputKata = new TextField();
        inputKata.setPromptText("Masukkan kata bahasa Inggris...");
        inputKata.setPrefHeight(42);

        inputKata.setStyle(
                "-fx-background-radius: 8;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-color: #cccccc;" +
                        "-fx-font-size: 14px;"
        );

        // Mengubah petunjuk input sesuai bahasa
        pilihanBahasa.setOnAction(event -> {

            if (pilihanBahasa.getValue().equals("English → Indonesia")) {
                inputKata.setPromptText(
                        "Masukkan kata bahasa Inggris..."
                );
            } else {
                inputKata.setPromptText(
                        "Masukkan kata bahasa Indonesia..."
                );
            }

            inputKata.clear();
        });

        // Tombol pencarian
        Button btnCari = new Button("Terjemahkan");
        btnCari.setPrefHeight(40);
        btnCari.setPrefWidth(130);

        btnCari.setStyle(
                "-fx-background-color: #183B2B;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        Button btnHapus = new Button("Hapus");
        btnHapus.setPrefHeight(40);
        btnHapus.setPrefWidth(90);

        btnHapus.setStyle(
                "-fx-background-color: #eeeeee;" +
                        "-fx-text-fill: #333333;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        HBox tombol = new HBox(10, btnCari, btnHapus);
        tombol.setAlignment(Pos.CENTER_LEFT);

        // Hasil terjemahan
        Label hasilJudul = new Label("HASIL TERJEMAHAN");
        hasilJudul.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        hasilJudul.setTextFill(Color.GRAY);

        Label hasilKata = new Label(
                "Hasil pencarian akan muncul di sini"
        );

        hasilKata.setFont(Font.font("Arial", 17));
        hasilKata.setTextFill(Color.web("#183B2B"));
        hasilKata.setWrapText(true);

        VBox kotakHasil = new VBox(12, hasilJudul, hasilKata);
        kotakHasil.setPadding(new Insets(20));

        kotakHasil.setStyle(
                "-fx-background-color: #edf4ef;" +
                        "-fx-background-radius: 10;"
        );

        // Jumlah kosakata
        Label jumlahKata = new Label(
                "Total kosakata: " + kamus.jumlahKata()
        );

        jumlahKata.setFont(Font.font("Arial", 13));
        jumlahKata.setTextFill(Color.GRAY);

        // Fungsi pencarian dua arah
        btnCari.setOnAction(event -> {

            String kata = inputKata.getText();

            try {

                if (kata == null || kata.trim().isEmpty()) {
                    throw new IllegalArgumentException(
                            "Masukkan kata terlebih dahulu!"
                    );
                }

                String hasil;

                if (pilihanBahasa.getValue().equals("English → Indonesia")) {

                    hasil = kamus.cariKata(kata);

                } else {

                    hasil = kamus.cariIndonesia(kata);

                }

                if (hasil == null) {
                    throw new Exception(
                            "Kata tidak ditemukan di kamus!"
                    );
                }

                hasilKata.setText(
                        kata.trim() + " = " + hasil
                );

                hasilKata.setTextFill(Color.web("#183B2B"));

            } catch (IllegalArgumentException e) {

                tampilkanPeringatan(e.getMessage());

            } catch (Exception e) {

                tampilkanPeringatan(e.getMessage());

                hasilKata.setText("Kata tidak ditemukan");
                hasilKata.setTextFill(Color.RED);
            }
        });

        // Fungsi hapus
        btnHapus.setOnAction(event -> {

            inputKata.clear();

            hasilKata.setText(
                    "Hasil pencarian akan muncul di sini"
            );

            hasilKata.setTextFill(Color.web("#183B2B"));
        });

        // Tekan Enter untuk mencari
        inputKata.setOnAction(event -> btnCari.fire());

        // Layout utama
        VBox root = new VBox(15);

        root.setPadding(new Insets(30));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #f7f7ef;");

        root.getChildren().addAll(
                title,
                subtitle,
                bahasaLabel,
                pilihanBahasa,
                searchLabel,
                inputKata,
                tombol,
                kotakHasil,
                jumlahKata
        );

        root.setPrefWidth(420);
        root.setPrefHeight(550);

        Scene scene = new Scene(root);

        stage.setTitle("Kamus Mini - English Indonesia");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    // Method untuk menampilkan peringatan
    private void tampilkanPeringatan(String pesan) {

        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
