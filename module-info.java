module TUGAS_PEMROGRAMAN_II {
	requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
   
    opens application to javafx.graphics, javafx.fxml;
    
    opens controller to javafx.fxml;
    opens model to javafx.base; 
    
    exports application;
}