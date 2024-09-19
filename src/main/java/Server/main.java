package Server;
import com.example.kassasystem.CashierInterface;
import javafx.stage.Stage;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;

import java.net.http.HttpResponse;

import static Server.request.httpGET;
import static Server.request.httpPOST;


public class main {
    public static void main(String[] args){
        String cashBoxStatus = "http://localhost:9001/cashbox/status";
        String cashBoxOpen = "http://localhost:9001/cashbox/open";
        //HttpResponse<String> post = httpPOST(cashBoxOpen);
        //System.out.println(post);
        //System.out.println(post.body());
        HttpResponse<String> get = httpGET(cashBoxStatus);
        System.out.println(get);
        System.out.println(get.body());


        Application.launch(CashierInterface.class, args);

    }
}
