package application;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ManageApprovalsController {
	
	@FXML private TableView<?> teacherApprovalTable;
	@FXML private TableColumn<?, ?> TFirstName;
	@FXML private TableColumn<?, ?> TLastName;
	@FXML private TableColumn<?, ?> TGender;
	@FXML private TableColumn<?, ?> TPhone;
	@FXML private TableColumn<?, ?> TSubject;
	@FXML private TableColumn<?, ?> TAction;
	
	
	@FXML private TableView<?> studentApprovalTable;
	@FXML private TableColumn<?, ?> SFirstName;
	@FXML private TableColumn<?, ?> SLastName;
	@FXML private TableColumn<?, ?> SGender;
	@FXML private TableColumn<?, ?> SFather;
	@FXML private TableColumn<?, ?> SPhone;
	@FXML private TableColumn<?, ?> SClass;
	@FXML private TableColumn<?, ?> SAction;
}
