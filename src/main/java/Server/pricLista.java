package Server;

import java.util.HashMap;
import java.util.Map;

public class pricLista {

    public Integer priceForProuct(String barcode){
        Map<String, Integer> map = new HashMap<>();
        map.put("13255", 10);
        map.put("15135", 20);

        return map.get(barcode);
    }
}
