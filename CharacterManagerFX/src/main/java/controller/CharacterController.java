
package controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import model.Character;
import model.CharacterManager;
import model.CharacterType;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private Label nameCounter;

    @FXML
    private ComboBox<CharacterType> roleComboBox;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Button saveButton;

    @FXML
    private Label feedbackLabel;

    @FXML
    private ComboBox<String> filterCombo;

    @FXML
    private Label filterHeader;

    @FXML
    private FlowPane cardsBox;

    @FXML
    private Label detailLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Button deleteButton;

    private final CharacterManager manager = new CharacterManager();

    private Character selectedCharacter;
    private VBox selectedCard;
    private boolean errorShowing = false;

    @FXML
    public void initialize() {
        roleComboBox.setItems(
                FXCollections.observableArrayList(CharacterType.values())
        );
        roleComboBox.getSelectionModel().selectFirst();

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );

        filterCombo.setItems(
                FXCollections.observableArrayList(
                        "ALL", "WARRIOR", "MAGE", "ARCHER"
                )
        );
        filterCombo.setValue("ALL");

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            int count = newValue.length();
            nameCounter.setText(count + "/20");

            saveButton.setDisable(newValue.trim().isEmpty());

            if (errorShowing) {
                feedbackLabel.setText("");
                errorShowing = false;
            }
        });

        saveButton.setDisable(true);

        refreshCards();
        updateStatusBar();
    }

    @FXML
    public void handleSave() {
        String name = nameField.getText();
        CharacterType type = roleComboBox.getValue();
        Integer level = levelSpinner.getValue();

        if (!manager.validateName(name)) {
            setFeedback(
                    "Error: Nama harus diisi dan maksimal 20 karakter.",
                    true
            );
            return;
        }

        if (manager.isNameTaken(name)) {
            setFeedback("Error: Nama karakter sudah terdaftar.", true);
            return;
        }

        try {
            Character character = new Character(
                    name,
                    type,
                    level != null ? level : 1
            );

            if (manager.addCharacter(character)) {
                refreshCards();
                updateStatusBar();

                setFeedback(
                        "Berhasil menambahkan " + character.getName() + ".",
                        false
                );

                resetForm();
            } else {
                setFeedback("Gagal menambahkan karakter.", true);
            }

        } catch (IllegalArgumentException e) {
            setFeedback("Error: " + e.getMessage(), true);
        }
    }

    @FXML
    public void handleNameKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            feedbackLabel.setText("Form berhasil dibersihkan.");
            errorShowing = false;
            event.consume();
        }
    }

    private void resetForm() {
        nameField.clear();
        levelSpinner.getValueFactory().setValue(1);
        saveButton.setDisable(true);
    }

    @FXML
    public void handleFilter() {
        refreshCards();
    }

    private void refreshCards() {
        cardsBox.getChildren().clear();

        String selectedFilter = filterCombo.getValue();

        java.util.List<Character> characters;

        if (selectedFilter == null || selectedFilter.equals("ALL")) {
            characters = manager.getAllCharacters();
        } else {
            CharacterType type = CharacterType.valueOf(selectedFilter);
            characters = manager.findByType(type);
        }

        filterHeader.setText(
                characters.size() + " dari " + manager.getTotalCharacters()
        );

        for (Character character : characters) {
            VBox card = createCharacterCard(character);
            cardsBox.getChildren().add(card);
        }

        if (selectedCharacter != null
                && !manager.getAllCharacters().contains(selectedCharacter)) {
            selectedCharacter = null;
            selectedCard = null;
            detailLabel.setText("Pilih karakter untuk melihat detail.");
            deleteButton.setDisable(true);
        }

        if (selectedCharacter != null) {
            updateSelectedCard();
        }
    }

    private VBox createCharacterCard(Character character) {
        VBox card = new VBox(8);
        card.setPrefWidth(190);
        card.setMinHeight(145);
        card.setStyle(cardStyle(false, false));

        Label name = new Label(character.getName());
        name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label role = new Label("Role: " + character.getType());
        Label level = new Label("Level: " + character.getLevel());
        Label hp = new Label("HP: " + character.getHitPoints());
        Label attack = new Label("Attack: " + character.getAttackPower());

        card.getChildren().addAll(name, role, level, hp, attack);

        card.setOnMouseEntered(event -> {
            boolean selected = character == selectedCharacter;
            card.setStyle(cardStyle(true, selected));
        });

        card.setOnMouseExited(event -> {
            boolean selected = character == selectedCharacter;
            card.setStyle(cardStyle(false, selected));
        });

       
card.setOnMouseClicked(event -> {

    if (event.getClickCount() == 2) {
        // Double-click: pilih kartu dan salin nama ke form
        selectedCharacter = character;
        selectedCard = card;

        updateSelectedCard();
        updateDetail(character);

        nameField.setText(character.getName());
        nameField.requestFocus();
        nameField.positionCaret(nameField.getText().length());

    } else if (selectedCharacter == character) {
        // Klik kartu yang sama: batalkan pilihan
        selectedCharacter = null;
        selectedCard = null;

        detailLabel.setText("Pilih karakter untuk melihat detail.");
        updateSelectedCard();

    } else {
        // Klik kartu lain: pindahkan pilihan
        selectedCharacter = character;
        selectedCard = card;

        updateSelectedCard();
        updateDetail(character);
    }
});


        return card;
    }

    private String cardStyle(boolean hover, boolean selected) {
        String background;

        if (selected) {
            background = "#bfdbfe";
        } else if (hover) {
            background = "#e0e7ff";
        } else {
            background = "#ffffff";
        }

        String border = selected ? "#2563eb" : "#cbd5e1";
        int borderWidth = selected ? 2 : 1;

        return "-fx-background-color: " + background + ";"
                + "-fx-border-color: " + border + ";"
                + "-fx-border-width: " + borderWidth + ";"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 15;"
                + "-fx-cursor: hand;";
    }

    private void updateSelectedCard() {
        for (javafx.scene.Node node : cardsBox.getChildren()) {
            if (node instanceof VBox) {
                VBox card = (VBox) node;
                card.setStyle(cardStyle(false, card == selectedCard));
            }
        }

        deleteButton.setDisable(selectedCharacter == null);
    }

    private void updateDetail(Character character) {
        detailLabel.setText(
                "Selected: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttackPower()
        );
    }

    @FXML
    public void handleDelete() {
        if (selectedCharacter == null) {
            return;
        }

        String name = selectedCharacter.getName();

        if (manager.removeCharacter(name)) {
            selectedCharacter = null;
            selectedCard = null;

            refreshCards();
            updateStatusBar();

            detailLabel.setText("Pilih karakter untuk melihat detail.");
            setFeedback("Karakter " + name + " berhasil dihapus.", false);
            deleteButton.setDisable(true);
        }
    }

    private void updateStatusBar() {
        statusLabel.setText(
                String.format(
                        "Total Characters: %d | Average Level: %.1f",
                        manager.getTotalCharacters(),
                        manager.getAverageLevel()
                )
        );
    }

    private void setFeedback(String message, boolean isError) {
        feedbackLabel.setText(message);
        errorShowing = isError;

        if (isError) {
            feedbackLabel.setStyle(
                    "-fx-text-fill: #d9534f; -fx-font-weight: bold;"
            );
        } else {
            feedbackLabel.setStyle(
                    "-fx-text-fill: #2e7d32; -fx-font-weight: bold;"
            );
        }
    }
}

