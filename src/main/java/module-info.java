module kishmereshkin {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.jsoup;
    requires playwright;

    opens kishmereshkin to javafx.fxml;
    exports kishmereshkin;
}