package com.example.simulatingoperationsofbangladeshbank.towfiqur;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CurrencyManagementOfficerController {

    private static class AppendableObjectOutputStream extends ObjectOutputStream {
        public AppendableObjectOutputStream(OutputStream out) throws IOException {
            super(out);
        }
        @Override
        protected void writeStreamHeader() throws IOException {
            reset();
        }
    }
    @FXML
    private TextField g2AdjustReasonField;
    @FXML private TextField g4SubmissionIdField;
    @FXML private TextField g8ReportIdField;
    @FXML private Tab user6Goal3Tab;
    @FXML private TableView<u6G2_Inventory> g2DataTableView;
    @FXML private DatePicker g1IssueDatePicker;
    @FXML private ComboBox<String> g5StatusCombo;
    @FXML private TableView<u6G6_StockMonitor> g6DataTableView;
    @FXML private TableColumn<u6G4_DamagedNotes, Integer> g4ColDenomination;
    @FXML private ComboBox<Integer> g3DenominationCombo;
    @FXML private TableColumn<u6G5_Destruction, String> g5ColRecordId;
    @FXML private TextField g1HandoverRefField;
    @FXML private Tab user6Goal6Tab;
    @FXML private ComboBox<String> g7SendingFacilityCombo;
    @FXML private DatePicker g5DestructionDatePicker;
    @FXML private TableColumn<u6G8_CirculationReport, Long> g8ColTransfers;
    @FXML private ComboBox<String> g7ReceivingFacilityCombo;
    @FXML private TextField g2AdjustQtyField;
    @FXML private ComboBox<Integer> g2DenominationFilterCombo;
    @FXML private TableColumn<u6G1_CurrencyIssue, Integer> g1ColDenomination;
    @FXML private TableColumn<u6G3_Withdrawal, Long> g3ColQuantity;
    @FXML private TableColumn<u6G1_CurrencyIssue, LocalDate> g1ColIssueDate;
    @FXML private TextField g6ReplenishmentQtyField;
    @FXML private AnchorPane user6Goal3AnchorPane;
    @FXML private TableColumn<u6G6_StockMonitor, Long> g6ColCurrentBalance;
    @FXML private ComboBox<Integer> g1DenominationCombo;
    @FXML private AnchorPane user6RootAnchorPane;
    @FXML private TableColumn<u6G3_Withdrawal, Integer> g3ColDenomination;
    @FXML private TextField g6AlertNoteField;
    @FXML private DatePicker g3WithdrawalDatePicker;
    @FXML private ComboBox<String> g4StatusCombo;
    @FXML private TableView<u6G1_CurrencyIssue> g1DataTableView;
    @FXML private TableColumn<u6G2_Inventory, Long> g2ColIncoming;
    @FXML private TextField g4BranchIdField;
    @FXML private TableColumn<u6G3_Withdrawal, String> g3ColWithdrawalId;
    @FXML private TableColumn<u6G8_CirculationReport, Long> g8ColIssued;
    @FXML private TableView<u6G3_Withdrawal> g3DataTableView;
    @FXML private ComboBox<String> g3FacilityCombo;
    @FXML private TableView<u6G5_Destruction> g5DataTableView;
    @FXML private AnchorPane user6Goal8AnchorPane;
    @FXML private ComboBox<String> g7StatusCombo;
    @FXML private TableColumn<u6G2_Inventory, Long> g2ColBalance;
    @FXML private TextField g5RecordIdField;
    @FXML private TableView<u6G7_Transfers> g7DataTableView;
    @FXML private ComboBox<Integer> g7DenominationCombo;
    @FXML private TextField g3SeriesField;
    @FXML private Tab user6Goal8Tab;
    @FXML private TextField g7QuantityField;
    @FXML private TableColumn<u6G6_StockMonitor, String> g6ColFacilityName;
    @FXML private Tab user6Goal2Tab;
    @FXML private TableColumn<u6G2_Inventory, Long> g2ColOpeningBal;
    @FXML private TableColumn<u6G8_CirculationReport, Long> g8ColOpeningBal;
    @FXML private TextField g1QuantityField;
    @FXML private TableColumn<u6G5_Destruction, Integer> g5ColDenomination;
    @FXML private TableColumn<u6G7_Transfers, String> g7ColStatus;
    @FXML private TextField g3QuantityField;
    @FXML private TableColumn<u6G5_Destruction, Long> g5ColApprovedQty;
    @FXML private TextField g7TransferIdField;
    @FXML private AnchorPane user6Goal2AnchorPane;
    @FXML private TextField g1SeriesField;
    @FXML private TableColumn<u6G3_Withdrawal, String> g3ColSeries;
    @FXML private TextField g1IssueIdField;
    @FXML private TableColumn<u6G7_Transfers, Integer> g7ColDenomination;
    @FXML private Tab user6Goal5Tab;
    @FXML private AnchorPane user6Goal5AnchorPane;
    @FXML private ComboBox<Integer> g8DenominationFilterCombo;
    @FXML private TextField g4AssessmentNoteField;
    @FXML private TableColumn<u6G7_Transfers, String> g7ColRoute;
    @FXML private ComboBox<String> g6FacilitySelectCombo;
    @FXML private TableColumn<u6G7_Transfers, String> g7ColTransferDate;
    @FXML private AnchorPane user6Goal6AnchorPane;
    @FXML private TextField g4CustodyRefField;
    @FXML private TableColumn<u6G5_Destruction, String> g5ColBatchId;
    @FXML private TableColumn<u6G4_DamagedNotes, String> g4ColSubmissionId;
    @FXML private TableView<u6G4_DamagedNotes> g4DataTableView;
    @FXML private ComboBox<String> g2FacilityFilterCombo;
    @FXML private TableView<u6G8_CirculationReport> g8DataTableView;
    @FXML private TableColumn<u6G5_Destruction, String> g5ColStatus;
    @FXML private TableColumn<u6G4_DamagedNotes, Long> g4ColQuantity;
    @FXML private AnchorPane user6Goal7AnchorPane;
    @FXML private TableColumn<u6G7_Transfers, String> g7ColTransferId;
    @FXML private TextField g7TransferDateField;
    @FXML private TableColumn<u6G4_DamagedNotes, String> g4ColBranchId;
    @FXML private TableColumn<u6G1_CurrencyIssue, String> g1ColSeries;
    @FXML private TextField g5DestructionCertRefField;
    @FXML private ComboBox<Integer> g4DenominationCombo;
    @FXML private TableColumn<u6G4_DamagedNotes, String> g4ColStatus;
    @FXML private TableColumn<u6G8_CirculationReport, Long> g8ColDestroyed;
    @FXML private TableColumn<u6G1_CurrencyIssue, Long> g1ColQuantity;
    @FXML private TableColumn<u6G8_CirculationReport, Long> g8ColClosingBal;
    @FXML private TextField g7ReceivedQtyField;
    @FXML private TableColumn<u6G2_Inventory, Integer> g2ColDenomination;
    @FXML private TextField g5BatchIdField;
    @FXML private ComboBox<Integer> g6DenominationFilterCombo;
    @FXML private Tab user6Goal7Tab;
    @FXML private ComboBox<String> g1ReceivingFacilityCombo;
    @FXML private TableColumn<u6G8_CirculationReport, String> g8ColDenomination;
    @FXML private TableColumn<u6G3_Withdrawal, String> g3ColStatus;
    @FXML private TableColumn<u6G2_Inventory, Long> g2ColInTransit;
    @FXML private Tab user6Goal1Tab;
    @FXML private TextField g2PhysicalCountField;
    @FXML private TextField g3ReasonField;
    @FXML private AnchorPane user6Goal1AnchorPane;
    @FXML private TextField g5DestroyedQtyField;
    @FXML private TextField g3WithdrawalIdField;
    @FXML private TableColumn<u6G3_Withdrawal, LocalDate> g3ColWithdrawalDate;
    @FXML private Tab user6Goal4Tab;
    @FXML private AnchorPane user6Goal4AnchorPane;
    @FXML private TableColumn<u6G2_Inventory, Long> g2ColOutgoing;
    @FXML private TableColumn<u6G6_StockMonitor, String> g6ColFacilityId;
    @FXML private TextField g4QuantityField;
    @FXML private TableColumn<u6G2_Inventory, String> g2ColFacilityId;
    @FXML private ComboBox<String> g8FacilityFilterCombo;
    @FXML private TableColumn<u6G6_StockMonitor, Integer> g6ColDenomination;
    @FXML private ComboBox<String> g1AuthInstructionCombo;
    @FXML private ComboBox<String> g8PeriodCombo;
    @FXML private TableColumn<u6G1_CurrencyIssue, String> g1ColIssueId;
    @FXML private TableColumn<u6G7_Transfers, Long> g7ColQuantity;
    @FXML private TableColumn<u6G8_CirculationReport, Long> g8ColWithdrawn;
    @FXML private TableColumn<u6G6_StockMonitor, String> g6ColLowStockAlert;
    @FXML private TableColumn<u6G1_CurrencyIssue, String> g1ColStatus;
    @FXML private TableColumn<u6G5_Destruction, LocalDate> g5ColDestructionDate;
    @FXML private TableColumn<u6G6_StockMonitor, Long> g6ColStockThreshold;


    // 8-ta Goal-er jonno 8-ta ArrayList
    private final ArrayList<u6G1_CurrencyIssue> issueList = new ArrayList<>();
    private final ArrayList<u6G2_Inventory> inventoryList = new ArrayList<>();
    private final ArrayList<u6G3_Withdrawal> withdrawalList = new ArrayList<>();
    private final ArrayList<u6G4_DamagedNotes> damagedList = new ArrayList<>();
    private final ArrayList<u6G5_Destruction> destructionList = new ArrayList<>();
    private final ArrayList<u6G6_StockMonitor> stockMonitorList = new ArrayList<>();
    private final ArrayList<u6G7_Transfers> transferList = new ArrayList<>();
    private final ArrayList<u6G8_CirculationReport> circulationReportList = new ArrayList<>();

    @FXML
    public void initialize() {
            // U6G1 to U6G8 ComboBox Items
            g1AuthInstructionCombo.getItems().addAll("AUTH-2026-01 (Fresh Issue)", "AUTH-2026-02 (Festival Supply)", "AUTH-2026-03 (Vault Replenishment)");
            g1DenominationCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);
            g1ReceivingFacilityCombo.getItems().addAll("Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");

            g2FacilityFilterCombo.getItems().addAll("All Facilities", "Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");
            g2DenominationFilterCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);

            g3FacilityCombo.getItems().addAll("Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");
            g3DenominationCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);

            g4DenominationCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);
            g4StatusCombo.getItems().addAll("Under Assessment", "Verified - Mutilated", "Verified - Soiled", "Approved for Destruction", "Returned");

            g5StatusCombo.getItems().addAll("Authorized", "Scheduled", "Destroyed", "Certificate Issued");

            g6FacilitySelectCombo.getItems().addAll("Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");
            g6DenominationFilterCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);

            g7SendingFacilityCombo.getItems().addAll("Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");
            g7ReceivingFacilityCombo.getItems().addAll("Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");
            g7DenominationCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);
            g7StatusCombo.getItems().addAll("Dispatched", "In Transit", "Received", "Discrepancy Flagged");

            g8PeriodCombo.getItems().addAll("Daily", "Weekly", "Jan-2026", "Feb-2026", "Mar-2026", "Q1-2026", "Q2-2026", "FY-2025-26");
            g8FacilityFilterCombo.getItems().addAll("All Facilities", "Motijheel Main Vault", "Sadarghat Issue Office", "Chattogram Vault", "Sylhet Vault", "Rajshahi Vault", "Khulna Vault");
            g8DenominationFilterCombo.getItems().addAll(1000, 500, 200, 100, 50, 20, 10, 5, 2, 1);

            // U6G1: Currency Issue TableColumns
            g1ColIssueId.setCellValueFactory(new PropertyValueFactory<>("issueId"));
            g1ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g1ColSeries.setCellValueFactory(new PropertyValueFactory<>("series"));
            g1ColQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            g1ColIssueDate.setCellValueFactory(new PropertyValueFactory<>("issueDate"));
            g1ColStatus.setCellValueFactory(new PropertyValueFactory<>("ledgerStatus"));

            // U6G2: Vault Inventory TableColumns
            g2ColFacilityId.setCellValueFactory(new PropertyValueFactory<>("facilityId"));
            g2ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g2ColOpeningBal.setCellValueFactory(new PropertyValueFactory<>("openingBalance"));
            g2ColIncoming.setCellValueFactory(new PropertyValueFactory<>("incomingQty"));
            g2ColOutgoing.setCellValueFactory(new PropertyValueFactory<>("outgoingQty"));
            g2ColInTransit.setCellValueFactory(new PropertyValueFactory<>("inTransitQty"));
            g2ColBalance.setCellValueFactory(new PropertyValueFactory<>("balance"));

            // U6G3: Currency Withdrawal TableColumns
            g3ColWithdrawalId.setCellValueFactory(new PropertyValueFactory<>("withdrawalId"));
            g3ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g3ColSeries.setCellValueFactory(new PropertyValueFactory<>("series"));
            g3ColQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            g3ColWithdrawalDate.setCellValueFactory(new PropertyValueFactory<>("withdrawalDate"));
            g3ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U6G4: Damaged Notes TableColumns
            g4ColSubmissionId.setCellValueFactory(new PropertyValueFactory<>("submissionId"));
            g4ColBranchId.setCellValueFactory(new PropertyValueFactory<>("branchId"));
            g4ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g4ColQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            g4ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U6G5: Authorized Destruction TableColumns
            g5ColRecordId.setCellValueFactory(new PropertyValueFactory<>("recordId"));
            g5ColBatchId.setCellValueFactory(new PropertyValueFactory<>("batchId"));
            g5ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g5ColApprovedQty.setCellValueFactory(new PropertyValueFactory<>("approvedQty"));
            g5ColDestructionDate.setCellValueFactory(new PropertyValueFactory<>("destructionDate"));
            g5ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U6G6: Facility Cash Stock Monitor TableColumns
            g6ColFacilityId.setCellValueFactory(new PropertyValueFactory<>("facilityId"));
            g6ColFacilityName.setCellValueFactory(new PropertyValueFactory<>("name"));
            g6ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g6ColCurrentBalance.setCellValueFactory(new PropertyValueFactory<>("currentBalance"));
            g6ColStockThreshold.setCellValueFactory(new PropertyValueFactory<>("stockThreshold"));
            g6ColLowStockAlert.setCellValueFactory(new PropertyValueFactory<>("lowStockAlert"));

            // U6G7: Inter-Facility Transfers TableColumns
            g7ColTransferId.setCellValueFactory(new PropertyValueFactory<>("transferId"));
            g7ColTransferDate.setCellValueFactory(new PropertyValueFactory<>("transferDate"));
            g7ColRoute.setCellValueFactory(new PropertyValueFactory<>("sourceFacility"));
            g7ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g7ColQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            g7ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U6G8: Currency Circulation Report TableColumns
            g8ColDenomination.setCellValueFactory(new PropertyValueFactory<>("denomination"));
            g8ColOpeningBal.setCellValueFactory(new PropertyValueFactory<>("openingBalance"));
            g8ColIssued.setCellValueFactory(new PropertyValueFactory<>("issuedQty"));
            g8ColWithdrawn.setCellValueFactory(new PropertyValueFactory<>("withdrawnQty"));
            g8ColDestroyed.setCellValueFactory(new PropertyValueFactory<>("destroyedQty"));
            g8ColTransfers.setCellValueFactory(new PropertyValueFactory<>("netTransfersQty"));
            g8ColClosingBal.setCellValueFactory(new PropertyValueFactory<>("closingBalance"));

        loadCurrencyIssues();
        loadInventories();
        loadWithdrawals();
        loadDamagedNotes();
        loadDestructions();
        loadStockMonitors();
        loadTransfers();
        loadCirculationReports();



    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }


    // ==================== U6G1: CURRENCY ISSUE ====================
    @FXML
    public void handleG1ConfirmIssue(ActionEvent actionEvent) {
        /*U6G1 ConfirmIssue*/
        /*Error Alert*/
        if (g1IssueIdField.getText().isEmpty() || g1AuthInstructionCombo.getValue() == null
                || g1DenominationCombo.getValue() == null || g1SeriesField.getText().isEmpty()
                || g1QuantityField.getText().isEmpty() || g1IssueDatePicker.getValue() == null
                || g1ReceivingFacilityCombo.getValue() == null || g1HandoverRefField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Currency Issue fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u6G1_CurrencyIssue ci = new u6G1_CurrencyIssue(
                g1IssueIdField.getText(),
                g1AuthInstructionCombo.getValue(),
                g1DenominationCombo.getValue(),
                g1SeriesField.getText(),
                Long.parseLong(g1QuantityField.getText()),
                g1IssueDatePicker.getValue(),
                g1ReceivingFacilityCombo.getValue(),
                g1HandoverRefField.getText(),
                "Issued"
        );
        issueList.add(ci);
        g1DataTableView.getItems().add(ci);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G1_CurrencyIssue.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(ci);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadCurrencyIssues();
    }

    private void loadCurrencyIssues() {
        issueList.clear();
        File f = new File("U6G1_CurrencyIssue.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G1_CurrencyIssue ci = (u6G1_CurrencyIssue) ois.readObject();
                    issueList.add(ci);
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
        g1DataTableView.getItems().clear();
        g1DataTableView.getItems().addAll(issueList);
    }

    @FXML
    public void handleG1PreviewLedger(ActionEvent actionEvent) {
        loadCurrencyIssues();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Loaded " + issueList.size() + " currency issue records.");
        alert.showAndWait();
    }

    @FXML
    public void handleG1ReconcileBalance(ActionEvent actionEvent) {
        u6G1_CurrencyIssue selected = g1DataTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setLedgerStatus("Reconciled");
            g1DataTableView.refresh();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Issue ID " + selected.getIssueId() + " reconciled.");
            alert.showAndWait();
        }
    }

    @FXML
    public void handleG1ViewAuditTrail(ActionEvent actionEvent) {
        loadCurrencyIssues();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Issue Entries in U6G1_CurrencyIssue.bin: " + issueList.size());
        alert.showAndWait();
    }

    // ==================== U6G2: VAULT INVENTORY ====================
    @FXML
    public void handleG2SubmitAdjustment(ActionEvent actionEvent) {
        /*U6G2 SubmitAdjustment*/
        /*Error Alert*/
        if (g2FacilityFilterCombo.getValue() == null || g2DenominationFilterCombo.getValue() == null
                || g2AdjustQtyField.getText().isEmpty() || g2PhysicalCountField.getText().isEmpty()
                || g2AdjustReasonField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Vault Inventory fields!");
            alert.showAndWait();
            return;
        }

        long adjustQty = Long.parseLong(g2AdjustQtyField.getText());
        long physicalCount = Long.parseLong(g2PhysicalCountField.getText());

        /*Adding items to ArrayList and showing it through TableView*/
        u6G2_Inventory inv = new u6G2_Inventory(
                g2FacilityFilterCombo.getValue(),
                g2DenominationFilterCombo.getValue(),
                physicalCount,
                adjustQty > 0 ? adjustQty : 0,
                adjustQty < 0 ? Math.abs(adjustQty) : 0,
                0L,
                physicalCount + adjustQty
        );
        inventoryList.add(inv);
        g2DataTableView.getItems().add(inv);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G2_Inventory.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(inv);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadInventories();
    }

    private void loadInventories() {
        inventoryList.clear();
        File f = new File("U6G2_Inventory.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G2_Inventory inv = (u6G2_Inventory) ois.readObject();
                    inventoryList.add(inv);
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
        g2DataTableView.getItems().clear();
        g2DataTableView.getItems().addAll(inventoryList);
    }

    @FXML
    public void handleG2CalculateBalances(ActionEvent actionEvent) {
        loadInventories();
        g2DataTableView.refresh();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Updated inventory balances for " + inventoryList.size() + " records.");
        alert.showAndWait();
    }

    @FXML
    public void handleG2ReconcileCount(ActionEvent actionEvent) {
        u6G2_Inventory selected = g2DataTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            g2DataTableView.refresh();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Physical count verified for Facility: " + selected.getFacilityId());
            alert.showAndWait();
        }
    }

    @FXML
    public void handleG2ViewAuditTrail(ActionEvent actionEvent) {
        loadInventories();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Inventory Records in U6G2_Inventory.bin: " + inventoryList.size());
        alert.showAndWait();
    }

    // ==================== U6G3: CURRENCY WITHDRAWAL ====================
    @FXML
    public void handleG3ConfirmWithdrawal(ActionEvent actionEvent) {
        /*U6G3 ConfirmWithdrawal*/
        /*Error Alert*/
        if (g3WithdrawalIdField.getText().isEmpty() || g3FacilityCombo.getValue() == null
                || g3DenominationCombo.getValue() == null || g3SeriesField.getText().isEmpty()
                || g3QuantityField.getText().isEmpty() || g3WithdrawalDatePicker.getValue() == null
                || g3ReasonField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Currency Withdrawal fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u6G3_Withdrawal wd = new u6G3_Withdrawal(
                g3WithdrawalIdField.getText(),
                g3FacilityCombo.getValue(),
                g3DenominationCombo.getValue(),
                g3SeriesField.getText(),
                Long.parseLong(g3QuantityField.getText()),
                g3WithdrawalDatePicker.getValue(),
                g3ReasonField.getText(),
                "Withdrawn"
        );
        withdrawalList.add(wd);
        g3DataTableView.getItems().add(wd);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G3_Withdrawal.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(wd);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadWithdrawals();
    }

    private void loadWithdrawals() {
        withdrawalList.clear();
        File f = new File("U6G3_Withdrawal.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G3_Withdrawal wd = (u6G3_Withdrawal) ois.readObject();
                    withdrawalList.add(wd);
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
        g3DataTableView.getItems().clear();
        g3DataTableView.getItems().addAll(withdrawalList);
    }

    @FXML
    public void handleG3PreviewDeduction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Withdrawal ID: " + g3WithdrawalIdField.getText() + " | Qty: " + g3QuantityField.getText());
        alert.showAndWait();
    }

    @FXML
    public void handleG3ReconcileBalance(ActionEvent actionEvent) {
        u6G3_Withdrawal selected = g3DataTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Reconciled");
            g3DataTableView.refresh();
        }
    }

    @FXML
    public void handleG3ViewAuditTrail(ActionEvent actionEvent) {
        loadWithdrawals();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Withdrawal Records in U6G3_Withdrawal.bin: " + withdrawalList.size());
        alert.showAndWait();
    }

    // ==================== U6G4: DAMAGED NOTES ====================
    @FXML
    public void handleG4RegisterDamagedNotes(ActionEvent actionEvent) {
        /*U6G4 RegisterDamagedNotes*/
        /*Error Alert*/
        if (g4SubmissionIdField.getText().isEmpty() || g4BranchIdField.getText().isEmpty()
                || g4DenominationCombo.getValue() == null || g4QuantityField.getText().isEmpty()
                || g4CustodyRefField.getText().isEmpty() || g4StatusCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Damaged Notes fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u6G4_DamagedNotes dn = new u6G4_DamagedNotes(
                g4SubmissionIdField.getText(),
                g4BranchIdField.getText(),
                g4DenominationCombo.getValue(),
                Long.parseLong(g4QuantityField.getText()),
                g4CustodyRefField.getText(),
                g4AssessmentNoteField.getText(),
                g4StatusCombo.getValue()
        );
        damagedList.add(dn);
        g4DataTableView.getItems().add(dn);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G4_DamagedNotes.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(dn);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadDamagedNotes();
    }

    private void loadDamagedNotes() {
        damagedList.clear();
        File f = new File("U6G4_DamagedNotes.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G4_DamagedNotes dn = (u6G4_DamagedNotes) ois.readObject();
                    damagedList.add(dn);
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
        g4DataTableView.getItems().clear();
        g4DataTableView.getItems().addAll(damagedList);
    }

    @FXML
    public void handleG4CheckDuplicate(ActionEvent actionEvent) {
        loadDamagedNotes();
        String targetId = g4SubmissionIdField.getText();
        boolean duplicate = false;
        for (u6G4_DamagedNotes d : damagedList) {
            if (d.getSubmissionId().equalsIgnoreCase(targetId)) {
                duplicate = true;
                break;
            }
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(duplicate ? "Duplicate Submission ID found: " + targetId : "No duplicate found for: " + targetId);
        alert.showAndWait();
    }

    @FXML
    public void handleG4ViewAuditTrail(ActionEvent actionEvent) {
        loadDamagedNotes();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Damaged Note Records in U6G4_DamagedNotes.bin: " + damagedList.size());
        alert.showAndWait();
    }

    // ==================== U6G5: AUTHORIZED DESTRUCTION ====================
    @FXML
    public void handleG5ConfirmDestruction(ActionEvent actionEvent) {
        /*U6G5 ConfirmDestruction*/
        /*Error Alert*/
        if (g5RecordIdField.getText().isEmpty() || g5BatchIdField.getText().isEmpty()
                || g5DestroyedQtyField.getText().isEmpty() || g5DestructionDatePicker.getValue() == null
                || g5DestructionCertRefField.getText().isEmpty() || g5StatusCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Authorized Destruction fields!");
            alert.showAndWait();
            return;
        }

        int denom = 1000;
        if (g4DenominationCombo.getValue() != null) {
            denom = g4DenominationCombo.getValue();
        }
        long destroyedQty = Long.parseLong(g5DestroyedQtyField.getText());

        /*Adding items to ArrayList and showing it through TableView*/
        u6G5_Destruction des = new u6G5_Destruction(
                g5RecordIdField.getText(),
                g5BatchIdField.getText(),
                denom,
                destroyedQty,
                destroyedQty,
                g5DestructionDatePicker.getValue(),
                g5DestructionCertRefField.getText(),
                g5StatusCombo.getValue()
        );
        destructionList.add(des);
        g5DataTableView.getItems().add(des);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G5_Destruction.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(des);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadDestructions();
    }

    private void loadDestructions() {
        destructionList.clear();
        File f = new File("U6G5_Destruction.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G5_Destruction des = (u6G5_Destruction) ois.readObject();
                    destructionList.add(des);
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
        g5DataTableView.getItems().clear();
        g5DataTableView.getItems().addAll(destructionList);
    }

    @FXML
    public void handleG5PreviewLedger(ActionEvent actionEvent) {
        loadDestructions();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Loaded " + destructionList.size() + " destruction records.");
        alert.showAndWait();
    }

    @FXML
    public void handleG5ReconcileBalance(ActionEvent actionEvent) {
        u6G5_Destruction selected = g5DataTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Reconciled");
            g5DataTableView.refresh();
        }
    }

    @FXML
    public void handleG5ViewAuditTrail(ActionEvent actionEvent) {
        loadDestructions();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Destruction Records in U6G5_Destruction.bin: " + destructionList.size());
        alert.showAndWait();
    }

    // ==================== U6G6: FACILITY CASH STOCK MONITOR ====================
    @FXML
    public void handleG6SubmitReplenishmentRequest(ActionEvent actionEvent) {
        /*U6G6 SubmitReplenishmentRequest*/
        /*Error Alert*/
        if (g6FacilitySelectCombo.getValue() == null || g6DenominationFilterCombo.getValue() == null
                || g6ReplenishmentQtyField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Stock Monitor fields!");
            alert.showAndWait();
            return;
        }

        long qty = Long.parseLong(g6ReplenishmentQtyField.getText());
        String alertStatus = "NORMAL";
        if (qty < 50000L) {
            alertStatus = "LOW STOCK";
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u6G6_StockMonitor sm = new u6G6_StockMonitor(
                "FAC-01",
                g6FacilitySelectCombo.getValue(),
                g6DenominationFilterCombo.getValue(),
                qty,
                50000L,
                alertStatus,
                qty,
                g6AlertNoteField.getText()
        );
        stockMonitorList.add(sm);
        g6DataTableView.getItems().add(sm);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G6_StockMonitor.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(sm);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadStockMonitors();
    }

    private void loadStockMonitors() {
        stockMonitorList.clear();
        File f = new File("U6G6_StockMonitor.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G6_StockMonitor sm = (u6G6_StockMonitor) ois.readObject();
                    stockMonitorList.add(sm);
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
        g6DataTableView.getItems().clear();
        g6DataTableView.getItems().addAll(stockMonitorList);
    }

    @FXML
    public void handleG6CheckThresholds(ActionEvent actionEvent) {
        loadStockMonitors();
        long lowCount = 0;
        for (u6G6_StockMonitor s : stockMonitorList) {
            if ("LOW STOCK".equalsIgnoreCase(s.getLowStockAlert())) {
                lowCount++;
            }
        }
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText("Low stock alerts active: " + lowCount);
        alert.showAndWait();
    }

    @FXML
    public void handleG6TrackAlertStatus(ActionEvent actionEvent) {
        u6G6_StockMonitor selected = g6DataTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText(selected.getName() + " -> Status: " + selected.getLowStockAlert());
            alert.showAndWait();
        }
    }

    @FXML
    public void handleG6ViewAuditTrail(ActionEvent actionEvent) {
        loadStockMonitors();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Stock Monitor Records in U6G6_StockMonitor.bin: " + stockMonitorList.size());
        alert.showAndWait();
    }

    // ==================== U6G7: INTER-FACILITY TRANSFERS ====================
    @FXML
    public void handleG7ConfirmDispatch(ActionEvent actionEvent) {
        /*U6G7 ConfirmDispatch*/
        /*Error Alert*/
        if (g7TransferIdField.getText().isEmpty() || g7TransferDateField.getText().isEmpty()
                || g7SendingFacilityCombo.getValue() == null || g7ReceivingFacilityCombo.getValue() == null
                || g7DenominationCombo.getValue() == null || g7QuantityField.getText().isEmpty()
                || g7StatusCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Inter-Facility Transfer fields!");
            alert.showAndWait();
            return;
        }

        long receivedQty = 0L;
        if (g7ReceivedQtyField.getText() != null && !g7ReceivedQtyField.getText().isBlank()) {
            receivedQty = Long.parseLong(g7ReceivedQtyField.getText());
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u6G7_Transfers tr = new u6G7_Transfers(
                g7TransferIdField.getText(),
                g7TransferDateField.getText(),
                g7SendingFacilityCombo.getValue(),
                g7ReceivingFacilityCombo.getValue(),
                g7DenominationCombo.getValue(),
                Long.parseLong(g7QuantityField.getText()),
                receivedQty,
                g7StatusCombo.getValue()
        );
        transferList.add(tr);
        g7DataTableView.getItems().add(tr);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G7_Transfers.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(tr);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadTransfers();
    }

    private void loadTransfers() {
        transferList.clear();
        File f = new File("U6G7_Transfers.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G7_Transfers tr = (u6G7_Transfers) ois.readObject();
                    transferList.add(tr);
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
        g7DataTableView.getItems().clear();
        g7DataTableView.getItems().addAll(transferList);
    }

    @FXML
    public void handleG7RecordReceipt(ActionEvent actionEvent) {
        u6G7_Transfers selected = g7DataTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStatus("Received (" + g7ReceivedQtyField.getText() + ")");
            g7DataTableView.refresh();
        }
    }

    @FXML
    public void handleG7ViewAuditTrail(ActionEvent actionEvent) {
        loadTransfers();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Transfer Records in U6G7_Transfers.bin: " + transferList.size());
        alert.showAndWait();
    }

    // ==================== U6G8: CURRENCY CIRCULATION REPORT ====================
    @FXML
    public void handleG8GenerateReport(ActionEvent actionEvent) {
        /*U6G8 GenerateReport*/
        /*Error Alert*/
        if (g8ReportIdField.getText().isEmpty() || g8PeriodCombo.getValue() == null
                || g8FacilityFilterCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Circulation Report fields!");
            alert.showAndWait();
            return;
        }

        long totalIssued = 0;
        for (u6G1_CurrencyIssue c : issueList) {
            totalIssued = totalIssued + c.getQuantity();
        }

        long totalWithdrawn = 0;
        for (u6G3_Withdrawal w : withdrawalList) {
            totalWithdrawn = totalWithdrawn + w.getQuantity();
        }

        long totalDestroyed = 0;
        for (u6G5_Destruction d : destructionList) {
            totalDestroyed = totalDestroyed + d.getDestroyedQty();
        }

        long totalTransfers = 0;
        for (u6G7_Transfers t : transferList) {
            totalTransfers = totalTransfers + t.getQuantity();
        }

        int denom = 1000;
        if (g8DenominationFilterCombo.getValue() != null) {
            denom = g8DenominationFilterCombo.getValue();
        }

        long closing = totalIssued - totalWithdrawn - totalDestroyed + totalTransfers;

        /*Adding items to ArrayList and showing it through TableView*/
        u6G8_CirculationReport rep = new u6G8_CirculationReport(
                g8ReportIdField.getText(),
                g8PeriodCombo.getValue(),
                denom,
                g8FacilityFilterCombo.getValue(),
                0L,
                totalIssued,
                totalWithdrawn,
                totalDestroyed,
                totalTransfers,
                closing
        );
        circulationReportList.add(rep);
        g8DataTableView.getItems().add(rep);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U6G8_CirculationReport.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(rep);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadCirculationReports();
    }

    private void loadCirculationReports() {
        circulationReportList.clear();
        File f = new File("U6G8_CirculationReport.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u6G8_CirculationReport rep = (u6G8_CirculationReport) ois.readObject();
                    circulationReportList.add(rep);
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
        g8DataTableView.getItems().clear();
        g8DataTableView.getItems().addAll(circulationReportList);
    }

    @FXML
    public void handleG8ReconcileTotals(ActionEvent actionEvent) {
        loadCirculationReports();
        g8DataTableView.refresh();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Reconciled " + circulationReportList.size() + " circulation reports.");
        alert.showAndWait();
    }

    @FXML
    public void handleG8SubmitToED(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Report ID: " + g8ReportIdField.getText() + " submitted to Executive Director.");
        alert.showAndWait();
    }

    @FXML
    public void handleG8ViewAuditTrail(ActionEvent actionEvent) {
        loadCirculationReports();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Circulation Reports in U6G8_CirculationReport.bin: " + circulationReportList.size());
        alert.showAndWait();
    }

    // ==================== SIGN OUT ====================
    @FXML
    public void handleSignOutButton(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LoginView.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}