import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GoodsLoader {

    public List<Goods>loadFromFile(String filename){

        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            List<Goods>goods = new ArrayList<>();

            for(String line : lines){
                String[] fields = line.split(";");
                int id = Integer.parseInt(fields[0]);
                String name = (fields[1]);
                int priceDate = Integer.parseInt(fields[2]);
                double price = Double.parseDouble(fields[3]);
                boolean isBudgetBrand = Boolean.parseBoolean((fields[4]));
                int quantity = Integer.parseInt(fields[5]);
                String unit = (fields[6]);
                boolean isWeighted = Boolean.parseBoolean(fields[7]);
                boolean isBio = Boolean.parseBoolean(fields[8]);
                boolean isAvailable = Boolean.parseBoolean(fields[9]);

                Goods vare = new Goods(id, name, priceDate, price, isBudgetBrand, quantity, unit, isWeighted,isBio, isAvailable);
                goods.add(vare);


            }return goods;

            } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
    }

