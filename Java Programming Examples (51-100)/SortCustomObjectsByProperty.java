// Sort ArrayList of Custom Objects By Property
import java.util.*;

public class SortCustomObjectsByProperty {

    private String customProperty;

    public SortCustomObjectsByProperty(String property) {
        this.customProperty = property;
    }

    public String getCustomProperty() {
        return this.customProperty;
    }

    public static void main(String[] args) {

        ArrayList<SortCustomObjectsByProperty> list = new ArrayList<>();
        list.add(new SortCustomObjectsByProperty("Z"));
        list.add(new SortCustomObjectsByProperty("A"));
        list.add(new SortCustomObjectsByProperty("B"));
        list.add(new SortCustomObjectsByProperty("X"));
        list.add(new SortCustomObjectsByProperty("Aa"));

        list.sort((o1, o2) -> o1.getCustomProperty().compareTo(o2.getCustomProperty()));

        for (SortCustomObjectsByProperty obj : list) {
            System.out.println(obj.getCustomProperty());
        }
    }
}

