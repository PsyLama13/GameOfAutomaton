module com.yz.cellularautomata {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.yz.cellularautomata to javafx.fxml;
    opens com.yz.cellularautomata.gameoflife to javafx.fxml;
    opens com.yz.cellularautomata.elementary to javafx.fxml;
    opens com.yz.cellularautomata.ui to javafx.fxml;

    exports com.yz.cellularautomata;
    exports com.yz.cellularautomata.gameoflife;
    exports com.yz.cellularautomata.gameoflife.logic;
    exports com.yz.cellularautomata.elementary;
    exports com.yz.cellularautomata.elementary.logic;
    exports com.yz.cellularautomata.ui;
}
