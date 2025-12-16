package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class StudentManagementController {

    @FXML private TextField searchField;

    @FXML private TableView<?> studentTable;
    @FXML private TableColumn<?, ?> colId;
    @FXML private TableColumn<?, ?> colFirst;
    @FXML private TableColumn<?, ?> colLast;
    @FXML private TableColumn<?, ?> colGender;
    @FXML private TableColumn<?, ?> colPhone;
    @FXML private TableColumn<?, ?> colFather;
    @FXML private TableColumn<?, ?> colAddress;

    @FXML private TextField txtId;
    @FXML private TextField txtPhone;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;

    @FXML private ComboBox<String> cmbGender;
    @FXML private ComboBox<String> cmbPosition;

    @FXML private Button btnClear;
    @FXML private Button btnDelete;
    @FXML private Button btnUpdate;
    @FXML private Button btnAdd;

    @FXML
    public void initialize() {
        cmbGender.getItems().addAll("Male", "Female");
        cmbPosition.getItems().addAll("Web Developer", "Designer", "Coordinator", "Marketing");
    }
}
