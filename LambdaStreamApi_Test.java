import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class LambdaStreamApi_Test {

    static List<String> places = new ArrayList<String>();

    public static List getPlaces(){
        places.add("India,Delhi");
        places.add("India,Delhi");
        places.add("India,Mumbai");
        places.add("India,Chennai");
        places.add("USA,Washington DC");
        places.add("USA,New York");
        places.add("Canada,Toronto");
        return places;
    }

    public static void main(String[] args) {

        List<String> myPlaces = getPlaces();
        myPlaces.stream()
                .filter((p)->p.startsWith("India"))
                .map((p) ->p.toUpperCase())
                .sorted()
                .forEach((p) -> System.out.println(p));

        System.out.println("2nd");
        myPlaces.stream()
                .filter((p)->p.startsWith("India"))
                .map((p) ->p.toUpperCase())
                .forEach((p) -> System.out.println(p));

        System.out.println("3nd -distinct ");
        myPlaces.stream()
                .filter((p)->p.startsWith("India"))
                .map((p) ->p.toUpperCase())
                .distinct()
                .forEach((p) -> System.out.println(p));


        List<String> names = Arrays.asList("Adam", "Alexander", "John", "Tom");

        List<String> newNames = List.of("Adam", "Alexander", "John", "Tom");
      //  newNames.add("Mariam");
        System.out.println("newNames : "+ newNames);
        List<String> result = names.stream()
                .filter(name ->  name.startsWith("J"))
                .collect(Collectors.toList());
        System.out.println("result : "+ result);



        Map<Integer , List<String>> streamMap = new HashMap<>();
        streamMap.put(1, Arrays.asList("A" ,"B" ,"C","D"));
        streamMap.put(2,Arrays.asList("E","F","G","H","I"));

        List<String> finalResult = streamMap.values().stream().flatMap(x -> x.stream()).collect(Collectors.toList());
        System.out.println("finalResults :"+ finalResult);


    }


    @Test
    public void whenFilterList_thenSuccess(){
        List<String> names = Arrays.asList("Adam", "Alexander", "John", "Tom");
        List<String> result = names.stream()
                .filter(name -> name.startsWith("A") && name.length() < 5)
                .collect(Collectors.toList());
        System.out.println("result : "+ result);
        List<String> expected = Arrays.asList("Adam","Alexander");

        assertEquals(2, result.size());
        assertIterableEquals(result,expected);
        //assertThat(result, contains("Adam","Alexander"));
    }


}
