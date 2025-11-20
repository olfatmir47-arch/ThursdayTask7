import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class GoodsLoader {

    public List<Goods>loadFromFile(String filename){

        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            for(String line : lines){
                String fields = line.split(";");
                Integer.parseInt(fields[0]);
            }

            } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return List<Goods>
    }
    }

