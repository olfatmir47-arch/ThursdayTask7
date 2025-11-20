import Data.Goods;
import Data.GoodsLoader;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        GoodsLoader loader = new GoodsLoader();
        List<Goods>varer = loader.loadFromFile("src/GoodsFiles/Varer.csv");
        List<Goods>tilbudsVarer = loader.loadFromFile("src/GoodsFiles/Tilbudsvarer.csv");

        Robot robot = new Robot();
        List<Goods> kurv = robot.fyldIKurv(varer);
        System.out.println("kurv med varer: ");
        for(int i =0; i < kurv.size(); i++ ){
            Goods vare = kurv.get(i);


            System.out.println((i + 1) + " "+ vare);
        }
    }



}
