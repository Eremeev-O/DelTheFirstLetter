import java.util.List;

import static service.DelTheFirstLetter.delTheFirstLetter;

public class Main {
    public static void main(String[] args) {
        List<String> names = List.of("Женя", "Катя", "Федя", "" ,"Оля");
        List<String> out = delTheFirstLetter(names);
        System.out.println(out);
        }
    }
