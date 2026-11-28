package com.example.simulatingoperationsofbangladeshbank.towfiqur;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.FileOutputStream;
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
    ArrayList<Object> g1List = new ArrayList<>();
    ArrayList<Object> g2List = new ArrayList<>();
    ArrayList<Object> g3List = new ArrayList<>();
    ArrayList<Object> g4List = new ArrayList<>();
    ArrayList<Object> g5List = new ArrayList<>();
    ArrayList<Object> g6List = new ArrayList<>();
    ArrayList<Object> g7List = new ArrayList<>();
    ArrayList<Object> g8List = new ArrayList<>();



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
            g1ColCycleId.setCellValueFactory(new PropertyValueFactory<>("reportingCycleId"));
            g1ColPolicyRate.setCellValueFactory(new PropertyValueFactory<>("policyRate"));
            g1ColDecisionDate.setCellValueFactory(new PropertyValueFactory<>("decisionDate"));
            g1ColStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

            // U5G2: MPC Meeting TableColumns
            g2ColMeetingId.setCellValueFactory(new PropertyValueFactory<>("meetingId"));
            g2ColMeetingDate.setCellValueFactory(new PropertyValueFactory<>("meetingDate"));
            g2ColAgenda.setCellValueFactory(new PropertyValueFactory<>("agenda"));
            g2ColParticipants.setCellValueFactory(new PropertyValueFactory<>("participants"));
            g2ColLinkedDecision.setCellValueFactory(new PropertyValueFactory<>("linkedDecisionId"));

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
            g6ColMetric.setCellValueFactory(new PropertyValueFactory<>("metric"));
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
            g8ColEdReview.setCellValueFactory(new PropertyValueFactory<>("edReviewStatus"));
            g8ColDgReview.setCellValueFactory(new PropertyValueFactory<>("dgReviewStatus"));
            g8ColGovDecision.setCellValueFactory(new PropertyValueFactory<>("govDecisionStatus"));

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
        u5G1_RateDecision pr = new u5G1_RateDecision(
                g1DecisionIdField.getText(),
                g1ReportingCycleCombo.getValue(),
                Double.parseDouble(g1PolicyRateField.getText()),
                g1DecisionDatePicker.getValue(),
                g1SourceDocRefField.getText(),
                g1AnalystAssumptionsField.getText(),
                g1StatusField.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G1_PolicyRateDecision.bin");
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
        File f = new File("U5G1_PolicyRateDecision.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object pr = ois.readObject();
                    rateDecisionList.add(pr);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Decision verified against source document: " + g1SourceDocRefField.getText());
        a.showAndWait();
    }

    @FXML
    public void handleG1ComparePreviousPeriod(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Recorded Policy Decisions: " + rateDecisionList.size());
        a.showAndWait();
    }

    @FXML
    public void handleG1LinkToRecommendation(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Linked Decision " + g1DecisionIdField.getText() + " to Policy Recommendation.");
        a.showAndWait();
    }

    @FXML
    public void handleG1ViewAuditTrail(ActionEvent actionEvent) {
        loadRateDecisions();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Rate Decision Records: " + rateDecisionList.size());
        a.showAndWait();
    }

    // ==================== U5G2 ====================
    @FXML
    public void handleG2ConfirmMeeting(ActionEvent actionEvent) {
        u5G2_MPCMeeting mtg = new u5G2_MPCMeeting(
                g2MeetingIdField.getText(),
                g2ReportingCycleCombo.getValue(),
                g2MeetingDatePicker.getValue(),
                g2AgendaField.getText(),
                g2ParticipantsField.getText(),
                g2LinkedDecisionCombo.getValue(),
                g2NotesField.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G2_MPCMeeting.bin");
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
        File f = new File("U5G2_MPCMeeting.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object mtg = ois.readObject();
                    mpcMeetingList.add(mtg);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Minutes attached to Meeting ID: " + g2MeetingIdField.getText());
        a.showAndWait();
    }

    @FXML
    public void handleG2ViewAuditTrail(ActionEvent actionEvent) {
        loadMpcMeetings();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total MPC Meeting Records: " + mpcMeetingList.size());
        a.showAndWait();
    }

    // ==================== U5G3 ====================
    @FXML
    public void handleG3LinkAnalysis(ActionEvent actionEvent) {
        u5G3_MoneySupplyStats ms = new u5G3_MoneySupplyStats(
                g3StatIdField.getText(),
                g3PeriodCombo.getValue(),
                Double.parseDouble(g3BroadMoneyField.getText()),
                Double.parseDouble(g3ReserveMoneyField.getText()),
                g3UnitCombo.getValue(),
                g3SourceRefField.getText(),
                g3AssumptionsField.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G3_MoneySupplyStats.bin");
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
        File f = new File("U5G3_MoneySupplyStats.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object ms = ois.readObject();
                    moneySupplyList.add(ms);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Checked period: " + g3PeriodCombo.getValue() + " (Total records: " + moneySupplyList.size() + ")");
        a.showAndWait();
    }

    @FXML
    public void handleG3ComparePrevious(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Broad Money: " + g3BroadMoneyField.getText() + ", Reserve Money: " + g3ReserveMoneyField.getText());
        a.showAndWait();
    }

    @FXML
    public void handleG3ViewAuditTrail(ActionEvent actionEvent) {
        loadMoneySupplyStats();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Money Supply Records: " + moneySupplyList.size());
        a.showAndWait();
    }

    // ==================== U5G4 ====================
    @FXML
    public void handleG4SubmitObservation(ActionEvent actionEvent) {
        u5G4_InflationObservation inf = new u5G4_InflationObservation(
                g4IndicatorIdField.getText(),
                g4IndicatorNameCombo.getValue(),
                g4PeriodCombo.getValue(),
                Double.parseDouble(g4ValueField.getText()),
                g4UnitField.getText(),
                g4SourceRefField.getText(),
                g4AssumptionsField.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G4_InflationObservation.bin");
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
        File f = new File("U5G4_InflationObservation.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object inf = ois.readObject();
                    inflationList.add(inf);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Inflation Value (" + g4PeriodCombo.getValue() + "): " + g4ValueField.getText());
        a.showAndWait();
    }

    @FXML
    public void handleG4LinkRecommendation(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Linked Inflation ID " + g4IndicatorIdField.getText() + " to Recommendation.");
        a.showAndWait();
    }

    @FXML
    public void handleG4ViewAuditTrail(ActionEvent actionEvent) {
        loadInflationObservations();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Inflation Observation Records: " + inflationList.size());
        a.showAndWait();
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
        u5G5_MonetaryInstrument ins = new u5G5_MonetaryInstrument(
                g5InstrumentIdField.getText(),
                g5ReportingCycleCombo.getValue(),
                g5InstrumentNameField.getText(),
                g5ParametersField.getText(),
                g5EffectivePeriodField.getText(),
                g5SourceDocRefField.getText(),
                "Submitted"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G5_MonetaryInstrument.bin");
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
        File f = new File("U5G5_MonetaryInstrument.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object ins = ois.readObject();
                    instrumentList.add(ins);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Monetary Instrument Records: " + instrumentList.size());
        a.showAndWait();
    }

    // ==================== U5G6 ====================
    @FXML
    public void handleG6RunComparison(ActionEvent actionEvent) {
        double diff = 0.0;
        if (g6DifferenceField.getText() != null && !g6DifferenceField.getText().isBlank()) {
            diff = Double.parseDouble(g6DifferenceField.getText());
        }
        String flag = "Normal";
        if (diff > 2.0 || diff < -2.0) {
            flag = "Outlier";
        }

        u5G6_TrendComparison tc = new u5G6_TrendComparison(
                g6IndicatorTypeCombo.getValue(),
                g6Period1Combo.getValue(),
                g6Period2Combo.getValue(),
                diff,
                flag,
                g6AnalystNoteField.getText()
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G6_TrendComparison.bin");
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
        File f = new File("U5G6_TrendComparison.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object tc = ois.readObject();
                    trendComparisonList.add(tc);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Trend snapshot linked to Policy Recommendation.");
        a.showAndWait();
    }

    @FXML
    public void handleG6ViewAuditTrail(ActionEvent actionEvent) {
        loadTrendComparisons();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Trend Comparison Records: " + trendComparisonList.size());
        a.showAndWait();
    }

    // ==================== U5G7 ====================
    @FXML
    public void handleG7GenerateDraft(ActionEvent actionEvent) {
        u5G7_MonetaryAnalysisReport rep = new u5G7_MonetaryAnalysisReport(
                g7ReportIdField.getText(),
                g7ReportingPeriodCombo.getValue(),
                g7LinkedDecisionCombo.getValue(),
                g7LinkedMeetingCombo.getValue(),
                g7AssumptionsField.getText(),
                g7InterpretationField.getText(),
                "Draft"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G7_MonetaryAnalysisReport.bin");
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
        u5G7_MonetaryAnalysisReport rep = new u5G7_MonetaryAnalysisReport(
                g7ReportIdField.getText(),
                g7ReportingPeriodCombo.getValue(),
                g7LinkedDecisionCombo.getValue(),
                g7LinkedMeetingCombo.getValue(),
                g7AssumptionsField.getText(),
                g7InterpretationField.getText(),
                "Finalized & Submitted"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G7_MonetaryAnalysisReport.bin");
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
        File f = new File("U5G7_MonetaryAnalysisReport.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object rep = ois.readObject();
                    analysisReportList.add(rep);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Report " + g7ReportIdField.getText() + " linked to Recommendation.");
        a.showAndWait();
    }

    @FXML
    public void handleG7ViewAuditTrail(ActionEvent actionEvent) {
        loadAnalysisReports();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Analysis Reports: " + analysisReportList.size());
        a.showAndWait();
    }

    // ==================== U5G8 ====================
    @FXML
    public void handleG8SubmitRecommendation(ActionEvent actionEvent) {
        u5G8_PolicyRecommendation rec = new u5G8_PolicyRecommendation(
                g8RecommendationIdField.getText(),
                g8AnalysisReportCombo.getValue(),
                g8RecipientCombo.getValue(),
                g8PreparedDatePicker.getValue(),
                g8RecommendationTextField.getText(),
                g8ExpectedImpactField.getText(),
                "Pending ED Review",
                "Pending DG Review",
                "Pending Gov Decision"
        );

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            f = new File("U5G8_PolicyRecommendation.bin");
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
        File f = new File("U5G8_PolicyRecommendation.bin");
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            if (f.exists()) {
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while (true) {
                    Object rec = ois.readObject();
                    recommendationList.add(rec);
                }
            }
        } catch (Exception e) {
            // Reached end of file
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
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Routing Status: Submitted to " + g8RecipientCombo.getValue());
        a.showAndWait();
    }

    @FXML
    public void handleG8ViewAuditTrail(ActionEvent actionEvent) {
        loadPolicyRecommendations();
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Total Policy Recommendations: " + recommendationList.size());
        a.showAndWait();
    }

    // ==================== Sign Out ====================
    @FXML
    public void handleSignOutButton(ActionEvent actionEvent) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText("Signed out successfully.");
        a.showAndWait();
    }
}