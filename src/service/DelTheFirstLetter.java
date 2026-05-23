package service;

import java.util.List;
import java.util.stream.Collectors;

public class DelTheFirstLetter{
    public static List<String> delTheFirstLetter(List<String> names){
        if (names == null){
            return List.of();
        }
        return names.stream()
                .filter(name -> name !=null && !name.isEmpty())
                .map(name -> name.substring(1))
                .sorted()
                .collect(Collectors.toList());
    }
}
