package com.capstone.cmis.Shared;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SidebarController {
    @FXML
    public HBox logo;
    @FXML
    public VBox sidebar;
    @FXML
    public Label icon;

    @FXML
    public void initialize(){
        logo.prefWidthProperty().bind(sidebar.widthProperty().multiply(0.1));
        logo.prefHeightProperty().bind(sidebar.heightProperty().multiply(0.1));
    }
}
