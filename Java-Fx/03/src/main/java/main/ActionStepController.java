package main;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import java.util.List;

public class ActionStepController {

    // En-tête
    @FXML private Label actionIndexLabel;
    @FXML private Label title;

    @FXML private TabPane tabPane;

    // Onglet Info
    @FXML private Tab infoTab;
    @FXML private TextField inputName;
    @FXML private Spinner<Integer> index;
    @FXML private Spinner<Integer> delay;
    @FXML private TextArea comment;
    @FXML private Label robot;
    @FXML private Label type;

    // Onglets Position et Specific
    @FXML private Tab positionTab;
    @FXML private ScrollPane positionPane;
    @FXML private Tab specificTab;

    // Onglet Condition
    @FXML private Tab conditionTab;
    @FXML private GridPane conditionGrid;
    @FXML private ComboBox<String> typeComboBox;
    @FXML private Label maxTriesLabel;
    @FXML private Spinner<Integer> maxTriesSpinner;

    private IntegerProperty indexProperty;
    private IntegerProperty delayProperty;
    private IntegerProperty maxTriesProperty;

    @FXML
    private void initialize() {
        index.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, Integer.MAX_VALUE, 0));
        delay.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, Integer.MAX_VALUE, 0));
        maxTriesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, Integer.MAX_VALUE, 0));

        commitOnFocusLost(index);
        commitOnFocusLost(delay);
        commitOnFocusLost(maxTriesSpinner);

        indexProperty = bridge(index);
        delayProperty = bridge(delay);
        maxTriesProperty = bridge(maxTriesSpinner);

        // Le titre de l'onglet suit le type de condition sélectionné
        typeComboBox.valueProperty().addListener((obs, old, val) ->
                conditionTab.setText("Cond. (" + (val == null ? "None" : val) + ")"));
    }

    /** Un Spinner éditable ne valide la saisie qu'avec Entrée : on force le commit à la perte du focus. */
    private static void commitOnFocusLost(Spinner<Integer> spinner) {
        spinner.getEditor().focusedProperty().addListener((obs, was, isNow) -> {
            if (!isNow) {
                try {
                    spinner.increment(0);
                } catch (NumberFormatException e) {
                    spinner.getEditor().setText(String.valueOf(spinner.getValue()));
                }
            }
        });
    }

    /** Propriété int synchronisée dans les deux sens avec le Spinner. */
    private static IntegerProperty bridge(Spinner<Integer> spinner) {
        IntegerProperty p = new SimpleIntegerProperty(spinner.getValue());
        p.addListener((o, ov, nv) -> spinner.getValueFactory().setValue(nv.intValue()));
        spinner.valueProperty().addListener((o, ov, nv) -> {
            if (nv != null) p.set(nv);
        });
        return p;
    }

    // ---- En-tête ----
    public void setActionIndex(int actionIndex) { actionIndexLabel.setText(String.valueOf(actionIndex)); }
    public void setTitle(String actionName, String stepName) { title.setText(actionName + " - " + stepName); }

    // ---- Onglet Info ----
    public StringProperty nameProperty()    { return inputName.textProperty(); }
    public StringProperty commentProperty() { return comment.textProperty(); }
    public IntegerProperty indexProperty()  { return indexProperty; }
    public IntegerProperty delayProperty()  { return delayProperty; }
    public void setRobotName(String name)   { robot.setText(name); }
    public void setActionType(String t)     { type.setText(t); }

    // ---- Onglets Position et Specific ----
    public void setPositionContent(Node node)  { positionPane.setContent(node); }
    public void setPositionTabLabel(String s)  { positionTab.setText("Pos (" + s + ")"); }
    public void setSpecificContent(Node node)  { specificTab.setContent(node); }

    // ---- Onglet Condition ----
    public void setConditionTypes(List<String> types) {
        typeComboBox.setItems(FXCollections.observableArrayList(types));
    }
    public ComboBox<String> typeComboBox()    { return typeComboBox; }
    public IntegerProperty maxTriesProperty() { return maxTriesProperty; }

    public void setMaxTriesVisible(boolean visible) {
        maxTriesLabel.setVisible(visible);
        maxTriesSpinner.setVisible(visible);
    }

    public GridPane getConditionGrid() { return conditionGrid; }
    public TabPane getTabPane()        { return tabPane; }
}