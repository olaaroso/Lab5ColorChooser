package org.example.colorchooser;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.NumberStringConverter;

public class ColorChooserController {

    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;
    @FXML private Slider alphaSlider;

    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;
    @FXML private TextField alphaTextField;

    @FXML private Rectangle colorRectangle;

    public void initialize() {
        // Use NumberStringConverter for bidirectional binding
        NumberStringConverter intConverter = new NumberStringConverter("0");
        NumberStringConverter doubleConverter = new NumberStringConverter("0.0");

        // Bidirectional bindings: Slider <-> TextField
        Bindings.bindBidirectional(redTextField.textProperty(), redSlider.valueProperty(), intConverter);
        Bindings.bindBidirectional(greenTextField.textProperty(), greenSlider.valueProperty(), intConverter);
        Bindings.bindBidirectional(blueTextField.textProperty(), blueSlider.valueProperty(), intConverter);
        Bindings.bindBidirectional(alphaTextField.textProperty(), alphaSlider.valueProperty(), doubleConverter);

        // Listen for any slider or text changes and update the rectangle color
        redSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        greenSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        blueSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        alphaSlider.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());

        // Also listen to text changes (so direct typing updates the color)
        redTextField.textProperty().addListener((obs, oldVal, newVal) -> updateColor());
        greenTextField.textProperty().addListener((obs, oldVal, newVal) -> updateColor());
        blueTextField.textProperty().addListener((obs, oldVal, newVal) -> updateColor());
        alphaTextField.textProperty().addListener((obs, oldVal, newVal) -> updateColor());

        // Initialize the color once
        updateColor();
    }

    private void updateColor() {
        try {
            int red = (int) redSlider.getValue();
            int green = (int) greenSlider.getValue();
            int blue = (int) blueSlider.getValue();
            double alpha = alphaSlider.getValue();

            colorRectangle.setFill(Color.rgb(red, green, blue, alpha));
        } catch (NumberFormatException e) {
            // Ignore invalid input (like empty text fields)
        }
    }
}
