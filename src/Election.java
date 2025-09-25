import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Election {
    ArrayList<String> szavazatok = new ArrayList<>();


    public ArrayList<String> getSzavazatok() {
        return szavazatok;
    }

    public void setSzavazatok(ArrayList<String> szavazatok) {
        this.szavazatok = szavazatok;
    }

    public Election readFile(String filename) throws FileNotFoundException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            szavazatok.add(line);
        }

        return this;
    }

    public int countF(String partnev){
        partnev = "FIDASZ";
        int countFidasz = 0;

        for(int i = 0; i < szavazatok.size(); i++) {
            if((szavazatok.get(i).equals(partnev))){
                countFidasz++;
            }
        }
        return countFidasz;
    }
}
