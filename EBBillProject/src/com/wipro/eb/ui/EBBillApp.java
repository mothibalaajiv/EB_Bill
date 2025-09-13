package com.wipro.eb.ui;

import com.wipro.eb.bean.EBConsumerBean;
import com.wipro.eb.service.EBCalculatorService;
import com.wipro.eb.dao.EBDao;
import com.wipro.eb.util.PdfGenerator;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;

public class EBBillApp extends Application {

    private TableView<EBConsumerBean> table;
    private ObservableList<EBConsumerBean> data;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Electricity Bill Calculator");

        // ----- HEADER -----
        Label headerLabel = new Label("Electricity Bill Calculator");
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        headerLabel.setStyle("-fx-text-fill: #2E86C1;");

        VBox titleBox = new VBox(2, headerLabel);
        titleBox.setAlignment(Pos.CENTER);

        // ----- FORM -----
        TextField tfNumber = new TextField();
        tfNumber.setPromptText("Consumer Number");

        TextField tfName = new TextField();
        tfName.setPromptText("Consumer Name");

        TextField tfUnits = new TextField();
        tfUnits.setPromptText("Units Consumed");

        Button btnAdd = new Button("Add Bill");
        btnAdd.setStyle("-fx-background-color: #2E86C1; -fx-text-fill: white; -fx-font-weight: bold;");
        btnAdd.setOnAction(e -> {
            try {
                String number = tfNumber.getText();
                String name = tfName.getText();
                int units = Integer.parseInt(tfUnits.getText());

                EBConsumerBean bean = new EBConsumerBean(number, name, units);
                EBCalculatorService service = new EBCalculatorService();
                double total = service.calculateBill(bean);
                bean.setTotalAmount(total);

                EBDao dao = new EBDao();
                dao.saveBill(bean);

                refreshTable();
                tfNumber.clear();
                tfName.clear();
                tfUnits.clear();
            } catch (Exception ex) {
                showAlert("Error", ex.getMessage());
            }
        });

        HBox form = new HBox(10, tfNumber, tfName, tfUnits, btnAdd);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(10));

        // ----- TABLE -----
        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(500);

        table.setStyle("-fx-border-color: #2E86C1; -fx-border-width: 2; -fx-font-size: 14px;");

        TableColumn<EBConsumerBean, String> colNum = new TableColumn<>("Consumer Number");
        colNum.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getConsumerNumber()));

        TableColumn<EBConsumerBean, String> colName = new TableColumn<>("Name");
        colName.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));

        TableColumn<EBConsumerBean, Number> colUnits = new TableColumn<>("Units");
        colUnits.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getUnitsConsumed()));

        TableColumn<EBConsumerBean, Number> colTotal = new TableColumn<>("Total Bill");
        colTotal.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().getTotalAmount()));

        // ✅ Download Bill column
        TableColumn<EBConsumerBean, Void> colDownload = new TableColumn<>("Download Bill");
        colDownload.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("Download");

            {
                btn.setStyle("-fx-background-color: #28B463; -fx-text-fill: white; -fx-font-weight: bold;");
                btn.setOnAction(e -> {
                    EBConsumerBean bean = getTableView().getItems().get(getIndex());
                    try {
                        String fileName = "Bill_" + bean.getConsumerNumber() + ".pdf";
                        PdfGenerator.generateBill(bean, fileName);
                        showAlert("Success", "Bill downloaded: " + fileName);
                    } catch (Exception ex) {
                        showAlert("Error", "Failed to generate bill: " + ex.getMessage());
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        });

        table.getColumns().addAll(colNum, colName, colUnits, colTotal, colDownload);

        refreshTable();

        // ----- ROOT LAYOUT -----
        VBox root = new VBox(15, titleBox, form, table);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void refreshTable() {
        EBDao dao = new EBDao();
        List<EBConsumerBean> list = dao.getAllBills();

        if (data == null) {
            data = FXCollections.observableArrayList(list);
            table.setItems(data);
        } else {
            data.setAll(list);
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
