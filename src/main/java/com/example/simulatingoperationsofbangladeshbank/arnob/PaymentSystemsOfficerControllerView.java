package com.example.simulatingoperationsofbangladeshbank.arnob;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class PaymentSystemsOfficerControllerView {
    @javafx.fxml.FXML
    private TableColumn<U8G6_REJECTED_PAYMENT_QUEUE, LocalDate> date;
    @javafx.fxml.FXML
    private TableColumn<U8G7_SETTLEMENT_MONITOR, String> monitorstatustv;
    @javafx.fxml.FXML
    private TableColumn<U8G2_INTERBANK_PAYMENT_INITIATION, LocalDate> initiateValueDateTV;
    @javafx.fxml.FXML
    private Tab pendingPendingPaymentTP;
    @javafx.fxml.FXML
    private TableView<U8G8_PAYMENT_SYSTEM_REPORTS> reporttableview;
    @javafx.fxml.FXML
    private TableView<U8G1_PAYMENT_PARTICIPANT_REGISTER> participanttableview;
    @javafx.fxml.FXML
    private TableColumn<U8G8_PAYMENT_SYSTEM_REPORTS, String> reportIDTV;
    @javafx.fxml.FXML
    private TableColumn<U8G1_PAYMENT_PARTICIPANT_REGISTER, String> ParticipantTypeTV;
    @javafx.fxml.FXML
    private DatePicker ValidFromDP;
    @javafx.fxml.FXML
    private ComboBox<String> ParticipantTypeCMB;
    @javafx.fxml.FXML
    private TableColumn<U8G3_PAYMENTS_AWAITING_VERIFICATION, String> veriifypaymentIDTV;
    @javafx.fxml.FXML
    private DatePicker settlementdateDP;
    @javafx.fxml.FXML
    private TabPane tabpane;
    @javafx.fxml.FXML
    private TableColumn<U8G1_PAYMENT_PARTICIPANT_REGISTER, String> participantIDTV;
    @javafx.fxml.FXML
    private Tab participantTP;
    @javafx.fxml.FXML
    private TableColumn<U8G8_PAYMENT_SYSTEM_REPORTS, String> PeriodTV;
    @javafx.fxml.FXML
    private ComboBox<String> reporttypeCMB;
    @javafx.fxml.FXML
    private TableView<U8G6_REJECTED_PAYMENT_QUEUE> rejectedtableview;
    @javafx.fxml.FXML
    private TableColumn<U8G7_SETTLEMENT_MONITOR, float> monitorAmountTV;
    @javafx.fxml.FXML
    private TableColumn<U8G8_PAYMENT_SYSTEM_REPORTS, LocalDate> GenerationONTV;
    @javafx.fxml.FXML
    private TableColumn<U8G2_INTERBANK_PAYMENT_INITIATION, String> PaymentTypeTV;
    @javafx.fxml.FXML
    private TableColumn<U8G4_PENDING_PAYMENT_MONITOR, String> pendingstatustv;
    @javafx.fxml.FXML
    private TableColumn<U8G5_SETTLEMENT_CONFIRMATIONS, Float> settlementAmountTV;
    @javafx.fxml.FXML
    private TextField AmountTF;
    @javafx.fxml.FXML
    private TableColumn<U8G2_INTERBANK_PAYMENT_INITIATION, String> initiatestatusTableview;
    @javafx.fxml.FXML
    private TableView<U8G4_PENDING_PAYMENT_MONITOR> pendingtableview;
    @javafx.fxml.FXML
    private TableColumn<U8G5_SETTLEMENT_CONFIRMATIONS, LocalDate> settlementDateTV;
    @javafx.fxml.FXML
    private DatePicker reportfromdateDP;
    @javafx.fxml.FXML
    private Tab RejectedPaymentTP;
    @javafx.fxml.FXML
    private TableView<U8G3_PAYMENTS_AWAITING_VERIFICATION> verifytableview;
    @javafx.fxml.FXML
    private TextField totalamountTF;
    @javafx.fxml.FXML
    private TextField instituteNameTF;
    @javafx.fxml.FXML
    private Tab SettlementTP;
    @javafx.fxml.FXML
    private TableColumn<U8G1_PAYMENT_PARTICIPANT_REGISTER, String> InstitutenameTV;
    @javafx.fxml.FXML
    private TableColumn<U8G1_PAYMENT_PARTICIPANT_REGISTER, String> participantStatusTV;
    @javafx.fxml.FXML
    private TableColumn<U8G6_REJECTED_PAYMENT_QUEUE, String> rejectreasonTV;
    @javafx.fxml.FXML
    private TableColumn<U8G7_SETTLEMENT_MONITOR, String> batchIDTV;
    @javafx.fxml.FXML
    private ComboBox<U8G1_PAYMENT_PARTICIPANT_REGISTER> StausCMB;
    @javafx.fxml.FXML
    private Label currencycodeTF11;
    @javafx.fxml.FXML
    private Tab reportTP;
    @javafx.fxml.FXML
    private Label currencycodeTF1;
    @javafx.fxml.FXML
    private TableColumn<U8G4_PENDING_PAYMENT_MONITOR, Float> amounttv;
    @javafx.fxml.FXML
    private DatePicker reportTodateDP;
    @javafx.fxml.FXML
    private TableColumn<U8G3_PAYMENTS_AWAITING_VERIFICATION, Float> verifyAmountTV;
    @javafx.fxml.FXML
    private TableColumn<U8G8_PAYMENT_SYSTEM_REPORTS, String> currencyTV;
    @javafx.fxml.FXML
    private Tab InitiatePaymentTP;
    @javafx.fxml.FXML
    private TableColumn< U8G1_PAYMENT_PARTICIPANT_REGISTER, String> participantcodeTV;
    @javafx.fxml.FXML
    private TableColumn<U8G3_PAYMENTS_AWAITING_VERIFICATION, LocalDate> verifyValueDateTV;
    @javafx.fxml.FXML
    private TextField paymentIIDTF;
    @javafx.fxml.FXML
    private TableView<U8G5_SETTLEMENT_CONFIRMATIONS> settlementtableview4;
    @javafx.fxml.FXML
    private TableColumn<U8G6_REJECTED_PAYMENT_QUEUE, String> rejectedpaymentIDTV;
    @javafx.fxml.FXML
    private TextField rejectionreasonTF;
    @javafx.fxml.FXML
    private ComboBox<U8G3_PAYMENTS_AWAITING_VERIFICATION> validationCMB;
    @javafx.fxml.FXML
    private TableColumn<U8G2_INTERBANK_PAYMENT_INITIATION, String> initiatepaymentIDTV;
    @javafx.fxml.FXML
    private TableColumn<U8G5_SETTLEMENT_CONFIRMATIONS, String> settlementIDTV;
    @javafx.fxml.FXML
    private TableColumn<U8G6_REJECTED_PAYMENT_QUEUE, Float> rejectedamounttv11;
    @javafx.fxml.FXML
    private TableColumn<U8G4_PENDING_PAYMENT_MONITOR, String> pendingpaymentidTV;
    @javafx.fxml.FXML
    private Tab VerifyPaymentTP;
    @javafx.fxml.FXML
    private TableColumn<U8G2_INTERBANK_PAYMENT_INITIATION, Float> initiateamountTableview;
    @javafx.fxml.FXML
    private DatePicker ValidTODP;
    @javafx.fxml.FXML
    private TableColumn<U8G3_PAYMENTS_AWAITING_VERIFICATION, String> verifyStatusTV;
    @javafx.fxml.FXML
    private TableColumn<U8G4_PENDING_PAYMENT_MONITOR, LocalDate> pendingvaluedateTV;
    @javafx.fxml.FXML
    private Tab SettllementMonitorTP;
    @javafx.fxml.FXML
    private TableView<U8G2_INTERBANK_PAYMENT_INITIATION> initiatetableview;
    @javafx.fxml.FXML
    private DatePicker fromdateDP;
    @javafx.fxml.FXML
    private TableColumn<U8G7_SETTLEMENT_MONITOR, LocalDate> monitorsettlementDateTV;
    @javafx.fxml.FXML
    private ComboBox<String> paymentTypeCMB;
    @javafx.fxml.FXML
    private TableColumn<U8G5_SETTLEMENT_CONFIRMATIONS, String> settlementstatustv1;
    @javafx.fxml.FXML
    private TableView<U8G4_PENDING_PAYMENT_MONITOR> monitortableview;
    @javafx.fxml.FXML
    private DatePicker valueDateDP;
    @javafx.fxml.FXML
    private TextField paymentIDTF;
    @javafx.fxml.FXML
    private TableColumn<U8G8_PAYMENT_SYSTEM_REPORTS, String> reporttypeTV;
    @javafx.fxml.FXML
    private DatePicker TodateDP;
    @javafx.fxml.FXML
    private TextField participantCodeTF;

    private ArrayList<U8G1_PAYMENT_PARTICIPANT_REGISTER> paymentlist= new ArrayList<>();
    private ArrayList<U8G2_INTERBANK_PAYMENT_INITIATION> interbanklist= new ArrayList<>();
    private ArrayList<U8G3_PAYMENTS_AWAITING_VERIFICATION> verifylist= new ArrayList<>();
    private ArrayList<U8G4_PENDING_PAYMENT_MONITOR> pendinglist= new ArrayList<>();
    private ArrayList<U8G5_SETTLEMENT_CONFIRMATIONS> settlementcomfirmlist= new ArrayList<>();
    private ArrayList<U8G6_REJECTED_PAYMENT_QUEUE> rejectionlist= new ArrayList<>();
    private ArrayList<U8G7_SETTLEMENT_MONITOR> settlementMonitorslist= new ArrayList<>();
    private ArrayList<U8G8_PAYMENT_SYSTEM_REPORTS> paymentSystemReportsList= new ArrayList<>();


    @javafx.fxml.FXML
    public void VerifyOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddDealerOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void markasrejectedOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ConfirmOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void addOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ViewpendingOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void GenerateReportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void paymentOA(ActionEvent actionEvent) {
    }
}
