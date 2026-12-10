package hr.algebra.jelsanili;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Label;

public class ParkoviController {

    @FXML
    private TableView<Park> tvParkovi;

    @FXML
    private TableColumn<Park, String> tcNaziv;

    @FXML
    private Label lblDetalji;

    @FXML
    private void initialize() {
        tcNaziv.setCellValueFactory(new PropertyValueFactory<>("naziv"));

        try {
            tvParkovi.setItems(FXCollections.observableArrayList(
                    new Park("Ogledni park A", 120.5, 1980),
                    new Park("Ogledni park B", 85.0, 1995)
            ));
        } catch (NeispravnaPovrsinaParkaException e) {
            lblDetalji.setText(e.getMessage());
        }
    }

    @FXML
    private void prikaziDetalje() {
        Park odabraniPark = tvParkovi.getSelectionModel().getSelectedItem();

        if (odabraniPark == null) {
            lblDetalji.setText("Prvo odaberi park u tablici.");
            return;
        }

        lblDetalji.setText(
                odabraniPark.getNaziv()
                        + " – površina: " + odabraniPark.getPovrsinaKm2() + " km²"
                        + ", godina proglašenja: " + odabraniPark.getGodinaProglasenja()
        );
    }



}
