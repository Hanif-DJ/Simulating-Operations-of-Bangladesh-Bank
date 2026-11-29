package com.example.simulatingoperationsofbangladeshbank.ZahidulHaque;

import com.example.simulatingoperationsofbangladeshbank.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ExecutiveDirectorController {
    @javafx.fxml.FXML
    private TableColumn<U3G3_WorkSubmission, String> g3SubIdCol;
    @javafx.fxml.FXML
    private TextField g3SubmitterIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G6_PerformanceRecord, String> g6RecordIdCol;
    @javafx.fxml.FXML
    private TableColumn<U3G2_Task, String> g2PriorityCol;
    @javafx.fxml.FXML
    private TableView<U3G3_WorkSubmission> g3SubmissionTableView;
    @javafx.fxml.FXML
    private TableColumn<U3G3_WorkSubmission, String> g3AttachmentsCol;
    @javafx.fxml.FXML
    private TextField g3SubIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G7_DepartmentProgressReport, Integer> g7PendingCol;
    @javafx.fxml.FXML
    private TableView<U3G5_TaskCompletion> g5MonitorTableView;
    @javafx.fxml.FXML
    private TextField g7OverdueTextField;
    @javafx.fxml.FXML
    private ComboBox<String> g5FilterStatusComboBox;
    @javafx.fxml.FXML
    private TextField g2TaskIdTextField;
    @javafx.fxml.FXML
    private TextField g1DeptIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G7_DepartmentProgressReport, String> g7ReportIdCol;
    @javafx.fxml.FXML
    private TextField g7CompletedTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G2_Task, String> g2TitleCol;
    @javafx.fxml.FXML
    private TableColumn<U3G5_TaskCompletion, LocalDate> g5DueDateCol;
    @javafx.fxml.FXML
    private ComboBox<String> g6PeriodComboBox;
    @javafx.fxml.FXML
    private TableColumn<U3G8_ForwardingRecord, String> g8SentAtCol;
    @javafx.fxml.FXML
    private ComboBox<String> g7PeriodComboBox;
    @javafx.fxml.FXML
    private TableColumn<U3G1_Department, String> g1DeptNameCol;
    @javafx.fxml.FXML
    private TableColumn<U3G6_PerformanceRecord, String> g6EditedByCol;
    @javafx.fxml.FXML
    private TableView<U3G1_Department> g1DeptTableView;
    @javafx.fxml.FXML
    private TableView<U3G6_PerformanceRecord> g6PerformanceTableView;
    @javafx.fxml.FXML
    private TableColumn<U3G8_ForwardingRecord, String> g8ForwardIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> g1StatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<U3G6_PerformanceRecord, String> g6PeriodCol;
    @javafx.fxml.FXML
    private TableColumn<U3G2_Task, String> g2StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U3G2_Task, String> g2TaskIdCol;
    @javafx.fxml.FXML
    private TableColumn<U3G7_DepartmentProgressReport, String> g7PeriodCol;
    @javafx.fxml.FXML
    private Label g5SummaryLabel;
    @javafx.fxml.FXML
    private TableView<U3G7_DepartmentProgressReport> g7ReportTableView;
    @javafx.fxml.FXML
    private ComboBox<String> g2PriorityComboBox;
    @javafx.fxml.FXML
    private TableColumn<U3G1_Department, String> g1StatusCol;
    @javafx.fxml.FXML
    private DatePicker g2DueDateDP;
    @javafx.fxml.FXML
    private TextField g8ForwardIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G7_DepartmentProgressReport, Integer> g7CompletedCol;
    @javafx.fxml.FXML
    private TextField g1HeadIdTextField;
    @javafx.fxml.FXML
    private TextField g6MetricsTextField;
    @javafx.fxml.FXML
    private TextArea g8NoteTextArea;
    @javafx.fxml.FXML
    private TableColumn<U3G5_TaskCompletion, String> g5TitleCol;
    @javafx.fxml.FXML
    private TableColumn<U3G3_WorkSubmission, String> g3StatusCol;
    @javafx.fxml.FXML
    private TableView<U3G8_ForwardingRecord> g8ForwardTableView;
    @javafx.fxml.FXML
    private TableColumn<U3G8_ForwardingRecord, String> g8NoteCol;
    @javafx.fxml.FXML
    private TextField g6RecordIdTextField;
    @javafx.fxml.FXML
    private TextField g6EditedByTextField;
    @javafx.fxml.FXML
    private TextField g2TitleTextField;
    @javafx.fxml.FXML
    private TableView<U3G4_RoutineRequest> g4RequestTableView;
    @javafx.fxml.FXML
    private TextField g1DeptNameTextField;
    @javafx.fxml.FXML
    private TextField g4RequesterIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G1_Department, String> g1DeptIdCol;
    @javafx.fxml.FXML
    private TableView<U3G2_Task> g2TaskTableView;
    @javafx.fxml.FXML
    private TableColumn<U3G7_DepartmentProgressReport, Integer> g7OverdueCol;
    @javafx.fxml.FXML
    private TableColumn<U3G3_WorkSubmission, String> g3SubmitterIdCol;
    @javafx.fxml.FXML
    private TableColumn<U3G5_TaskCompletion, String> g5StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U3G1_Department, String> g1HeadIdCol;
    @javafx.fxml.FXML
    private TableColumn<U3G5_TaskCompletion, String> g5TaskIdCol;
    @javafx.fxml.FXML
    private TableColumn<U3G4_RoutineRequest, String> g4RequesterIdCol;
    @javafx.fxml.FXML
    private TextField g8MatterIdTextField;
    @javafx.fxml.FXML
    private TextField g4RequestIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G2_Task, LocalDate> g2DueDateCol;
    @javafx.fxml.FXML
    private TextField g2AssignedToTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G2_Task, String> g2AssignedToCol;
    @javafx.fxml.FXML
    private ComboBox<String> g3StatusComboBox;
    @javafx.fxml.FXML
    private TextField g7PendingTextField;
    @javafx.fxml.FXML
    private TableColumn<U3G4_RoutineRequest, String> g4RequestIdCol;
    @javafx.fxml.FXML
    private TableColumn<U3G4_RoutineRequest, String> g4StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U3G5_TaskCompletion, String> g5AssignedToCol;
    @javafx.fxml.FXML
    private TableColumn<U3G6_PerformanceRecord, String> g6MetricsCol;
    @javafx.fxml.FXML
    private TableColumn<U3G8_ForwardingRecord, String> g8MatterIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> g2StatusComboBox;
    @javafx.fxml.FXML
    private TextField g3AttachmentsTextField;
    @javafx.fxml.FXML
    private ComboBox<String> g4StatusComboBox;
    @javafx.fxml.FXML
    private TextField g7ReportIdTextField;
    @javafx.fxml.FXML
    private DatePicker g8SentAtDP;
    @javafx.fxml.FXML
    private ComboBox<String> g8StatusComboBox;
    @javafx.fxml.FXML
    private AnchorPane g3AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g7AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g4AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g1AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g8AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g5AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g2AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane u3AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g6AnchorPane;
    @javafx.fxml.FXML
    private ComboBox<String> g5StatusComboBox;
    @javafx.fxml.FXML
    private TextField g5TaskIdTextField;
    @javafx.fxml.FXML
    private TextField g5TitleTextField;
    @javafx.fxml.FXML
    private TextField g5AssignedToTextField;
    @javafx.fxml.FXML
    private DatePicker g5DueDateDP;


    /*ArrayLists for loading objects from .bin files for U3G1 to U3G8*/
    private ArrayList<U3G1_Department> deptList = new ArrayList<>();
    private ArrayList<U3G2_Task> taskList = new ArrayList<>();
    private ArrayList<U3G3_WorkSubmission> subList = new ArrayList<>();
    private ArrayList<U3G4_RoutineRequest> reqList = new ArrayList<>();
    private ArrayList<U3G5_TaskCompletion> completionList = new ArrayList<>();
    private ArrayList<U3G6_PerformanceRecord> perfmList = new ArrayList<>();
    private ArrayList<U3G7_DepartmentProgressReport> reportList = new ArrayList<>();
    private ArrayList<U3G8_ForwardingRecord> forwardList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {

        /*U3G1_Department to U3G8_ForwardingRecord for all ComboBox & Filtering items*/
        g1StatusComboBox.getItems().addAll("Active", "Inactive");
        g2PriorityComboBox.getItems().addAll("High", "Medium", "Low");
        g2StatusComboBox.getItems().addAll("Pending", "Completed", "On Progress");
        g3StatusComboBox.getItems().addAll("Approved", "Needs Revision", "Rejected");
        g4StatusComboBox.getItems().addAll("Approved", "Rejected");
        g5StatusComboBox.getItems().addAll("All", "Pending", "Completed");
        g5FilterStatusComboBox.getItems().addAll("All", "Pending", "Completed");
        g6PeriodComboBox.getItems().addAll("Q1-2026", "Q2-2026", "Q3-2026", "Q4-2026");
        g7PeriodComboBox.getItems().addAll("Q1-2026", "Q2-2026", "Q3-2026", "Q4-2026");
        g8StatusComboBox.getItems().addAll("Forwarded", "Still Pending", "On Progress");

        /*U3G1_Department: String departmentId, String name, String headId, String status*/
        g1DeptIdCol.setCellValueFactory(new PropertyValueFactory<>("departmentId"));
        g1DeptNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        g1HeadIdCol.setCellValueFactory(new PropertyValueFactory<>("headId"));
        g1StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U3G2_Task: String taskId, String title, String priority,
         String assignedTo, LocalDate dueDate, String status*/
        g2TaskIdCol.setCellValueFactory(new PropertyValueFactory<>("taskId"));
        g2TitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        g2PriorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        g2AssignedToCol.setCellValueFactory(new PropertyValueFactory<>("assignedTo"));
        g2DueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        g2StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U3G3_WorkSubmission: String submissionId, String submitterId,
         String attachments, String status*/
        g3SubIdCol.setCellValueFactory(new PropertyValueFactory<>("submissionId"));
        g3SubmitterIdCol.setCellValueFactory(new PropertyValueFactory<>("submitterId"));
        g3AttachmentsCol.setCellValueFactory(new PropertyValueFactory<>("attachments"));
        g3StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U3G4_RoutineRequest: String requestId, String requesterId, String status*/
        g4RequestIdCol.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        g4RequesterIdCol.setCellValueFactory(new PropertyValueFactory<>("requesterId"));
        g4StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U3G5_TaskCompletion: String taskId, String title, String assignedTo,
         LocalDate dueDate, String status
         */
        g5TaskIdCol.setCellValueFactory(new PropertyValueFactory<>("taskId"));
        g5TitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        g5AssignedToCol.setCellValueFactory(new PropertyValueFactory<>("assignedTo"));
        g5DueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        g5StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U3G6_PerformanceRecord: String recordId, String period, String metrics, String editedBy*/
        g6RecordIdCol.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        g6PeriodCol.setCellValueFactory(new PropertyValueFactory<>("period"));
        g6MetricsCol.setCellValueFactory(new PropertyValueFactory<>("metrics"));
        g6EditedByCol.setCellValueFactory(new PropertyValueFactory<>("editedBy"));

        /*U3G7_DepartmentProgress: String reportId, String period, int completedCount,
         int pendingCount, int overdueCount
         */
        g7ReportIdCol.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        g7PeriodCol.setCellValueFactory(new PropertyValueFactory<>("period"));
        g7CompletedCol.setCellValueFactory(new PropertyValueFactory<>("completedCount"));
        g7PendingCol.setCellValueFactory(new PropertyValueFactory<>("pendingCount"));
        g7OverdueCol.setCellValueFactory(new PropertyValueFactory<>("overdueCount"));

        /*U3G8_ForwardingRecord: String forwardId, String matterId, String note,
         String sentAt*/
        g8ForwardIdCol.setCellValueFactory(new PropertyValueFactory<>("forwardId"));
        g8MatterIdCol.setCellValueFactory(new PropertyValueFactory<>("matterId"));
        g8NoteCol.setCellValueFactory(new PropertyValueFactory<>("note"));
        g8SentAtCol.setCellValueFactory(new PropertyValueFactory<>("sentAt"));


        loadDepartments();
        loadTasks();
        loadSubmissions();
        loadApprovedRequests();
        loadRejectedRequests();
        loadCompletions();
        loadPerformanceRecords();
        loadProgressReports();
        loadForwardingRecords();
    }

    @javafx.fxml.FXML
    public void handleG2ValidateAndAssignTaskButton(ActionEvent actionEvent) {
        /*U3G2 AssignTaskButton*/
        /*Error Alert*/
        if (g2TaskIdTextField.getText().isEmpty() || g2TitleTextField.getText().isEmpty()
                || g2PriorityComboBox.getValue() == null || g2AssignedToTextField.getText().isEmpty()
                || g2DueDateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Task fields!");
            alert.showAndWait();
            return;

            /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Task fields!");
            alert.showAndWait();
            return;*/
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String taskId, String title, String priority, String assignedTo,
                LocalDate dueDate, String status*/
        U3G2_Task t = new U3G2_Task(
                g2TaskIdTextField.getText(),
                g2TitleTextField.getText(),
                g2PriorityComboBox.getValue(),
                g2AssignedToTextField.getText(),
                g2DueDateDP.getValue(),
                g2StatusComboBox.getValue()
        );
        taskList.add(t);
        g2TaskTableView.getItems().add(t);


        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G2_Task.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(t);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadTasks();
    }

    private void loadTasks() {
        taskList.clear();
        File f = new File("U3G2_Task.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G2_Task t = (U3G2_Task) ois.readObject();
                    taskList.add(t);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g2TaskTableView.getItems().clear();
        g2TaskTableView.getItems().addAll(taskList);
    }

    @javafx.fxml.FXML
    public void handleG8ForwardButton(ActionEvent actionEvent) {
        /*U3G8 ForwardButton*/
        /*Error Alert*/
        if (g8ForwardIdTextField.getText().isEmpty() || g8MatterIdTextField.getText().isEmpty()
                || g8NoteTextArea.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all forwarding fields!");
            alert.showAndWait();
            return;
        }

        /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all performance record files!");
            alert.showAndWait();
            return;*/

        /*Adding items to ArrayList and showing it through TableView*/
        /*String forwardId, String matterId, String note, String sentAt*/
        U3G8_ForwardingRecord fr = new U3G8_ForwardingRecord(
                g8ForwardIdTextField.getText(),
                g8MatterIdTextField.getText(),
                g8NoteTextArea.getText(),
                LocalDateTime.now().toString(),
                g8StatusComboBox.getValue()
        );
        forwardList.add(fr);
        g8ForwardTableView.getItems().add(fr);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G8_ForwardingRecord.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(fr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadForwardingRecords();
    }

    private void loadForwardingRecords() {
        forwardList.clear();
        File f = new File("U3G8_ForwardingRecord.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G8_ForwardingRecord fr = (U3G8_ForwardingRecord) ois.readObject();
                    forwardList.add(fr);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g8ForwardTableView.getItems().clear();
        g8ForwardTableView.getItems().addAll(forwardList);
    }

    @javafx.fxml.FXML
    public void handleG4ApproveButton(ActionEvent actionEvent) {
        /*U3G4 ApproveButton*/
        /*Error Alert*/
        if (g4RequestIdTextField.getText().isEmpty() || g4RequesterIdTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter Request ID and Requester ID!");
            alert.showAndWait();
            return;

            /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter Request ID and Requester ID!");
            alert.showAndWait();
            return;*/
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String requestId, String requesterId, String status*/
        U3G4_RoutineRequest rr = new U3G4_RoutineRequest(
                g4RequestIdTextField.getText(),
                g4RequesterIdTextField.getText(),
                g4StatusComboBox.getValue()
        );
        reqList.add(rr);
        g4RequestTableView.getItems().add(rr);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G4_RoutineRequest.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(rr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadApprovedRequests();
    }

    private void loadApprovedRequests() {
        reqList.clear();
        File f = new File("U3G4_RoutineRequest.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G4_RoutineRequest rr = (U3G4_RoutineRequest) ois.readObject();
                    reqList.add(rr);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g4RequestTableView.getItems().clear();
        g4RequestTableView.getItems().addAll(reqList);
    }


    @javafx.fxml.FXML
    public void handleG5VerifySelectedTaskCompletionButton(ActionEvent actionEvent) {
        /*U3G5 TaskCompletionButton*/
        /*Error Alert*/
        if (g5TaskIdTextField.getText().isEmpty() || g5TitleTextField.getText().isEmpty()
                || g5AssignedToTextField.getText().isEmpty() || g5DueDateDP.getValue() == null
                || g5StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Task Completion fields!");
            alert.showAndWait();
            return;

            /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Task Completion fields!");
            alert.showAndWait();
            return;*/
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String taskId, String title, String assignedTo, LocalDate dueDate, String status*/
        U3G5_TaskCompletion tc = new U3G5_TaskCompletion(
                g5TaskIdTextField.getText(),
                g5TitleTextField.getText(),
                g5AssignedToTextField.getText(),
                g5DueDateDP.getValue(),
                g5StatusComboBox.getValue()
        );
        completionList.add(tc);
        g5MonitorTableView.getItems().add(tc);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G5_TaskCompletion.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(tc);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /*Validation with Alert*/
        U3G5_TaskCompletion selected = g5MonitorTableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select a task from the table first!");
            alert.showAndWait();
            return;
        }

        if (selected.verifyCompletion()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Task " + selected.getTaskId() + " is already Completed!");
            alert.showAndWait();
            g5SummaryLabel.setText("Task " + selected.getTaskId() + " is already Completed!");
        } else {
            selected.setStatus("Completed");
            g5MonitorTableView.refresh();
            g5SummaryLabel.setText("Verified & marked Completed: " + selected.getTaskId());
        }
    }

    private void loadCompletions() {
        completionList.clear();
        File f = new File("U3G5_TaskCompletion.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G5_TaskCompletion tc = (U3G5_TaskCompletion) ois.readObject();
                    completionList.add(tc);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g5MonitorTableView.getItems().clear();
        g5MonitorTableView.getItems().addAll(completionList);
    }

@javafx.fxml.FXML
    public void handleG1SaveButton(ActionEvent actionEvent) {
        /*U3G1 SaveButton*/
        /*Error Alert*/
        if (g1DeptIdTextField.getText().isEmpty() || g1DeptNameTextField.getText().isEmpty()
                || g1HeadIdTextField.getText().isEmpty() || g1StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Department fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String departmentId, String name, String headId, String status*/
        U3G1_Department d = new U3G1_Department(
                g1DeptIdTextField.getText(),
                g1DeptNameTextField.getText(),
                g1HeadIdTextField.getText(),
                g1StatusComboBox.getValue()
        );
        deptList.add(d);
        g1DeptTableView.getItems().add(d);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G1_Department.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(d);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadDepartments();
    }

    private void loadDepartments() {
        deptList.clear();
        File f = new File("U3G1_Department.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G1_Department d = (U3G1_Department) ois.readObject();
                    deptList.add(d);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g1DeptTableView.getItems().clear();
        g1DeptTableView.getItems().addAll(deptList);
    }

    @javafx.fxml.FXML
    public void handleSignOutButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void handleG7GenerateProgressReportButton(ActionEvent actionEvent) {
        /*U3G7 ProgressReportButton*/
        /*Error Alert*/
        if (g7PeriodComboBox.getValue() == null || g7CompletedTextField.getText().isEmpty()
        || g7PendingTextField.getText().isEmpty() || g7OverdueTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Progress Report Fields!");
            alert.showAndWait();
            return;
        }
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter Request ID and Requester ID!");
            alert.showAndWait();
            return;*/

        /*Adding items to ArrayList and showing it through TableView*/
        /*String reportId, String period, int completedCount,
         int pendingCount, int overdueCount*/
        U3G7_DepartmentProgressReport r = new U3G7_DepartmentProgressReport(
                g7ReportIdTextField.getText(),
                g7PeriodComboBox.getValue(),
                Integer.parseInt(g7CompletedTextField.getText()),
                Integer.parseInt(g7PendingTextField.getText()),
                Integer.parseInt(g7OverdueTextField.getText())
        );
        reportList.add(r);
        g7ReportTableView.getItems().add(r);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G7_DepartmentProgressReport.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(r);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadProgressReports();
    }

    private void loadProgressReports() {
        reportList.clear();
        File f = new File("U3G7_DepartmentProgressReport.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G7_DepartmentProgressReport r = (U3G7_DepartmentProgressReport) ois.readObject();
                    reportList.add(r);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g7ReportTableView.getItems().clear();
        g7ReportTableView.getItems().addAll(reportList);
    }

    @javafx.fxml.FXML
    public void handleG4RejectButton(ActionEvent actionEvent) {
        /*U3G4 RejectButton*/
        /*Error Alert*/
        if (g4RequestIdTextField.getText().isEmpty() || g4RequesterIdTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter Request ID and Requester ID!");
            alert.showAndWait();
            return;
            /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter Request ID and Requester ID!");
            alert.showAndWait();
            return;*/
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String requestId, String requesterId, String status*/
        U3G4_RoutineRequest rr = new U3G4_RoutineRequest(
                g4RequestIdTextField.getText(),
                g4RequesterIdTextField.getText(),
                g4StatusComboBox.getValue()
        );
        reqList.add(rr);
        g4RequestTableView.getItems().add(rr);


        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G4_RoutineRequest.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(rr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadRejectedRequests();
    }

    private void loadRejectedRequests() {
        reqList.clear();
        File f = new File("U3G4_RoutineRequest.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G4_RoutineRequest rr = (U3G4_RoutineRequest) ois.readObject();
                    reqList.add(rr);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g4RequestTableView.getItems().clear();
        g4RequestTableView.getItems().addAll(reqList);
    }

    @javafx.fxml.FXML
    public void handleG6AddAndUpdateRecordButton(ActionEvent actionEvent) {
        /*U3G6 UpdateRecordButton*/
        /*Error Alert*/
        if (g6RecordIdTextField.getText().isEmpty() || g6PeriodComboBox.getValue() == null
        || g6MetricsTextField.getText().isEmpty() || g6EditedByTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all performance record files!");
            alert.showAndWait();
            return;

            /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all performance record files!");
            alert.showAndWait();
            return;*/
        }

        /*Adding items to ArrayList & showing it through TableView*/
        /*String recordId, String period, String metrics, String editedBy*/
        U3G6_PerformanceRecord pr = new U3G6_PerformanceRecord(
                g6RecordIdTextField.getText(),
                g6PeriodComboBox.getValue(),
                g6MetricsTextField.getText(),
                g6EditedByTextField.getText()
        );
        perfmList.add(pr);
        g6PerformanceTableView.getItems().add(pr);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G6_PerformanceRecord.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(pr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadPerformanceRecords();
    }

    private void loadPerformanceRecords() {
        perfmList.clear();
        File f = new File("U3G6_PerformanceRecord.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G6_PerformanceRecord pr = (U3G6_PerformanceRecord) ois.readObject();
                    perfmList.add(pr);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g6PerformanceTableView.getItems().clear();
        g6PerformanceTableView.getItems().addAll(perfmList);
    }

    @javafx.fxml.FXML
    public void handleG3ReviewButton(ActionEvent actionEvent) {
        /*U3G3 ReviewButton*/
        /*Error Alert*/
        if (g3SubIdTextField.getText().isEmpty() || g3SubmitterIdTextField.getText().isEmpty()
                || g3AttachmentsTextField.getText().isEmpty() || g3StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Submission fields!");
            alert.showAndWait();
            return;

            /*Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all performance record files!");
            alert.showAndWait();
            return;*/
        }

        /*Adding items to ArrayList & showing it through TableView*/
        /*String submissionId, String submitterId, String attachments, String status*/
        U3G3_WorkSubmission ws = new U3G3_WorkSubmission(
                g3SubIdTextField.getText(),
                g3SubmitterIdTextField.getText(),
                g3AttachmentsTextField.getText(),
                g3StatusComboBox.getValue()
        );
        subList.add(ws);
        g3SubmissionTableView.getItems().add(ws);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U3G3_WorkSubmission.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(ws);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadSubmissions();
    }

    private void loadSubmissions() {
        subList.clear();
        File f = new File("U3G3_WorkSubmission.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U3G3_WorkSubmission ws = (U3G3_WorkSubmission) ois.readObject();
                    subList.add(ws);
                }
            }
        } catch (Exception e) {
            //
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        g3SubmissionTableView.getItems().clear();
        g3SubmissionTableView.getItems().addAll(subList);
    }

    @javafx.fxml.FXML
    public void handleG5FilterAndLoadTaskButton(ActionEvent actionEvent) {
        /*U3G5 filtering & Load task button*/
        /*Error alert for filtering*/
        if (completionList.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No tasks found!!");
            alert.showAndWait();
            return;
        }

        g5MonitorTableView.getItems().clear();
        String selectedStatus = g5FilterStatusComboBox.getValue();

        /*Filtering part to show in TableView*/
        if (selectedStatus == null || selectedStatus.equals("All")) {
            g5MonitorTableView.getItems().addAll(completionList);
        } else {
            for (U3G5_TaskCompletion tc : completionList) {
                if (tc.getStatus().equals(selectedStatus)) {
                    g5MonitorTableView.getItems().add(tc);
                }
            }
        }
        g5SummaryLabel.setText("Total tasks: " + g5MonitorTableView.getItems().size());
    }
}