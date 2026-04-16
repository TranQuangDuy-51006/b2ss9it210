package re.b1ss9it210.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<String> items = new ArrayList<>();

    public void addItem(String productId) {
        items.add(productId);
    }

    public List<String> getItems() {
        return items;
    }

    public int getSize() {
        return items.size();
    }
}