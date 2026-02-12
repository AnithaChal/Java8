package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamEx {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 3);

        // Stream : Starts the stream from collection :: Stream is to process the elements from the collection in an efficient way
//        numbers.stream()
//                .filter(n -> n>4)   // Intermediate Operation
//                .forEach(System.out::println); // Terminal Operation
//
//    }

//        // map is to transform the elements
//        numbers.stream()
//                .map(n -> n*3)   // Intermediate Operation
//                .forEach(System.out::println); // Terminal Operation
//
//    }

        // Distinct is to remove the duplicates
//        numbers.stream()
//                .distinct()
//                .forEach(System.out::println);


        // Sort is to sort the elements in  a natural order
//        numbers.stream()
//                .sorted()
//                .forEach(System.out::println);

        // limit is to set the maximum count
//        numbers.stream()
//                .limit(3)
//                .forEach(System.out::println);


        /*..........Terminal Operations ... executes the stream and then produce the results.
         */


//        List<Integer> evenNumbers =
//                numbers.stream()
//                        .filter(n -> n%2 == 0)
//                        .collect(Collectors.toList());
//
//        System.out.println(evenNumbers);

        /* ----- Count -> To count all the elements based on the condition-------
         */

//        long count = numbers.stream()
//                .filter(n -> n>3)
//                .count();
//
//        System.out.println(count);

        // ...............reduce : is to combine all values into one value ...................

//        int sum = numbers.stream()
//                .reduce(0,Integer::sum);
//
//        System.out.println(sum);

        // .............. Find first : Finds the first element based on the condition .....

//        Optional<Integer> findFirst =
//                numbers.stream()
//                        .filter(n -> n>4)
//                        .findFirst();
//
//        System.out.println(findFirst.get());

        // ............. Lazy Evaluation -> Execution happens every time only after for each (Termination Operation) is called
//                numbers.stream()
//                        .filter(n ->
//                        {
//                            System.out.println("Filtering" +n);
//                            return n>4;
//                        }).map(n ->
//                        {
//                            System.out.println("Mapping" +n);
//                            return n*5;
//                        }).forEach(System.out::println);

        // ........... Pareller Thread : Executes in multiple thread but order not guaranteed.

                    numbers.parallelStream()
                            .forEach(System.out::println);


    }
}
