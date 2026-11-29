package com.example.simulatingoperationsofbangladeshbank.towfiqur;

import com.example.simulatingoperationsofbangladeshbank.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class MonetaryPolicyOfficerController {
    @FXML
    private TextField g4IndicatorIdField;
    @FXML
    private TableView<Object> g2DataTableView;
    @FXML
    private ComboBox<String> g6IndicatorTypeCombo;
    @FXML
    private TableColumn<Object, Object> g8ColPreparedDate;
    @FXML
    private ComboBox<String> g4PeriodCombo;
    @FXML
    private AnchorPane user5Goal7AnchorPane;
    @FXML
    private TableColumn<Object, Object> g3ColBroadMoney;
    @FXML
    private TextField g7AssumptionsField;
    @FXML
    private TableView<Object> g6DataTableView;
    @FXML
    private TableColumn<Object, Object> g8ColRecipient;
    @FXML
    private TextField g4SourceRefField;
    @FXML
    private Tab user5Goal8Tab;
    @FXML
    private TableColumn<Object, Object> g8ColGovDecision;
    @FXML
    private ComboBox<String> g8AnalysisReportCombo;
    @FXML
    private TableColumn<Object, Object> g1ColPolicyRate;
    @FXML
    private TableColumn<Object, Object> g4ColSource;
    @FXML
    private Tab user5Goal2Tab;
    @FXML
    private TextField g8RecommendationTextField;
    @FXML
    private TableColumn<Object, Object> g6ColPeriod1Val;
    @FXML
    private TextField g4AssumptionsField;
    @FXML
    private TextField g1DecisionIdField;
    @FXML
    private TableColumn<Object, Object> g3ColReserveMoney;
    @FXML
    private TextField g5InstrumentIdField;
    @FXML
    private DatePicker g8PreparedDatePicker;
    @FXML
    private AnchorPane user5Goal6AnchorPane;
    @FXML
    private TableColumn<Object, Object> g6ColMetric;
    @FXML
    private Tab user5Goal5Tab;
    @FXML
    private TextField g7ReportIdField;
    @FXML
    private TableView<Object> g1DataTableView;
    @FXML
    private TableView<Object> g3DataTableView;
    @FXML
    private TableView<Object> g5DataTableView;
    @FXML
    private ComboBox<String> g2ReportingCycleCombo;
    @FXML
    private TextField g2MeetingIdField;
    @FXML
    private TextField g5EffectivePeriodField;
    @FXML
    private TableColumn<Object, Object> g7ColPeriod;
    @FXML
    private TableColumn<Object, Object> g2ColLinkedDecision;
    @FXML
    private TextField g3ReserveMoneyField;
    @FXML
    private TableColumn<Object, Object> g5ColParameters;
    @FXML
    private TableView<Object> g7DataTableView;
    @FXML
    private TextField g8ExpectedImpactField;
    @FXML
    private ComboBox<String> g6Period1Combo;
    @FXML
    private Tab user5Goal6Tab;
    @FXML
    private AnchorPane user5RootAnchorPane;
    @FXML
    private TableColumn<Object, Object> g2ColMeetingDate;
    @FXML
    private TableColumn<Object, Object> g3ColStatId;
    @FXML
    private TableColumn<Object, Object> g2ColParticipants;
    @FXML
    private TextField g1SourceDocRefField;
    @FXML
    private TableColumn<Object, Object> g1ColDecisionDate;
    @FXML
    private TextField g5ParametersField;
    @FXML
    private TableColumn<Object, Object> g5ColName;
    @FXML
    private ComboBox<String> g7LinkedDecisionCombo;
    @FXML
    private AnchorPane user5Goal1AnchorPane;
    @FXML
    private TextField g6DifferenceField;
    @FXML
    private DatePicker g1DecisionDatePicker;
    @FXML
    private ComboBox<String> g3UnitCombo;
    @FXML
    private ComboBox<String> g2LinkedDecisionCombo;
    @FXML
    private TextField g4UnitField;
    @FXML
    private Tab user5Goal3Tab;
    @FXML
    private TableColumn<Object, Object> g8ColEdReview;
    @FXML
    private ComboBox<String> g4IndicatorNameCombo;
    @FXML
    private TextField g1StatusField;
    @FXML
    private AnchorPane user5Goal4AnchorPane;
    @FXML
    private ComboBox<String> g5ReportingCycleCombo;
    @FXML
    private TableColumn<Object, Object> g6ColPeriod2Val;
    @FXML
    private TableColumn<Object, Object> g7ColSourceType;
    @FXML
    private TextField g3StatIdField;
    @FXML
    private ComboBox<String> g1ReportingCycleCombo;
    @FXML
    private TextField g2ParticipantsField;
    @FXML
    private TableColumn<Object, Object> g2ColAgenda;
    @FXML
    private TableColumn<Object, Object> g3ColPeriod;
    @FXML
    private TableView<Object> g4DataTableView;
    @FXML
    private DatePicker g2MeetingDatePicker;
    @FXML
    private TableView<Object> g8DataTableView;
    @FXML
    private TextField g2NotesField;
    @FXML
    private TableColumn<Object, Object> g5ColStatus;
    @FXML
    private TextField g3AssumptionsField;
    @FXML
    private TableColumn<Object, Object> g3ColSourceRef;
    @FXML
    private TableColumn<Object, Object> g7ColValue;
    @FXML
    private TextField g1PolicyRateField;
    @FXML
    private Tab user5Goal4Tab;
    @FXML
    private AnchorPane user5Goal3AnchorPane;
    @FXML
    private TableColumn<Object, Object> g8ColDgReview;
    @FXML
    private TextField g5SourceDocRefField;
    @FXML
    private TableColumn<Object, Object> g6ColOutlierFlag;
    @FXML
    private TextField g7InterpretationField;
    @FXML
    private TextField g3SourceRefField;
    @FXML
    private TextField g4ValueField;
    @FXML
    private TextField g5InstrumentNameField;
    @FXML
    private TableColumn<Object, Object> g4ColName;
    @FXML
    private TableColumn<Object, Object> g7ColRecordId;
    @FXML
    private TableColumn<Object, Object> g5ColEffectivePeriod;
    @FXML
    private TableColumn<Object, Object> g8ColRecId;
    @FXML
    private Tab user5Goal1Tab;
    @FXML
    private ComboBox<String> g3PeriodCombo;
    @FXML
    private ComboBox<String> g8RecipientCombo;
    @FXML
    private TextField g6AnalystNoteField;
    @FXML
    private TableColumn<Object, Object> g2ColMeetingId;
    @FXML
    private ComboBox<String> g7LinkedMeetingCombo;
    @FXML
    private TableColumn<Object, Object> g1ColCycleId;
    @FXML
    private Button handleG3SubmitMoneySupply;
    @FXML
    private TableColumn<Object, Object> g4ColPeriod;
    @FXML
    private AnchorPane user5Goal2AnchorPane;
    @FXML
    private TableColumn<Object, Object> g6ColDifference;
    @FXML
    private TextField g3BroadMoneyField;
    @FXML
    private TextField g1AnalystAssumptionsField;
    @FXML
    private TableColumn<Object, Object> g4ColIndicatorId;
    @FXML
    private ComboBox<String> g6Period2Combo;
    @FXML
    private TableColumn<Object, Object> g1ColDecisionId;
    @FXML
    private AnchorPane user5Goal5AnchorPane;
    @FXML
    private TextField g2AgendaField;
    @FXML
    private TableColumn<Object, Object> g5ColInstrumentId;
    @FXML
    private AnchorPane user5Goal8AnchorPane;
    @FXML
    private TableColumn<Object, Object> g4ColValue;
    @FXML
    private TableColumn<Object, Object> g7ColValidationStatus;
    @FXML
    private TextField g8RecommendationIdField;
    @FXML
    private TableColumn<Object, Object> g1ColStatus;
    @FXML
    private Tab user5Goal7Tab;
    @FXML
    private ComboBox<String> g7ReportingPeriodCombo;


    // 8-ta Goal-er jonno 8-ta Basic ArrayList
    ArrayList<u5G1_RateDecison> rateDecisionList = new ArrayList<>();
    ArrayList<u5G2_PolicyMettngs> mpcMeetingList = new ArrayList<>();
    ArrayList<u5G3_MoneySupply> moneySupplyList = new ArrayList<>();
    ArrayList<u5G4_Inflation> inflationList = new ArrayList<>();
    ArrayList<u5G5_Instruments> instrumentList = new ArrayList<>();
    ArrayList<u5G6_Comparison> trendComparisonList = new ArrayList<>();
    ArrayList<u5G7_PolicyAnalysis> analysisReportList = new ArrayList<>();
    ArrayList<u5G8_Recommendations> recommendationList = new ArrayList<>();



    public void initialize() {

            // U5G1 to U5G8 ComboBox Items
            g1ReportingCycleCombo.getItems().addAll("MPC-2026-Q1", "MPC-2026-Q2", "MPC-2026-H1", "MPC-2026-H2", "Emergency Review");
            g2ReportingCycleCombo.getItems().addAll("MPC-2026-Q1", "MPC-2026-Q2", "MPC-2026-H1", "MPC-2026-H2");
            g2LinkedDecisionCombo.getItems().addAll("DEC-2026-01 (Repo 10.0%)", "DEC-2026-02 (SDF 8.5%)", "DEC-2026-03 (SLF 11.5%)");
            g3PeriodCombo.getItems().addAll("Jan-2026", "Feb-2026", "Mar-2026", "Q1-2026", "Q2-2026", "FY-2025-26");
            g3UnitCombo.getItems().addAll("BDT Crore", "BDT Billion", "YoY Growth (%)", "MoM Change (%)");
            g4IndicatorNameCombo.getItems().addAll("Headline CPI Inflation", "Food Inflation", "Non-Food Inflation", "Core Inflation");
            g4PeriodCombo.getItems().addAll("Jan-2026", "Feb-2026", "Mar-2026", "Q1-2026", "Q2-2026");
            g5ReportingCycleCombo.getItems().addAll("MPC-2026-Q1", "MPC-2026-Q2", "MPC-2026-H1", "MPC-2026-H2");
            g6IndicatorTypeCombo.getItems().addAll("Policy Rate (Repo)", "Broad Money (M2)", "Reserve Money (RM)", "CPI Inflation", "Credit Growth");
            g6Period1Combo.getItems().addAll("Q3-2025", "Q4-2025", "Jan-2026", "Feb-2026", "Q1-2026");
            g6Period2Combo.getItems().addAll("Q4-2025", "Jan-2026", "Feb-2026", "Mar-2026", "Q2-2026");
            g7ReportingPeriodCombo.getItems().addAll("Q1-2026", "Q2-2026", "H1-2026", "H2-2026", "FY-2025-26");
            g7LinkedDecisionCombo.getItems().addAll("DEC-2026-01", "DEC-2026-02", "DEC-2026-03");
            g7LinkedMeetingCombo.getItems().addAll("MTG-2026-01", "MTG-2026-02", "MTG-2026-03");
            g8AnalysisReportCombo.getItems().addAll("RPT-2026-01", "RPT-2026-02", "RPT-2026-03");
            g8RecipientCombo.getItems().addAll("Executive Director", "Deputy Governor", "Governor", "MPC Secretariat");

            // U5G1: Policy Rate Decision TableColumns
            g1ColDecisionId.setCellValueFactory(new PropertyValueFactory<>("decisionId"));
            g1ColCycleId.setCellValueFactory(new PropertyValueFactory<>("reportingCycle"));
            g1ColPolicyRate.setCellValueFactory(new PropertyValueFactory<>("policyRate"));
            g1ColDecisionDate.setCellValueFactory(new PropertyValueFactory<>("decisionDate"));
            g1ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U5G2: MPC Meeting TableColumns
            g2ColMeetingId.setCellValueFactory(new PropertyValueFactory<>("meetingId"));
            g2ColMeetingDate.setCellValueFactory(new PropertyValueFactory<>("meetingDate"));
            g2ColAgenda.setCellValueFactory(new PropertyValueFactory<>("agenda"));
            g2ColParticipants.setCellValueFactory(new PropertyValueFactory<>("participants"));
            g2ColLinkedDecision.setCellValueFactory(new PropertyValueFactory<>("linkedDecisionRef"));

            // U5G3: Money Supply Stats TableColumns
            g3ColStatId.setCellValueFactory(new PropertyValueFactory<>("statId"));
            g3ColPeriod.setCellValueFactory(new PropertyValueFactory<>("period"));
            g3ColBroadMoney.setCellValueFactory(new PropertyValueFactory<>("broadMoney"));
            g3ColReserveMoney.setCellValueFactory(new PropertyValueFactory<>("reserveMoney"));
            g3ColSourceRef.setCellValueFactory(new PropertyValueFactory<>("sourceRef"));

            // U5G4: Inflation Observation TableColumns
            g4ColIndicatorId.setCellValueFactory(new PropertyValueFactory<>("indicatorId"));
            g4ColName.setCellValueFactory(new PropertyValueFactory<>("indicatorName"));
            g4ColPeriod.setCellValueFactory(new PropertyValueFactory<>("period"));
            g4ColValue.setCellValueFactory(new PropertyValueFactory<>("value"));
            g4ColSource.setCellValueFactory(new PropertyValueFactory<>("sourceRef"));

            // U5G5: Monetary Instrument TableColumns
            g5ColInstrumentId.setCellValueFactory(new PropertyValueFactory<>("instrumentId"));
            g5ColName.setCellValueFactory(new PropertyValueFactory<>("instrumentName"));
            g5ColParameters.setCellValueFactory(new PropertyValueFactory<>("parameters"));
            g5ColEffectivePeriod.setCellValueFactory(new PropertyValueFactory<>("effectivePeriod"));
            g5ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U5G6: Trend & Period Comparison TableColumns
            g6ColMetric.setCellValueFactory(new PropertyValueFactory<>("indicatorType"));
            g6ColPeriod1Val.setCellValueFactory(new PropertyValueFactory<>("period1Value"));
            g6ColPeriod2Val.setCellValueFactory(new PropertyValueFactory<>("period2Value"));
            g6ColDifference.setCellValueFactory(new PropertyValueFactory<>("difference"));
            g6ColOutlierFlag.setCellValueFactory(new PropertyValueFactory<>("outlierFlag"));

            // U5G7: Monetary Analysis Report TableColumns
            g7ColRecordId.setCellValueFactory(new PropertyValueFactory<>("recordId"));
            g7ColSourceType.setCellValueFactory(new PropertyValueFactory<>("sourceType"));
            g7ColPeriod.setCellValueFactory(new PropertyValueFactory<>("period"));
            g7ColValue.setCellValueFactory(new PropertyValueFactory<>("value"));
            g7ColValidationStatus.setCellValueFactory(new PropertyValueFactory<>("validationStatus"));

            // U5G8: Policy Recommendation TableColumns
            g8ColRecId.setCellValueFactory(new PropertyValueFactory<>("recommendationId"));
            g8ColRecipient.setCellValueFactory(new PropertyValueFactory<>("recipient"));
            g8ColPreparedDate.setCellValueFactory(new PropertyValueFactory<>("preparedDate"));
            g8ColEdReview.setCellValueFactory(new PropertyValueFactory<>("edStatus"));
            g8ColDgReview.setCellValueFactory(new PropertyValueFactory<>("dgStatus"));
            g8ColGovDecision.setCellValueFactory(new PropertyValueFactory<>("governorStatus"));

        // Table-e ager save kora data load
        loadRateDecisions();
        loadMpcMeetings();
        loadMoneySupplyStats();
        loadInflationObservations();
        loadMonetaryInstruments();
        loadTrendComparisons();
        loadAnalysisReports();
        loadPolicyRecommendations();

    }




    // ==================== U5G1 ====================
    @FXML
    public void handleG1RecordRateDecision(ActionEvent actionEvent) {
        /*U5G1 RecordRateDecision*/
        /*Error Alert*/
        if (g1DecisionIdField.getText().isEmpty() || g1ReportingCycleCombo.getValue() == null
                || g1PolicyRateField.getText().isEmpty() || g1DecisionDatePicker.getValue() == null
                || g1SourceDocRefField.getText().isEmpty() || g1StatusField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Rate Decision fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G1_RateDecison pr = new u5G1_RateDecison(
                g1DecisionIdField.getText(),
                Double.parseDouble(g1PolicyRateField.getText()),
                g1DecisionDatePicker.getValue(),
                g1ReportingCycleCombo.getValue(),
                g1SourceDocRefField.getText(),
                g1StatusField.getText(),
                g1AnalystAssumptionsField.getText()
        );
        rateDecisionList.add(pr);
        g1DataTableView.getItems().add(pr);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G1_RateDecison.bin");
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
        loadRateDecisions();
    }

    private void loadRateDecisions() {
        rateDecisionList.clear();
        File f = new File("U5G1_RateDecison.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G1_RateDecison pr = (u5G1_RateDecison) ois.readObject();
                    rateDecisionList.add(pr);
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
        g1DataTableView.getItems().addAll(rateDecisionList);
    }

    @FXML
    public void handleG1VerifyDecision(ActionEvent actionEvent) {
        loadRateDecisions();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Decision verified against source document: " + g1SourceDocRefField.getText());
        alert.showAndWait();
    }

    @FXML
    public void handleG1ComparePreviousPeriod(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Recorded Policy Decisions: " + rateDecisionList.size());
        alert.showAndWait();
    }

    @FXML
    public void handleG1LinkToRecommendation(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Linked Decision " + g1DecisionIdField.getText() + " to Policy Recommendation.");
        alert.showAndWait();
    }

    @FXML
    public void handleG1ViewAuditTrail(ActionEvent actionEvent) {
        loadRateDecisions();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Rate Decision Records: " + rateDecisionList.size());
        alert.showAndWait();
    }

    // ==================== U5G2 ====================
    @FXML
    public void handleG2ConfirmMeeting(ActionEvent actionEvent) {
        /*U5G2 ConfirmMeeting*/
        /*Error Alert*/
        if (g2MeetingIdField.getText().isEmpty() || g2ReportingCycleCombo.getValue() == null
                || g2MeetingDatePicker.getValue() == null || g2AgendaField.getText().isEmpty()
                || g2ParticipantsField.getText().isEmpty() || g2LinkedDecisionCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all MPC Meeting fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G2_PolicyMettngs mtg = new u5G2_PolicyMettngs(
                g2MeetingIdField.getText(),
                g2MeetingDatePicker.getValue(),
                g2ParticipantsField.getText(),
                g2ReportingCycleCombo.getValue(),
                g2AgendaField.getText(),
                g2LinkedDecisionCombo.getValue(),
                g2NotesField.getText(),
                "Minutes Attached"
        );
        mpcMeetingList.add(mtg);
        g2DataTableView.getItems().add(mtg);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G2_PolicyMettngs.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(mtg);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadMpcMeetings();
    }

    private void loadMpcMeetings() {
        mpcMeetingList.clear();
        File f = new File("U5G2_PolicyMettngs.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G2_PolicyMettngs mtg = (u5G2_PolicyMettngs) ois.readObject();
                    mpcMeetingList.add(mtg);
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
        g2DataTableView.getItems().addAll(mpcMeetingList);
    }

    @FXML
    public void handleG2SubmitMeetingRecord(ActionEvent actionEvent) {
        handleG2ConfirmMeeting(actionEvent);
    }

    @FXML
    public void handleG2AttachMinutes(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Minutes attached to Meeting ID: " + g2MeetingIdField.getText());
        alert.showAndWait();
    }

    @FXML
    public void handleG2ViewAuditTrail(ActionEvent actionEvent) {
        loadMpcMeetings();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total MPC Meeting Records: " + mpcMeetingList.size());
        alert.showAndWait();
    }

    // ==================== U5G3 ====================
    @FXML
    public void handleG3LinkAnalysis(ActionEvent actionEvent) {
        /*U5G3 SubmitMoneySupply*/
        /*Error Alert*/
        if (g3StatIdField.getText().isEmpty() || g3PeriodCombo.getValue() == null
                || g3BroadMoneyField.getText().isEmpty() || g3ReserveMoneyField.getText().isEmpty()
                || g3UnitCombo.getValue() == null || g3SourceRefField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Money Supply fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G3_MoneySupply ms = new u5G3_MoneySupply(
                g3StatIdField.getText(),
                g3PeriodCombo.getValue(),
                Double.parseDouble(g3BroadMoneyField.getText()),
                Double.parseDouble(g3ReserveMoneyField.getText()),
                g3UnitCombo.getValue(),
                g3SourceRefField.getText(),
                g3AssumptionsField.getText()
        );
        moneySupplyList.add(ms);
        g3DataTableView.getItems().add(ms);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G3_MoneySupply.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(ms);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadMoneySupplyStats();
    }

    private void loadMoneySupplyStats() {
        moneySupplyList.clear();
        File f = new File("U5G3_MoneySupply.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G3_MoneySupply ms = (u5G3_MoneySupply) ois.readObject();
                    moneySupplyList.add(ms);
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
        g3DataTableView.getItems().addAll(moneySupplyList);
    }

    @FXML
    public void handleG3CheckDuplicatePeriod(ActionEvent actionEvent) {
        loadMoneySupplyStats();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Checked period: " + g3PeriodCombo.getValue() + " (Total records: " + moneySupplyList.size() + ")");
        alert.showAndWait();
    }

    @FXML
    public void handleG3ComparePrevious(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Broad Money: " + g3BroadMoneyField.getText() + ", Reserve Money: " + g3ReserveMoneyField.getText());
        alert.showAndWait();
    }

    @FXML
    public void handleG3ViewAuditTrail(ActionEvent actionEvent) {
        loadMoneySupplyStats();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Money Supply Records: " + moneySupplyList.size());
        alert.showAndWait();
    }

    // ==================== U5G4 ====================
    @FXML
    public void handleG4SubmitObservation(ActionEvent actionEvent) {
        /*U5G4 SubmitObservation*/
        /*Error Alert*/
        if (g4IndicatorIdField.getText().isEmpty() || g4IndicatorNameCombo.getValue() == null
                || g4PeriodCombo.getValue() == null || g4ValueField.getText().isEmpty()
                || g4UnitField.getText().isEmpty() || g4SourceRefField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Inflation Observation fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G4_Inflation inf = new u5G4_Inflation(
                g4IndicatorIdField.getText(),
                g4IndicatorNameCombo.getValue(),
                g4PeriodCombo.getValue(),
                Double.parseDouble(g4ValueField.getText()),
                g4UnitField.getText(),
                g4SourceRefField.getText(),
                g4AssumptionsField.getText()
        );
        inflationList.add(inf);
        g4DataTableView.getItems().add(inf);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G4_Inflation.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(inf);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadInflationObservations();
    }

    private void loadInflationObservations() {
        inflationList.clear();
        File f = new File("U5G4_Inflation.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G4_Inflation inf = (u5G4_Inflation) ois.readObject();
                    inflationList.add(inf);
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
        g4DataTableView.getItems().addAll(inflationList);
    }

    @FXML
    public void handleG4ComparePrevious(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Inflation Value (" + g4PeriodCombo.getValue() + "): " + g4ValueField.getText());
        alert.showAndWait();
    }

    @FXML
    public void handleG4LinkRecommendation(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Linked Inflation ID " + g4IndicatorIdField.getText() + " to Recommendation.");
        alert.showAndWait();
    }

    @FXML
    public void handleG4ViewAuditTrail(ActionEvent actionEvent) {
        loadInflationObservations();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Inflation Observation Records: " + inflationList.size());
        alert.showAndWait();
    }

    // ==================== U5G5 ====================
    @FXML
    public void handleG5NewEntry(ActionEvent actionEvent) {
        g5InstrumentIdField.clear();
        g5InstrumentNameField.clear();
        g5ParametersField.clear();
        g5EffectivePeriodField.clear();
        g5SourceDocRefField.clear();
    }

    @FXML
    public void handleG5SubmitInstrument(ActionEvent actionEvent) {
        /*U5G5 SubmitInstrument*/
        /*Error Alert*/
        if (g5InstrumentIdField.getText().isEmpty() || g5ReportingCycleCombo.getValue() == null
                || g5InstrumentNameField.getText().isEmpty() || g5ParametersField.getText().isEmpty()
                || g5EffectivePeriodField.getText().isEmpty() || g5SourceDocRefField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Monetary Instrument fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G5_Instruments ins = new u5G5_Instruments(
                g5InstrumentIdField.getText(),
                g5ReportingCycleCombo.getValue(),
                g5InstrumentNameField.getText(),
                g5ParametersField.getText(),
                g5EffectivePeriodField.getText(),
                g5SourceDocRefField.getText(),
                "Submitted"
        );
        instrumentList.add(ins);
        g5DataTableView.getItems().add(ins);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G5_Instruments.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(ins);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadMonetaryInstruments();
    }

    private void loadMonetaryInstruments() {
        instrumentList.clear();
        File f = new File("U5G5_Instruments.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G5_Instruments ins = (u5G5_Instruments) ois.readObject();
                    instrumentList.add(ins);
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
        g5DataTableView.getItems().addAll(instrumentList);
    }

    @FXML
    public void handleG5ConfirmInstrument(ActionEvent actionEvent) {
        handleG5SubmitInstrument(actionEvent);
    }

    @FXML
    public void handleG5ViewAuditTrail(ActionEvent actionEvent) {
        loadMonetaryInstruments();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Monetary Instrument Records: " + instrumentList.size());
        alert.showAndWait();
    }

    // ==================== U5G6 ====================
    @FXML
    public void handleG6RunComparison(ActionEvent actionEvent) {
        /*U5G6 RunComparison*/
        /*Error Alert*/
        if (g6IndicatorTypeCombo.getValue() == null || g6Period1Combo.getValue() == null
                || g6Period2Combo.getValue() == null || g6DifferenceField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Comparison fields!");
            alert.showAndWait();
            return;
        }

        double diff = Double.parseDouble(g6DifferenceField.getText());
        String flag = "Within Band";
        if (diff > 2.0 || diff < -2.0) {
            flag = "Outlier Detected";
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G6_Comparison tc = new u5G6_Comparison(
                g6IndicatorTypeCombo.getValue(),
                g6Period1Combo.getValue(),
                g6Period2Combo.getValue(),
                0.0,
                diff,
                diff,
                flag,
                g6AnalystNoteField.getText()
        );
        trendComparisonList.add(tc);
        g6DataTableView.getItems().add(tc);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G6_Comparison.bin");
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
        loadTrendComparisons();
    }

    private void loadTrendComparisons() {
        trendComparisonList.clear();
        File f = new File("U5G6_Comparison.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G6_Comparison tc = (u5G6_Comparison) ois.readObject();
                    trendComparisonList.add(tc);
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
        g6DataTableView.getItems().addAll(trendComparisonList);
    }

    @FXML
    public void handleG6SaveSnapshot(ActionEvent actionEvent) {
        handleG6RunComparison(actionEvent);
    }

    @FXML
    public void handleG6LinkToRecommendation(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Trend snapshot linked to Policy Recommendation.");
        alert.showAndWait();
    }

    @FXML
    public void handleG6ViewAuditTrail(ActionEvent actionEvent) {
        loadTrendComparisons();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Trend Comparison Records: " + trendComparisonList.size());
        alert.showAndWait();
    }

    // ==================== U5G7 ====================
    @FXML
    public void handleG7GenerateDraft(ActionEvent actionEvent) {
        /*U5G7 GenerateDraft*/
        /*Error Alert*/
        if (g7ReportIdField.getText().isEmpty() || g7ReportingPeriodCombo.getValue() == null
                || g7LinkedDecisionCombo.getValue() == null || g7LinkedMeetingCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Analysis Report fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G7_PolicyAnalysis rep = new u5G7_PolicyAnalysis(
                g7ReportIdField.getText(),
                g7ReportingPeriodCombo.getValue(),
                g7LinkedDecisionCombo.getValue(),
                g7LinkedMeetingCombo.getValue(),
                g7AssumptionsField.getText(),
                g7InterpretationField.getText(),
                "Draft"
        );
        analysisReportList.add(rep);
        g7DataTableView.getItems().add(rep);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G7_PolicyAnalysis.bin");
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
        loadAnalysisReports();
    }

    @FXML
    public void handleG7FinalizeAndSubmit(ActionEvent actionEvent) {
        /*U5G7 FinalizeAndSubmit*/
        /*Error Alert*/
        if (g7ReportIdField.getText().isEmpty() || g7ReportingPeriodCombo.getValue() == null
                || g7LinkedDecisionCombo.getValue() == null || g7LinkedMeetingCombo.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Analysis Report fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G7_PolicyAnalysis rep = new u5G7_PolicyAnalysis(
                g7ReportIdField.getText(),
                g7ReportingPeriodCombo.getValue(),
                g7LinkedDecisionCombo.getValue(),
                g7LinkedMeetingCombo.getValue(),
                g7AssumptionsField.getText(),
                g7InterpretationField.getText(),
                "Finalized & Submitted"
        );
        analysisReportList.add(rep);
        g7DataTableView.getItems().add(rep);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G7_PolicyAnalysis.bin");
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
        loadAnalysisReports();
    }

    private void loadAnalysisReports() {
        analysisReportList.clear();
        File f = new File("U5G7_PolicyAnalysis.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G7_PolicyAnalysis rep = (u5G7_PolicyAnalysis) ois.readObject();
                    analysisReportList.add(rep);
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
        g7DataTableView.getItems().addAll(analysisReportList);
    }

    @FXML
    public void handleG7LinkRecommendation(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Report " + g7ReportIdField.getText() + " linked to Recommendation.");
        alert.showAndWait();
    }

    @FXML
    public void handleG7ViewAuditTrail(ActionEvent actionEvent) {
        loadAnalysisReports();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Analysis Reports: " + analysisReportList.size());
        alert.showAndWait();
    }

    // ==================== U5G8 ====================
    @FXML
    public void handleG8SubmitRecommendation(ActionEvent actionEvent) {
        /*U5G8 SubmitRecommendation*/
        /*Error Alert*/
        if (g8RecommendationIdField.getText().isEmpty() || g8AnalysisReportCombo.getValue() == null
                || g8RecipientCombo.getValue() == null || g8PreparedDatePicker.getValue() == null
                || g8RecommendationTextField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Policy Recommendation fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        if (g8RecommendationIdField.getText().isEmpty() || g8AnalysisReportCombo.getValue() == null
                || g8RecipientCombo.getValue() == null || g8PreparedDatePicker.getValue() == null
                || g8RecommendationTextField.getText().isEmpty() || g8ExpectedImpactField.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all Policy Recommendation fields!");
            alert.showAndWait();
            return;
        }

        /*Adding items to ArrayList and showing it through TableView*/
        u5G8_Recommendations rec = new u5G8_Recommendations(
                g8RecommendationIdField.getText(),
                g8PreparedDatePicker.getValue(),
                g8AnalysisReportCombo.getValue(),
                g8RecipientCombo.getValue(),
                g8RecommendationTextField.getText(),
                g8ExpectedImpactField.getText(),
                "Pending ED Review",
                "Pending DG Review",
                "Pending Gov Decision"
        );
        recommendationList.add(rec);
        g8DataTableView.getItems().add(rec);

        /* .bin files creation */
        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G8_Recommendations.bin");
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(rec);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadPolicyRecommendations();
    }

    private void loadPolicyRecommendations() {
        recommendationList.clear();
        File f = new File("U5G8_Recommendations.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    u5G8_Recommendations rec = (u5G8_Recommendations) ois.readObject();
                    recommendationList.add(rec);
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
        g8DataTableView.getItems().addAll(recommendationList);
    }

    @FXML
    public void handleG8TrackRoute(ActionEvent actionEvent) {
        loadPolicyRecommendations();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Routing Status: Submitted to " + g8RecipientCombo.getValue());
        alert.showAndWait();
    }

    @FXML
    public void handleG8ViewAuditTrail(ActionEvent actionEvent) {
        loadPolicyRecommendations();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText("Total Policy Recommendations: " + recommendationList.size());
        alert.showAndWait();
    }

    // ==================== Sign Out ====================
    @FXML
    public void handleSignOutButton(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}