module com.senai.relatorio_vendas {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.senai.relatorio_vendas to javafx.fxml;
    exports com.senai.relatorio_vendas;
}