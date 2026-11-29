package com.example.simulatingoperationsofbangladeshbank.arnob;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import javax.print.DocFlavor;
import java.time.LocalDate;
import java.util.ArrayList;

public class ForeignExchangeOfficerControllerVIew {
    @javafx.fxml.FXML
    private ComboBox<String> transictionTypeCMB;
    @javafx.fxml.FXML
    private TableColumn<U7G3_FOREIGN_RESERVE_LEDGER, LocalDate> asofdateTableview;
    @javafx.fxml.FXML
    private TableColumn<U7G4_FX_PURCHASES_AWAITING_CONFIRMATION , String> purchasestatustv;
    @javafx.fxml.FXML
    private TableColumn<U7G8_FX_ACTIVITY_REPORTS, Integer> reportIDTV;
    @javafx.fxml.FXML
    private TabPane tabpane;
    @javafx.fxml.FXML
    private TableColumn<U7G6_RESERVE_MOVEMENT_MONITOR, String> txnidTV;
    @javafx.fxml.FXML
    private TextField sellrateTF;
    @javafx.fxml.FXML
    private ComboBox<String> reporttypeCMB;
    @javafx.fxml.FXML
    private TextField fxratecurrencyCodeTF;
    @javafx.fxml.FXML
    private TableColumn<U7G5_FX_SALES_AWAITING_CONFIRMATION, Float> amounttv1;
    @javafx.fxml.FXML
    private TableColumn<U7G1_Daily_FX_Rate_Register, String> fxratecurrencytableview;
    @javafx.fxml.FXML
    private TextField amountTF3;
    @javafx.fxml.FXML
    private TextField monitorcurrencycodeTF;
    @javafx.fxml.FXML
    private TableColumn<U7G5_FX_SALES_AWAITING_CONFIRMATION, String> sellscurrencyTableview;
    @javafx.fxml.FXML
    private TableColumn<U7G5_FX_SALES_AWAITING_CONFIRMATION,String> sellstatustv;
    @javafx.fxml.FXML
    private Tab reportTP;
    @javafx.fxml.FXML
    private TextField purchaseIDTF;
    @javafx.fxml.FXML
    private TextField ReserveBalenceTF;
    @javafx.fxml.FXML
    private Tab managefxrateTP;
    @javafx.fxml.FXML
    private TableColumn<U7G5_FX_SALES_AWAITING_CONFIRMATION, Float> sellratetableview;
    @javafx.fxml.FXML
    private Tab fcinstructionTP;
    @javafx.fxml.FXML
    private TableColumn<U7G6_RESERVE_MOVEMENT_MONITOR, Float> amounttv11;
    @javafx.fxml.FXML
    private TextField buyrateTF;
    @javafx.fxml.FXML
    private TableColumn<U7G7_AUTHORIZED_DEALER_REGISTER, String> dealercodeTV;
    @javafx.fxml.FXML
    private TableColumn< U7G6_RESERVE_MOVEMENT_MONITOR, String> Typetv;
    @javafx.fxml.FXML
    private TableColumn<U7G2_FX_TRANSACTION_INSTRUCTIONS, String> InstructionIDTableview;
    @javafx.fxml.FXML
    private Label currencycodeTF;
    @javafx.fxml.FXML
    private DatePicker FromdateDP;
    @javafx.fxml.FXML
    private TableColumn<U7G7_AUTHORIZED_DEALER_REGISTER, String> statustv;
    @javafx.fxml.FXML
    private DatePicker InstructionDateDP;
    @javafx.fxml.FXML
    private DatePicker fromdateDP;
    @javafx.fxml.FXML
    private TextField AmountTF2;
    @javafx.fxml.FXML
    private TextField AmountTF1;
    @javafx.fxml.FXML
    private Tab reservemotinorTP;
    @javafx.fxml.FXML
    private DatePicker effectiveDateDP;
    @javafx.fxml.FXML
    private TableColumn<U7G6_RESERVE_MOVEMENT_MONITOR, LocalDate> date;
    @javafx.fxml.FXML
    private Label currencycodeTF111;
    @javafx.fxml.FXML
    private Tab purchaseTP;
    @javafx.fxml.FXML
    private TableColumn<U8G3_PAYMENTS_AWAITING_VERIFICATION, String> reverseCurrencyTableview;
    @javafx.fxml.FXML
    private TableView<U7G2_FX_TRANSACTION_INSTRUCTIONS> tableview2;
    @javafx.fxml.FXML
    private TableView<U7G1_Daily_FX_Rate_Register> tableview1;
    @javafx.fxml.FXML
    private TextField dealercodeTF;
    @javafx.fxml.FXML
    private TableColumn<U7G7_AUTHORIZED_DEALER_REGISTER,String> dealerNameTV;
    @javafx.fxml.FXML
    private TableColumn<U7G8_FX_ACTIVITY_REPORTS, LocalDate> PeriodTV;
    @javafx.fxml.FXML
    private TableColumn<U7G2_FX_TRANSACTION_INSTRUCTIONS, DocFlavor.STRING> typTableview;
    @javafx.fxml.FXML
    private DatePicker AsofDateDP;
    @javafx.fxml.FXML
    private Tab salesTP;
    @javafx.fxml.FXML
    private TableColumn<U7G1_Daily_FX_Rate_Register, String> buyrateTableview;
    @javafx.fxml.FXML
    private TableColumn<U7G8_FX_ACTIVITY_REPORTS, DocFlavor.STRING> GenerationONTV;
    @javafx.fxml.FXML
    private TextField reserveCurrencycodeTF;
    @javafx.fxml.FXML
    private TableColumn<U7G4_FX_PURCHASES_AWAITING_CONFIRMATION, String> purchasecurrencyTableview;
    @javafx.fxml.FXML
    private TableView<U7G6_RESERVE_MOVEMENT_MONITOR> tableview6;
    @javafx.fxml.FXML
    private TableView<U7G5_FX_SALES_AWAITING_CONFIRMATION> tableview5;
    @javafx.fxml.FXML
    private TableView<U7G4_FX_PURCHASES_AWAITING_CONFIRMATION> tableview4;
    @javafx.fxml.FXML
    private TableView<U7G3_FOREIGN_RESERVE_LEDGER> tableview3;
    @javafx.fxml.FXML
    private TextField saleIdTf;
    @javafx.fxml.FXML
    private TableView<U7G8_FX_ACTIVITY_REPORTS> tableview8;
    @javafx.fxml.FXML
    private TableView<U7G7_AUTHORIZED_DEALER_REGISTER> tableview7;
    @javafx.fxml.FXML
    private TextField fxinstructionCurrencyCodeTF;
    @javafx.fxml.FXML
    private ComboBox<String> StatusCMB1;
    @javafx.fxml.FXML
    private Label currencycodeTF11;
    @javafx.fxml.FXML
    private Label currencycodeTF1;
    @javafx.fxml.FXML
    private TableColumn<U7G4_FX_PURCHASES_AWAITING_CONFIRMATION, Float> amounttv;
    @javafx.fxml.FXML
    private Label currencycodeTF2;
    @javafx.fxml.FXML
    private DatePicker reportTodateDP;
    @javafx.fxml.FXML
    private TableColumn<U7G6_RESERVE_MOVEMENT_MONITOR, Float> balenceTv;
    @javafx.fxml.FXML
    private TableColumn<U7G2_FX_TRANSACTION_INSTRUCTIONS, String> fcinstructioncurrencyTableview;
    @javafx.fxml.FXML
    private ComboBox<String> StatusCMB11;
    @javafx.fxml.FXML
    private ComboBox<String> StatusCMB;
    @javafx.fxml.FXML
    private TableColumn<U7G6_RESERVE_MOVEMENT_MONITOR, String> monitorcurrencyTableview;
    @javafx.fxml.FXML
    private Tab authorisedealerTP;
    @javafx.fxml.FXML
    private TableColumn<U7G3_FOREIGN_RESERVE_LEDGER, Float> ReservebalenceTableview;
    @javafx.fxml.FXML
    private TableColumn<U7G1_Daily_FX_Rate_Register, LocalDate> effectivedatetableview;
    @javafx.fxml.FXML
    private TableColumn<U7G2_FX_TRANSACTION_INSTRUCTIONS, Float > amountTableview;
    @javafx.fxml.FXML
    private TextField dealerNameTF;
    @javafx.fxml.FXML
    private Tab reserveleaderTP;
    @javafx.fxml.FXML
    private TextField purchasecurrencycodeTf;
    @javafx.fxml.FXML
    private TextField sellscurrencycodeTF;
    @javafx.fxml.FXML
    private DatePicker monitorTodateDP;
    @javafx.fxml.FXML
    private TableColumn<U7G8_FX_ACTIVITY_REPORTS, String> reporttypeTV;
    @javafx.fxml.FXML
    private TableColumn<U7G2_FX_TRANSACTION_INSTRUCTIONS, LocalDate> instrumentdateTableview;
    @javafx.fxml.FXML
    private TableColumn< U7G5_FX_SALES_AWAITING_CONFIRMATION, String> sellIDtableview1;
    @javafx.fxml.FXML
    private TableColumn<U7G4_FX_PURCHASES_AWAITING_CONFIRMATION, String> purchaseiDtableview;

    private ArrayList<U7G1_Daily_FX_Rate_Register> ratelist = new ArrayList<>();
    private ArrayList<U7G2_FX_TRANSACTION_INSTRUCTIONS> instructionlist = new ArrayList<>();
    private ArrayList<U7G3_FOREIGN_RESERVE_LEDGER> ledgerlist = new ArrayList<>();
    private ArrayList<U7G4_FX_PURCHASES_AWAITING_CONFIRMATION> purchaselist = new ArrayList<>();
    private ArrayList<U7G5_FX_SALES_AWAITING_CONFIRMATION> selelist = new ArrayList<>();
    private ArrayList<U7G6_RESERVE_MOVEMENT_MONITOR> monitorlist = new ArrayList<>();
    private ArrayList<U7G7_AUTHORIZED_DEALER_REGISTER> dealerlist = new ArrayList<>();
    private ArrayList<U7G8_FX_ACTIVITY_REPORTS> reportlist = new ArrayList<>();

    public void initialize() {

        transictionTypeCMB.getItems().addAll("Purchase", "Sale");
        StatusCMB.getItems().addAll("Pending", "Confirmed", "Rejected");
        StatusCMB1.getItems().addAll("Pending", "Confirmed", "Rejected");
        StatusCMB11.getItems().addAll("Pending", "Confirmed", "Rejected");
        reporttypeCMB.getItems().addAll("FX Rate Report", "Reserve Report", "Transaction Report", "Dealer Report");


        /* U7G1_Daily_FX_Rate_Register */
        fxratecurrencytableview.setCellValueFactory(new PropertyValueFactory<>("currencyCode"));
        buyrateTableview.setCellValueFactory(new PropertyValueFactory<>("buyRate"));
        effectivedatetableview.setCellValueFactory(new PropertyValueFactory<>("effectiveDate"));


        /* U7G2_FX_TRANSACTION_INSTRUCTIONS */
        InstructionIDTableview.setCellValueFactory(new PropertyValueFactory<>("instructionID"));
        fcinstructioncurrencyTableview.setCellValueFactory(new PropertyValueFactory<>("currencyCode"));
        typTableview.setCellValueFactory(new PropertyValueFactory<>("transactionType"));
        amountTableview.setCellValueFactory(new PropertyValueFactory<>("amount"));
        instrumentdateTableview.setCellValueFactory(new PropertyValueFactory<>("instructionDate"));


        /* U7G3_FOREIGN_RESERVE_LEDGER */
        reverseCurrencyTableview.setCellValueFactory(new PropertyValueFactory<>("currencyCode"));
        ReservebalenceTableview.setCellValueFactory(new PropertyValueFactory<>("reserveBalance"));
        asofdateTableview.setCellValueFactory(new PropertyValueFactory<>("asOfDate"));


        /* U7G4_FX_PURCHASES_AWAITING_CONFIRMATION */
        purchaseiDtableview.setCellValueFactory(new PropertyValueFactory<>("purchaseID"));
        purchasecurrencyTableview.setCellValueFactory(new PropertyValueFactory<>("purchaseCurrencyCode"));
        purchasestatustv.setCellValueFactory(new PropertyValueFactory<>("purchaseStatus"));
        amounttv.setCellValueFactory(new PropertyValueFactory<>("amount"));


        /* U7G5_FX_SALES_AWAITING_CONFIRMATION */
        sellIDtableview1.setCellValueFactory(new PropertyValueFactory<>("saleID"));
        sellscurrencyTableview.setCellValueFactory(new PropertyValueFactory<>("salesCurrencyCode"));
        sellstatustv.setCellValueFactory(new PropertyValueFactory<>("saleStatus"));
        amounttv1.setCellValueFactory(new PropertyValueFactory<>("amount"));
        sellratetableview.setCellValueFactory(new PropertyValueFactory<>("sellRate"));


        /* U7G6_RESERVE_MOVEMENT_MONITOR */
        txnidTV.setCellValueFactory(new PropertyValueFactory<>("transactionID"));
        monitorcurrencyTableview.setCellValueFactory(new PropertyValueFactory<>("currencyCode"));
        Typetv.setCellValueFactory(new PropertyValueFactory<>("movementType"));
        amounttv11.setCellValueFactory(new PropertyValueFactory<>("amount"));
        balenceTv.setCellValueFactory(new PropertyValueFactory<>("balance"));
        date.setCellValueFactory(new PropertyValueFactory<>("date"));


        /* U7G7_AUTHORIZED_DEALER_REGISTER */
        dealercodeTV.setCellValueFactory(new PropertyValueFactory<>("dealerCode"));
        dealerNameTV.setCellValueFactory(new PropertyValueFactory<>("dealerName"));
        statustv.setCellValueFactory(new PropertyValueFactory<>("dealerStatus"));


        /* U7G8_FX_ACTIVITY_REPORTS */
        reportIDTV.setCellValueFactory(new PropertyValueFactory<>("reportID"));
        reporttypeTV.setCellValueFactory(new PropertyValueFactory<>("reportType"));
        PeriodTV.setCellValueFactory(new PropertyValueFactory<>("fromDate"));
        GenerationONTV.setCellValueFactory(new PropertyValueFactory<>("generatedOn"));

    }


    @javafx.fxml.FXML
    public void AddsellOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddDealerOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ExportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddRateOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddpurchaseOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void GenerateReportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddInstructionOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewmovementOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateOA(Event event) {
    }

    @javafx.fxml.FXML
    public void ClearOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void AddRecordOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void Update2OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void UpdateRateOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void Update3OA(ActionEvent actionEvent) {
    }
}
