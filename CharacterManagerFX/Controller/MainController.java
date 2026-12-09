package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Character;
import model.CharacterManager;
import model.CharacterType;

public class MainController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> roleComboBox;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Button addButton;

    @FXML
    private Label feedbackLabel;

    @FXML
    private TableView<Character> characterTable;

    @FXML
    private TableColumn<Character, String> nameColumn;

    @FXML
    private TableColumn<Character, CharacterType> roleColumn;

    @FXML
    private TableColumn<Character, Integer> levelColumn;

    @FXML
    private TableColumn<Character, Integer> hpColumn;

    @FXML
    private TableColumn<Character, Integer> atkColumn;

    @FXML
    private Label statusLabel;

    private final CharacterManager manager = new CharacterManager();
    private final ObservableList<Character> characterList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        roleComboBox.setItems(FXCollections.observableArrayList(CharacterType.values()));
        roleComboBox.getSelectionModel().selectFirst();

        SpinnerValueFactory<Integer> levelFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1);
        levelSpinner.setValueFactory(levelFactory);

        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        levelColumn.setCellValueFactory(new PropertyValueFactory<>("level"));
        hpColumn.setCellValueFactory(new PropertyValueFactory<>("hitPoints"));
        atkColumn.setCellValueFactory(new PropertyValueFactory<>("attackPower"));

        characterTable.setItems(characterList);
        updateStatusBar();
    }

    @FXML
    public void handleAddCharacter() {
        String name = nameField.getText();
        CharacterType type = roleComboBox.getValue();
        Integer level = levelSpinner.getValue();

        try {
            if (name == null || name.trim().isEmpty()) {
                setFeedback("Error: Nama karakter tidak boleh kosong.", true);
                return;
            }
            if (manager.isNameTaken(name)) {
                setFeedback("Error: Nama karakter '" + name.trim() + "' sudah terdaftar.", true);
                return;
            }

            Character newChar = new Character(name, type, level != null ? level : 1);
            boolean added = manager.addCharacter(newChar);

            if (added) {
                refreshTable();
                updateStatusBar();
                nameField.clear();
                levelSpinner.getValueFactory().setValue(1);
                setFeedback("Berhasil menambahkan " + newChar.getName() + " (" + newChar.getType() + ").", false);
            } else {
                setFeedback("Error: Gagal menambahkan karakter.", true);
            }
        } catch (IllegalArgumentException e) {
            setFeedback("Error: " + e.getMessage(), true);
        }
    }

    private void refreshTable() {
        characterList.setAll(manager.getAllCharacters());
    }

    private void updateStatusBar() {
        int total = manager.getTotalCharacters();
        double avgLevel = manager.getAverageLevel();
        statusLabel.setText(String.format("Total Characters: %d | Average Level: %.1f", total, avgLevel));
    }

    private void setFeedback(String message, boolean isError) {
        feedbackLabel.setText(message);
        if (isError) {
            feedbackLabel.setStyle("-fx-text-fill: #d9534f; -fx-font-weight: bold;");
        } else {
            feedbackLabel.setStyle("-fx-text-fill: #2e7d32; -fx-font-weight: bold;");
        }
    }
}