package calculator;

import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class Calculator {
    Map<String, Map<String, Integer>> dict;

    public Calculator() {
        dict = new HashMap<>();
    }

    public void addItem(String item) {
        
    }

    public void getMaterials() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Item Name: ");
        String item = input.nextLine();
        System.out.println();

        Map<String, Integer> materialList = new HashMap<>();
        if(dict.containsKey(item)) {
            System.out.print("Enter Item Count: ");
            int count = input.nextInt();
            System.out.println();

            for(String material : dict.get(item).keySet()) {
                materialList.put(material, dict.get(item).get(material)*count);
            }
        }
        addItem(item);

    }
}


