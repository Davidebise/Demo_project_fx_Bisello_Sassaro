module org.example.demo_project_fx_bisello_sassaro {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.demo_project_fx_bisello_sassaro to javafx.fxml;
    exports org.example.demo_project_fx_bisello_sassaro;
}