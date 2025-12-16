package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class DashboardController 
{
    // Navigation buttons
    @FXML private Button StudentManagementBtn;
    @FXML private Button TeacherManagementBtn;
    @FXML private Button ApprovalsBtn;
    @FXML private Button profileNavBtn;
    @FXML private Button logoutButton;
    @FXML private Button homeBtn;
    @FXML private Label titleLabel;

    // 🔥 ADD THIS — This matches the updated FXML!
    @FXML private StackPane mainContent;
    // This allows you to load UI pages inside the dashboard like:
    // mainContent.getChildren().setAll(FXMLLoader.load(...));

    @FXML
    public void initialize() {
        loadUI("DashboardHome.fxml");
        titleLabel.setText("Home");
        homeBtn.setStyle("-fx-background-color: yellow; -fx-font-weight: bold;");
    }
    
    
    @FXML
    private void logoutButtonAction(ActionEvent event)
    {
        Stage stage = (Stage) logoutButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void homeButtonAction()
    {
    	titleLabel.setText("Home");
    	homeBtn.setStyle("-fx-background-color: yellow; -fx-text-fill: black; -fx-font-weight: bold;");
    	StudentManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	TeacherManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	ApprovalsBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	profileNavBtn.setStyle("-fx-background-color: #D9534F;-fx-text-fill: white; -fx-font-weight: bold;");
    	loadUI("DashboardHome.fxml");
    }
    
    @FXML
    private void manageStudentAction() 
    {
    	
    	titleLabel.setText("Student Management");
    	homeBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	StudentManagementBtn.setStyle("-fx-background-color: yellow; -fx-text-fill: Black; -fx-font-weight: bold;");
    	TeacherManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	ApprovalsBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	profileNavBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
        loadUI("StudentManagement.fxml");
    }

    @FXML
    private void manageTeacherAction()
    {
    	titleLabel.setText("Teacher Management");
    	homeBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	StudentManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	TeacherManagementBtn.setStyle("-fx-background-color: yellow; -fx-text-fill: black; -fx-font-weight: bold;");
    	ApprovalsBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	profileNavBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	loadUI("TeacherManagement.fxml");
    }

    @FXML
    private void manageApprovalsAction()
    {
    	titleLabel.setText("Manage Approvals");
    	homeBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	StudentManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	TeacherManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	ApprovalsBtn.setStyle("-fx-background-color: yellow; -fx-text-fill: black; -fx-font-weight: bold;");
    	profileNavBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
        loadUI("ManageApprovals.fxml");
    }

    @FXML
    private void profileButtonAction()
    {
    	titleLabel.setText("Admin Profile");
    	homeBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	StudentManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	TeacherManagementBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	ApprovalsBtn.setStyle("-fx-background-color: #D9534F; -fx-text-fill: white; -fx-font-weight: bold;");
    	profileNavBtn.setStyle("-fx-background-color: yellow; -fx-text-fill: black; -fx-font-weight: bold;");
        loadUI("Profile.fxml");
    }
    
  
    
    

    // Optional helper function for loading UI inside mainContent
    private void loadUI(String fxml) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxml));
            mainContent.getChildren().setAll(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
