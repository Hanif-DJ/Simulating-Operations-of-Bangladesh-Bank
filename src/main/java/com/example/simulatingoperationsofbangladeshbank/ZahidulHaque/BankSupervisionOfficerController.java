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
import java.util.ArrayList;

public class BankSupervisionOfficerController {
    @javafx.fxml.FXML
    private ComboBox<String> g1RegStatusComboBox;
    @javafx.fxml.FXML
    private TextField g1RegNoTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G2_InspectionSchedule, LocalDate> g2DateCol;
    @javafx.fxml.FXML
    private TableColumn<U4G8_SupervisionReport, String> g8PeriodCol;
    @javafx.fxml.FXML
    private TableView<U4G4_ComplianceRecord> g4ComplianceTableView;
    @javafx.fxml.FXML
    private TextField g1BankIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G6_CorrectiveAction, String> g6ReqActionCol;
    @javafx.fxml.FXML
    private TableColumn<U4G2_InspectionSchedule, String> g2BankIdCol;
    @javafx.fxml.FXML
    private TableColumn<U4G6_CorrectiveAction, String> g6EvidenceCol;
    @javafx.fxml.FXML
    private TableColumn<U4G8_SupervisionReport, String> g8BankIdCol;
    @javafx.fxml.FXML
    private TableView<U4G1_CommercialBank> g1BankTableView;
    @javafx.fxml.FXML
    private TextField g6ReqActionTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G3_InspectionFinding, String> g3SeverityCol;
    @javafx.fxml.FXML
    private TableView<U4G8_SupervisionReport> g8ReportTableView;
    @javafx.fxml.FXML
    private DatePicker g2InspectionDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> g6StatusComboBox;
    @javafx.fxml.FXML
    private TextField g5EvidenceTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G4_ComplianceRecord, String> g4NoteCol;
    @javafx.fxml.FXML
    private TextField g7RecordIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G2_InspectionSchedule, String> g2StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U4G5_BankingViolation, String> g5EvidenceCol;
    @javafx.fxml.FXML
    private TableColumn<U4G7_SupervisionRecord, String> g7HistoryCol;
    @javafx.fxml.FXML
    private ComboBox<String> g2BankIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<U4G8_SupervisionReport, String> g8ReportIdCol;
    @javafx.fxml.FXML
    private TextField g3FindingIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G6_CorrectiveAction, String> g6StatusCol;
    @javafx.fxml.FXML
    private TableView<U4G6_CorrectiveAction> g6ActionTableView;
    @javafx.fxml.FXML
    private TableView<U4G2_InspectionSchedule> g2ScheduleTableView;
    @javafx.fxml.FXML
    private TableColumn<U4G1_CommercialBank, String> g1BankIdCol;
    @javafx.fxml.FXML
    private TableColumn<U4G7_SupervisionRecord, String> g7BankIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> g5SeverityComboBox;
    @javafx.fxml.FXML
    private TableColumn<U4G5_BankingViolation, String> g5ViolationIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> g5StatusComboBox;
    @javafx.fxml.FXML
    private TableView<U4G7_SupervisionRecord> g7SupervisionTableView;
    @javafx.fxml.FXML
    private TableColumn<U4G1_CommercialBank, String> g1RegNoCol;
    @javafx.fxml.FXML
    private ComboBox<String> g8PeriodComboBox;
    @javafx.fxml.FXML
    private TableColumn<U4G2_InspectionSchedule, String> g2TeamCol;
    @javafx.fxml.FXML
    private TextField g2TeamTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G1_CommercialBank, String> g1RegStatusCol;
    @javafx.fxml.FXML
    private TableColumn<U4G3_InspectionFinding, String> g3StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U4G7_SupervisionRecord, String> g7RecordIdCol;
    @javafx.fxml.FXML
    private TextField g1BankNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> g3CategoryComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> g4PeriodComboBox;
    @javafx.fxml.FXML
    private TextArea g7HistoryTextArea;
    @javafx.fxml.FXML
    private TableView<U4G3_InspectionFinding> g3FindingTableView;
    @javafx.fxml.FXML
    private TextField g4ComplianceIdTextField;
    @javafx.fxml.FXML
    private TextField g5ViolationIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G2_InspectionSchedule, String> g2ScheduleIdCol;
    @javafx.fxml.FXML
    private TextField g4NoteTextField;
    @javafx.fxml.FXML
    private TextField g6EvidenceTextField;
    @javafx.fxml.FXML
    private TextField g2ScheduleIdTextField;
    @javafx.fxml.FXML
    private DatePicker g6DueDateDP;
    @javafx.fxml.FXML
    private TableColumn<U4G8_SupervisionReport, String> g8StatusCol;
    @javafx.fxml.FXML
    private ComboBox<String> g4StatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> g7BankIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<U4G6_CorrectiveAction, String> g6ActionIdCol;
    @javafx.fxml.FXML
    private TextField g8ReportIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G5_BankingViolation, String> g5StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U4G3_InspectionFinding, String> g3FindingIdCol;
    @javafx.fxml.FXML
    private TextField g6ActionIdTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G1_CommercialBank, String> g1BankNameCol;
    @javafx.fxml.FXML
    private TextField g3AreaTextField;
    @javafx.fxml.FXML
    private TableColumn<U4G4_ComplianceRecord, String> g4ComplianceIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> g3SeverityComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> g3StatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> g8BankIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<U4G4_ComplianceRecord, String> g4PeriodCol;
    @javafx.fxml.FXML
    private TableView<U4G5_BankingViolation> g5ViolationTableView;
    @javafx.fxml.FXML
    private TableColumn<U4G3_InspectionFinding, String> g3AreaCol;
    @javafx.fxml.FXML
    private TableColumn<U4G4_ComplianceRecord, String> g4StatusCol;
    @javafx.fxml.FXML
    private TableColumn<U4G3_InspectionFinding, String> g3CategoryCol;
    @javafx.fxml.FXML
    private TableColumn<U4G5_BankingViolation, String> g5SeverityCol;
    @javafx.fxml.FXML
    private TableColumn<U4G6_CorrectiveAction, LocalDate> g6DueDateCol;
    @javafx.fxml.FXML
    private ComboBox<String> g2StatusComboBox;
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
    private AnchorPane u4AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g5AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g2AnchorPane;
    @javafx.fxml.FXML
    private AnchorPane g6AnchorPane;

    /*ArrayLists for loading objects from .bin files for U4G1 to U4G8*/
    private ArrayList<U4G1_CommercialBank> bankList = new ArrayList<>();
    private ArrayList<U4G2_InspectionSchedule> scheduleList  = new ArrayList<>();
    private ArrayList<U4G3_InspectionFinding> findingList  = new ArrayList<>();
    private ArrayList<U4G4_ComplianceRecord> complianceList  = new ArrayList<>();
    private ArrayList<U4G5_BankingViolation> violationList  = new ArrayList<>();
    private ArrayList<U4G6_CorrectiveAction> actionList  = new ArrayList<>();
    private ArrayList<U4G7_SupervisionRecord> recordList  = new ArrayList<>();
    private ArrayList<U4G8_SupervisionReport> reportList  = new ArrayList<>();


    @javafx.fxml.FXML
    public void initialize() {

        /*U4G1_CommercialBank to U4G8_SupervisionReport for all ComboBox and Filtering items*/
        g1RegStatusComboBox.getItems().addAll("Registered", "Pending", "Suspended");
        g2StatusComboBox.getItems().addAll("Scheduled", "In Progress", "Completed", "Canceled", "Postponed");
        g3CategoryComboBox.getItems().addAll("Capital Adequacy", "AML/CFT", "Loan Classification", "IT Security");
        g3SeverityComboBox.getItems().addAll("Low", "Medium", "High", "Critical");
        g3StatusComboBox.getItems().addAll("Open", "Under Review", "Closed");
        g4PeriodComboBox.getItems().addAll("Q1-2026", "Q2-2026", "Q3-2026", "Q4-2026");
        g4StatusComboBox.getItems().addAll("Compliant", "Partially Compliant", "Non-Compliant");
        g5SeverityComboBox.getItems().addAll("Minor", "Major", "Severe");
        g5StatusComboBox.getItems().addAll("Reported", "Penalty Issued", "Resolved");
        g6StatusComboBox.getItems().addAll("Assigned", "In Progress", "Verified");
        g8StatusComboBox.getItems().addAll("In Progress", "Completed", "Canceled", "Postponed");
        g8PeriodComboBox.getItems().addAll("Q1-2026", "Q2-2026", "Q3-2026", "Q4-2026");

        /*U4G1_CommercialBank: String bankId, String name, String registrationNo,
         String registrationStatus
         */
        g1BankIdCol.setCellValueFactory(new PropertyValueFactory<>("bankId"));
        g1BankNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        g1RegNoCol.setCellValueFactory(new PropertyValueFactory<>("registrationNo"));
        g1RegStatusCol.setCellValueFactory(new PropertyValueFactory<>("registrationStatus"));

        /*U4G2_InspectionSchedule: String scheduleId, String bankId, LocalDate inspectionDate,
         String team, String status
         */
        g2ScheduleIdCol.setCellValueFactory(new PropertyValueFactory<>("scheduleId"));
        g2BankIdCol.setCellValueFactory(new PropertyValueFactory<>("bankId"));
        g2DateCol.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        g2TeamCol.setCellValueFactory(new PropertyValueFactory<>("team"));
        g2StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U4G3_InspectionFinding: String findingId, String area, String category,
         String severity, String status
         */
        g3FindingIdCol.setCellValueFactory(new PropertyValueFactory<>("findingId"));
        g3AreaCol.setCellValueFactory(new PropertyValueFactory<>("area"));
        g3CategoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        g3SeverityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));
        g3StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U4G4_ComplianceRecord: String complianceId, String period, String status, String monitoringNote*/
        g4ComplianceIdCol.setCellValueFactory(new PropertyValueFactory<>("complianceId"));
        g4PeriodCol.setCellValueFactory(new PropertyValueFactory<>("period"));
        g4StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        g4NoteCol.setCellValueFactory(new PropertyValueFactory<>("monitoringNote"));

        /*U4G5_BankingViolation: String violationId, String severity, String evidenceRef, String status*/
        g5ViolationIdCol.setCellValueFactory(new PropertyValueFactory<>("violationId"));
        g5SeverityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));
        g5EvidenceCol.setCellValueFactory(new PropertyValueFactory<>("evidenceRef"));
        g5StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        /*U4G6_CorrectiveAction: String actionId, String requiredAction, LocalDate dueDate,
         String status, String evidenceRef
         */
        g6ActionIdCol.setCellValueFactory(new PropertyValueFactory<>("actionId"));
        g6ReqActionCol.setCellValueFactory(new PropertyValueFactory<>("requiredAction"));
        g6DueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        g6StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        g6EvidenceCol.setCellValueFactory(new PropertyValueFactory<>("evidenceRef"));

        /*U4G7_SupervisionRecord: String recordId, String bankId, String history*/
        g7RecordIdCol.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        g7BankIdCol.setCellValueFactory(new PropertyValueFactory<>("bankId"));
        g7HistoryCol.setCellValueFactory(new PropertyValueFactory<>("history"));

        /*U4G8_SupervisionReport: String reportId, String bankId, String period, String status*/
        g8ReportIdCol.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        g8BankIdCol.setCellValueFactory(new PropertyValueFactory<>("bankId"));
        g8PeriodCol.setCellValueFactory(new PropertyValueFactory<>("period"));
        g8StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadBanks();
        loadSchedules();
        loadFindings();
        loadComplianceRecords();
        loadViolations();
        loadCorrectiveActions();
        loadSupervisionRecords();
        loadSupervisionReports();
    }

    @javafx.fxml.FXML
    public void handleG2ScheduleInspectionButton(ActionEvent actionEvent) {
        /*U4G2 ScheduleInspectionButton*/
        for (U4G1_CommercialBank existing : bankList) {
            if (existing.getBankId().equals(g1BankIdTextField.getText())) {
                return;
            }
        }

        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g2ScheduleIdTextField.getText().isEmpty() || g2BankIdComboBox.getValue() == null
                || g2InspectionDateDP.getValue() == null
                || g2TeamTextField.getText().isEmpty()
                || g2StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Inspection Schedule Fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String scheduleId, String bankId, LocalDate inspectionDate, String team, String status*/
        U4G2_InspectionSchedule s = new U4G2_InspectionSchedule(
                g2ScheduleIdTextField.getText(),
                g2BankIdComboBox.getValue(),
                g2InspectionDateDP.getValue(),
                g2TeamTextField.getText(),
                g2StatusComboBox.getValue()
        );
        scheduleList.add(s);
        g2ScheduleTableView.getItems().add(s);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G2_InspectionSchedule.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(s);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadSchedules();
    }

    private void loadSchedules() {
        scheduleList.clear();
        File f = new File("U4G2_InspectionSchedule.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U4G2_InspectionSchedule s = (U4G2_InspectionSchedule) ois.readObject();
                    scheduleList.add(s);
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

        g2ScheduleTableView.getItems().clear();
        g2ScheduleTableView.getItems().addAll(scheduleList);
    }

    @javafx.fxml.FXML
    public void handleG1RegisterBankButton(ActionEvent actionEvent) {
        /*U4G1 RegisterBankButton*/
        /*Error ALert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if ((g1BankIdTextField.getText().isEmpty() || g1BankNameTextField.getText().isEmpty()
                || g1RegNoTextField.getText().isEmpty() || g1RegStatusComboBox.getValue() == null)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Bank Registration fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String bankId, String name, String registrationNo, String registrationStatus*/
        U4G1_CommercialBank cb = new U4G1_CommercialBank(
                g1BankIdTextField.getText(),
                g1BankIdTextField.getText(),
                g1RegNoTextField.getText(),
                g1RegStatusComboBox.getValue()
        );
        bankList.add(cb);
        g1BankTableView.getItems().add(cb);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G1_CommercialBank.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(cb);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadBanks();
    }

    private void loadBanks() {
        bankList.clear();
        g2BankIdComboBox.getItems().clear();
        g7BankIdComboBox.getItems().clear();
        g8BankIdComboBox.getItems().clear();



        File f = new File("U4G1_CommercialBank.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    U4G1_CommercialBank cb = (U4G1_CommercialBank) ois.readObject();
                    bankList.add(cb);
                    g2BankIdComboBox.getItems().add(cb.getBankId());
                    g7BankIdComboBox.getItems().add(cb.getBankId());
                    g8BankIdComboBox.getItems().add(cb.getBankId());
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

        g1BankTableView.getItems().clear();
        g1BankTableView.getItems().addAll(bankList);
}

    @javafx.fxml.FXML
    public void handleG5RecordViolationButton(ActionEvent actionEvent) {
        /*U4G5 RecordViolationButton*/
        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g5ViolationIdTextField.getText().isEmpty()
                || g5SeverityComboBox.getValue() == null
                || g5EvidenceTextField.getText().isEmpty()
                || g5StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Banking Violation fields!");
            alert.showAndWait();
            return;
        }
        /*Adding items to ArrayList and showing it through TableView*/
        /*String violationId, String severity, String evidenceRef, String status*/
        U4G5_BankingViolation v = new U4G5_BankingViolation(
                g5ViolationIdTextField.getText(),
                g5SeverityComboBox.getValue(),
                g5EvidenceTextField.getText(),
                g5StatusComboBox.getValue()
        );
        violationList.add(v);
        g5ViolationTableView.getItems().add(v);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G5_BankingViolation.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(v);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadViolations();
    }
    private void loadViolations() {
        violationList.clear();
        File f = new File("U4G5_BankingViolation.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(true) {
                    U4G5_BankingViolation v = (U4G5_BankingViolation) ois.readObject();
                    violationList.add(v);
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

        g5ViolationTableView.getItems().clear();
        g5ViolationTableView.getItems().addAll(violationList);
    }

    @javafx.fxml.FXML
    public void handleG6CorrectiveActionButton(ActionEvent actionEvent) {
        /*U4G6 CorrectiveActionButton*/
        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g6ActionIdTextField.getText().isEmpty() || g6ReqActionTextField.getText().isEmpty()
                || g6DueDateDP.getValue() == null
                || g6StatusComboBox.getValue() == null
                || g6EvidenceTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Corrective Action fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String actionId, String requiredAction, LocalDate dueDate,
         String status, String evidenceRef*/

        U4G6_CorrectiveAction a = new U4G6_CorrectiveAction(
                g6ActionIdTextField.getText(),
                g6ReqActionTextField.getText(),
                g6DueDateDP.getValue(),
                g6StatusComboBox.getValue(),
                g6EvidenceTextField.getText()
        );
        actionList.add(a);
        g6ActionTableView.getItems().add(a);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G6_CorrectiveAction.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(a);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadCorrectiveActions();
    }

    private void loadCorrectiveActions() {
        actionList.clear();
        File f = new File("U4G6_CorrectiveAction.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(true) {
                    U4G6_CorrectiveAction a = (U4G6_CorrectiveAction) ois.readObject();
                    actionList.add(a);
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

        g6ActionTableView.getItems().clear();
        g6ActionTableView.getItems().addAll(actionList);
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
    public void handleG7UpdateSupervisionRecordButton(ActionEvent actionEvent) {
        /*U4G7 UpdateSupervisionRecordButton*/
        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g7RecordIdTextField.getText().isEmpty() || g7BankIdComboBox.getValue() == null
                || g7HistoryTextArea.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Supervision Record fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String recordId, String bankId, String history*/
        U4G7_SupervisionRecord r = new U4G7_SupervisionRecord(
                g7RecordIdTextField.getText(),
                g7BankIdComboBox.getValue(),
                g7HistoryTextArea.getText()
        );
        recordList.add(r);
        g7SupervisionTableView.getItems().add(r);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G7_SupervisionRecord.bin");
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
        loadSupervisionRecords();
    }

    private void loadSupervisionRecords() {
        recordList.clear();
        File f = new File("U4G7_SupervisionRecord.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(true) {
                    U4G7_SupervisionRecord r = (U4G7_SupervisionRecord) ois.readObject();
                    recordList.add(r);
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

        g7SupervisionTableView.getItems().clear();
        g7SupervisionTableView.getItems().addAll(recordList);
    }

    @javafx.fxml.FXML
    public void handleG8GenerateSupervisionReportButton(ActionEvent actionEvent) {
        /*U4G8 GenerateSupervisionReportButton*/
        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g8ReportIdTextField.getText().isEmpty() || g8BankIdComboBox.getValue() == null
                || g8PeriodComboBox.getValue() == null
                || g8StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Supervision Report fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String reportId, String bankId, String period, String status*/
        U4G8_SupervisionReport r = new U4G8_SupervisionReport(
                g8ReportIdTextField.getText(),
                g8BankIdComboBox.getValue(),
                g8PeriodComboBox.getValue(),
                g8StatusComboBox.getValue()
        );
        reportList.add(r);
        g8ReportTableView.getItems().add(r);

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G8_SupervisionReport.bin");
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
        loadSupervisionReports();
    }

    private void loadSupervisionReports() {
        reportList.clear();
        File f = new File("U4G8_SupervisionReport.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(true) {
                    U4G8_SupervisionReport r = (U4G8_SupervisionReport) ois.readObject();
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

        g8ReportTableView.getItems().clear();
        g8ReportTableView.getItems().addAll(reportList);
    }

    @javafx.fxml.FXML
    public void handleG3AddInspectionFindingButton(ActionEvent actionEvent) {
        /*U4G3 AddInspectionFindingButton*/
        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g3FindingIdTextField.getText().isEmpty() || g3AreaTextField.getText().isEmpty()
                || g3CategoryComboBox.getValue() == null
                || g3SeverityComboBox.getValue() == null
                || g3StatusComboBox.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all inspection finding fields!");
            alert.showAndWait();
            return;
        }
        /*Adding items to ArrayList and showing it through TableView*/
        /*String findingId, String area, String category, String severity, String status*/
        U4G3_InspectionFinding finding = new U4G3_InspectionFinding(
                g3FindingIdTextField.getText(),
                g3AreaTextField.getText(),
                g3CategoryComboBox.getValue(),
                g3SeverityComboBox.getValue(),
                g3StatusComboBox.getValue()
        );
        findingList.add(finding);
        g3FindingTableView.getItems().add(finding);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G3_InspectionFinding.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(finding);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadFindings();
    }

    private void loadFindings(){
        findingList.clear();
        File f = new File("U4G3_InspectionFinding.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(true) {
                    U4G3_InspectionFinding finding = (U4G3_InspectionFinding) ois.readObject();
                    findingList.add(finding);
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

        g3FindingTableView.getItems().clear();
        g3FindingTableView.getItems().addAll(findingList);
    }

    @javafx.fxml.FXML
    public void handleG4ComplianceRecordButton(ActionEvent actionEvent) {
        /*U4G4_ComplianceRecordButton*/
        /*Error Alert*/
        /*Alert alert = new Alert(Alert.AlertType.ERROR);
          alert.setContentText("Please fill in all Bank Registration fields!");
          alert.showAndWait();
          return;*/
        if (g4ComplianceIdTextField.getText().isEmpty() || g4PeriodComboBox.getValue() == null
                || g4StatusComboBox.getValue() == null
                || g4NoteTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Compliance Record fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        /*String complianceId, String period, String status, String monitoringNote*/
        U4G4_ComplianceRecord cr = new U4G4_ComplianceRecord(
                g4ComplianceIdTextField.getText(),
                g4PeriodComboBox.getValue(),
                g4StatusComboBox.getValue(),
                g4NoteTextField.getText()
        );
        complianceList.add(cr);
        g4ComplianceTableView.getItems().add(cr);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U4G4_ComplianceRecord.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(cr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadComplianceRecords();
    }
    private void loadComplianceRecords() {
        complianceList.clear();
        File f = new File("U4G4_ComplianceRecord.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(true) {
                    U4G4_ComplianceRecord cr = (U4G4_ComplianceRecord) ois.readObject();
                    complianceList.add(cr);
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
        g4ComplianceTableView.getItems().clear();
        g4ComplianceTableView.getItems().addAll(complianceList);
    }
}