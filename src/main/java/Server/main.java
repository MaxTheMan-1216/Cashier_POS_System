package Server;
import com.example.kassasystem.CashierInterface;

import javafx.application.Application;

import java.io.IOException;


public class main {
    public static void main(String[] args) throws IOException {
        Application.launch(CashierInterface.class, args); // Starts the CashierInterface
    }
}
