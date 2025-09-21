package com.capstone.cmis;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class MainController {
    @FXML
    private VBox container;

    @FXML
    public AnchorPane main;

    @FXML
    public void initialize(){
        container.prefWidthProperty().bind(main.widthProperty().multiply(0.2));
        container.prefHeightProperty().bind(main.heightProperty());
    }


//    @FXML
//    public CategoryAxis xAxis;
//    @FXML
//    public NumberAxis yAxis;
//    @FXML
//    public BarChart<String, Number> barChart;
//
//    @FXML
//    public void initialize(){
//        XYChart.Series<String, Number> series = new XYChart.Series<>();
//
//        series.getData().add(new XYChart.Data<>("Jan", 500));
//        series.getData().add(new XYChart.Data<>("Feb", 700));
//        series.getData().add(new XYChart.Data<>("Mar", 700));
//        series.getData().add(new XYChart.Data<>("Apr", 700));
//        series.getData().add(new XYChart.Data<>("May", 700));
//        series.getData().add(new XYChart.Data<>("Jun", 700));
//        series.getData().add(new XYChart.Data<>("Jul", 500));
//        series.getData().add(new XYChart.Data<>("Aug", 700));
//        series.getData().add(new XYChart.Data<>("Sep", 700));
//        series.getData().add(new XYChart.Data<>("Oct", 700));
//        series.getData().add(new XYChart.Data<>("Nov", 700));
//        series.getData().add(new XYChart.Data<>("Dec", 700));
//
//
//        barChart.getData().add(series);
//        setBarColor(series);
//
//    }
//    private void setBarColor(XYChart.Series<String, Number> series){
//        for (XYChart.Data<String, Number> data : series.getData()) {
//            data.getNode().setStyle(getColorBar(data.getXValue()));
//        }
//    }
//    private String getColorBar(String category){
//        switch (category){
//            case "Jan":
//                return "-fx-bar-fill: green";
//            case "Feb":
//                return "-fx-bar-fill: blue";
//            default:
//                return "-fx-bar-fill: gray";
//        }
//
//    }
}
