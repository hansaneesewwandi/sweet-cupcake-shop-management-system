package sweetcupcakeshop;

import java.io.*;
import java.util.*;

public class FileHandler {

    public static List<Cupcake> loadCupcakes(String filename) {
        List<Cupcake> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    list.add(new Cupcake(data[0], data[1], data[2], Double.parseDouble(data[3])));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading cupcakes: " + e.getMessage());
        }
        return list;
    }

    public static void saveCupcakes(String filename, List<Cupcake> cupcakes) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Cupcake c : cupcakes) {
                pw.println(c.getId() + "," + c.getName() + "," + c.getCategory() + "," + c.getPrice());
            }
        } catch (IOException e) {
            System.out.println("Error saving cupcakes: " + e.getMessage());
        }
    }
}

