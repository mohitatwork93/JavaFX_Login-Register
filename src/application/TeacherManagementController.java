package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TeacherManagementController {

    @FXML private TextField searchField;

    @FXML private TableView<?> teacherTable;
    @FXML private TableColumn<?, ?> colId;
    @FXML private TableColumn<?, ?> colFirst;
    @FXML private TableColumn<?, ?> colLast;
    @FXML private TableColumn<?, ?> colGender;
    @FXML private TableColumn<?, ?> colPhone;
    @FXML private TableColumn<?, ?> colSubject;
    @FXML private TableColumn<?, ?> colHireDate;

    @FXML private TextField txtId;
    @FXML private TextField txtPhone;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;

    @FXML private ComboBox<String> cmbGender;
    @FXML private ComboBox<String> cmbSubject;

    @FXML private Button btnClear;
    @FXML private Button btnDelete;
    @FXML private Button btnUpdate;
    @FXML private Button btnAdd;

    @FXML
    public void initialize() {

        // ComboBox Data
        cmbGender.getItems().addAll("Male", "Female");

        cmbSubject.getItems().addAll(
                "Mathematics", "English", "Physics", "Chemistry",
                "Biology", "Computer Science", "History",
                "Geography", "Economics"
        );
    }
}
