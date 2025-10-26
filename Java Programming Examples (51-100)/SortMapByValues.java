// Sort a map by values
import java.util.*;

public class SortMapByValues {

  public static void main(String[] args) {

    // create a map and store elements to it
    LinkedHashMap<String, String> capitals = new LinkedHashMap<String, String>();
    capitals.put("Nepal", "Kathmandu");
    capitals.put("India", "New Delhi");
    capitals.put("United States", "Washington");
    capitals.put("England", "London");
    capitals.put("Australia", "Canberra");

    // call the sortMap() method to sort the map
    LinkedHashMap<String, String> result = sortMap(capitals);

    for (Map.Entry<String, String> entry : result.entrySet()) {
      System.out.print("Key: " + entry.getKey());
      System.out.println(" Value: " + entry.getValue());
    }
  }

  public static LinkedHashMap<String, String> sortMap(LinkedHashMap<String, String> map) {
    List<Map.Entry<String, String>> capitalList = new LinkedList<Map.Entry<String, String>>(map.entrySet());

    // call the sort() method of Collections
    Collections.sort(capitalList, (Map.Entry<String, String> l1, Map.Entry<String, String> l2) -> l1.getValue().compareTo(l2.getValue()));

    // create a new map
    LinkedHashMap<String, String> result = new LinkedHashMap<String, String>();

    // get entry from list to the map
    for (Map.Entry<String, String> entry : capitalList) {
      result.put(entry.getKey(), entry.getValue());
    }

    return result;
  }
}
