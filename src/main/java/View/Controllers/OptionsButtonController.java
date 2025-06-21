package View.Controllers;

import View.MusicPlayer;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

public class OptionsButtonController {

    @FXML
    private CheckBox musicCheckBox;

    @FXML
    private ComboBox<String> algorithmComboBox;

    @FXML
    private ComboBox<String> characterComboBox;

    private static String characterPath = "./resources/spongebob.png";
    private static String goalPath = "./resources/KrabbyPatty.png";

    @FXML
    public void initialize() {
        algorithmComboBox.getItems().addAll("BFS", "DFS", "Best");
        algorithmComboBox.setValue("BFS");

        characterComboBox.getItems().addAll("SpongeBob", "Patrick", "Squidward", "Mr. Krabs");
        characterComboBox.setValue("SpongeBob");
    }

    @FXML
    private void handleSaveSettings() {
        boolean musicOn = musicCheckBox.isSelected();
        String algorithm = algorithmComboBox.getValue();
        String character = characterComboBox.getValue();

        //handle music
        if (musicOn) {
            MusicPlayer.startMusic();
        } else {
            MusicPlayer.stopMusic();
        }

        //handle character
        setCharacterPath(getImageForCharacter(character));
        setGoalPath(getImageForGoal(character));

        //print settings
        System.out.println("Music: " + musicOn);
        System.out.println("Algorithm: " + algorithm);
        System.out.println("Character: " + character);

        //close window
        Stage stage = (Stage) musicCheckBox.getScene().getWindow();
        stage.close();
    }

    public String getCharacterPath() {
        return characterPath;
    }

    public void setCharacterPath(String characterPath) {
        OptionsButtonController.characterPath = characterPath;
    }

    public String getGoalPath() {
        return goalPath;
    }

    public void setGoalPath(String goalPath) {
        OptionsButtonController.goalPath = goalPath;
    }

    //image path by character
    private String getImageForCharacter(String characterName) {
        return switch (characterName) {
            case "Patrick" -> "./resources/Patrick.png";
            case "Squidward" -> "./resources/squidward.png";
            case "Mr. Krabs" -> "./resources/mrKrab.png";
            default -> "./resources/spongebob.png";
        };
    }

    //image path by character
    private String getImageForGoal(String characterName) {
        return switch (characterName) {
            case "Patrick" -> "./resources/PatricksHouse.png";
            case "Squidward" -> "./resources/Klarinet.png";
            case "Mr. Krabs" -> "./resources/Dollar.png";
            default -> "./resources/KrabbyPatty.png";
        };
    }
}
