package Server;

import java.net.http.HttpResponse;

import static Server.request.httpPOST;

public class input {

    public static void read(){
        String cashBoxOpen = "http://localhost:9001/cashbox/open";
        HttpResponse<String> post = httpPOST(cashBoxOpen);
        System.out.println(post);
        System.out.println(post.body());
    }
}
