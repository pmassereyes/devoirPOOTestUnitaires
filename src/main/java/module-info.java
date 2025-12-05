module sio.devoirsio {
    requires javafx.controls;
    requires javafx.fxml;
    opens sio.devoirsio.Model.Exo2;
    opens sio.devoirsio.Model.Exo1;
    opens sio.devoirsio to javafx.fxml;
    exports sio.devoirsio;
}