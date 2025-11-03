package Play;

public class StreamsExample {
    public static void main(String[] args) {














        

//        List<String> names = List.of("Kolisetty", "Venkatesh", "", "Varsha", "Kolisetty", "Venkatesh");
//
//        String value = names.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
//                        .keySet().stream().skip(1).findFirst().orElse(null);
//
//        System.out.println(value);
//


        //Find the first non-repeated character in a string
//        String input = "aabbcdeffg";
//        //String firstNonrepeatedString =
//                Arrays.stream(input.split(""))
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);


        //Find duplicate elements from a list

//        List<Integer> numbers = Arrays.asList(2, 4, 5, 2, 3, 5, 7, 8);
//
//        Set<Integer> uniqueNumbers = new HashSet<>();
//
//        Set<Integer> duplicateNumbers = numbers.stream().filter(n -> !uniqueNumbers.add(n)).collect(Collectors.toSet());
//        System.out.println("Duplicate numbers: " + duplicateNumbers);


        //Find the highest/lowest salary employee

//        record Employee(String name, Double salary) {};
//
//        List<Employee> employees = List.of(
//                new Employee("A", 5000.0),
//                new Employee("B", 8000.0),
//                new Employee("C", 4000.0)
//        );
//
//        Employee highestsalary = employees.stream().max(Comparator.comparing(Employee::salary)).orElse(null);
//                System.out.println(highestsalary);
//
//        Employee lowestsalary = employees.stream().min(Comparator.comparing(Employee::salary)).orElse(null);
//        System.out.println(lowestsalary);






        //Group employees by department
//record Employee (String name, String department){};
//
//List<Employee> employees = Arrays.asList(
//        new Employee("X", "A"),
//        new Employee("Y", "B"),
//        new Employee("Z","C"),
//        new Employee("W","A"));

//        Map<String, List<Employee>> map = employees.stream().collect(Collectors.groupingBy(Employee::department));
//        System.out.println(map);

//        Map<String, Long> departmentcount = employees.stream().collect(Collectors.groupingBy(Employee::department, Collectors.counting()));
//
//        System.out.println(departmentcount);




        //Sort a map by values (descending order)
//        Map<String, Integer> map = Map.of("A", 10, "B", 5, "C", 7);
//        Map<String, Integer> descorder = map.entrySet().stream().
//                sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).
//                collect(Collectors.toMap(Map.Entry::getKey,
//                        Map.Entry::getValue,
//                        (e1, e2) -> e1,
//                        LinkedHashMap::new));
//
//        System.out.println(descorder);


        //Find common elements between two lists
//        List<Integer> a = List.of(1, 2, 3, 4, 5);
//        List<Integer> b = List.of(4, 5, 6, 7);
//
//        List<Integer> commonelements = a.stream().filter(b::contains).collect(Collectors.toList());
//        System.out.println(commonelements);

        //Count occurrences of each word in a sentence
//        String input = "java java spring boot boot";
//        Map<String, Long> result = Arrays.stream(input.split(" ")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
//        System.out.println(result);


        //Reverse each word in a sentence

//        String input = "Java Concept Of The Day";
//        String reverse = Arrays.stream(input.split(" ")).map(a-> new StringBuilder(a).reverse()).collect(Collectors.joining(" "));
//        System.out.println(reverse);
//


        //Flatten a list of lists (flatMap)
//        List<List<String>> names = List.of(
//                List.of("A", "B"),
//                List.of("C", "D"),
//                List.of("E")
//        );
//
//        System.out.println(names);
//        List<String> updatednames = names.stream().flatMap(List<String>::stream).collect(Collectors.toList());
//        System.out.println(updatednames);


        //Find 2nd highest element from a list
//        List<Integer> nums = List.of(5, 9, 2, 8, 7);
//        nums.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().ifPresent(System.out::println);
//
//        List<String> str = Arrays.asList("a", "b", "c");
//        str.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().ifPresent(System.out::println);


        //Sort a map by values (descending order)

//        Map<String, Integer> map = Map.of("A", 10, "B", 5, "C", 7);
//
//        Map<String, Integer> sorted = map.entrySet()
//                .stream()
//                .sorted(Map.Entry.<String, Integer>comparingByKey().reversed())
//                .collect(Collectors.toMap(
//                        Map.Entry::getKey,
//                        Map.Entry::getValue,
//                        (e1, e2) -> e1, LinkedHashMap::new));
//
//        System.out.println(sorted);


//        //Group employees by department
//List<lib.CoreJavaPackage2.Employee1> employees = new ArrayList<>();
//
//        Map byDept = employees.stream()
//                .collect(Collectors.groupingBy(Employee1::department));
//
//        Map<String, List<Employee>> byDept = employees.stream()
//                .collect(Collectors.groupingBy(Employee::getDepartment));

//Find the highest/lowest salary employee
//        List<Employee1> employees = List.of(
//                new Employee1("A", 5000),
//                new Employee1("B", 8000),
//                new Employee1("C", 4000)
//        );
//
//Employee1 highestsalary = employees.stream().sorted(Comparator.comparing(Employee1::Salary).reversed()).findFirst().orElse(null);
//
//
//                System.out.println(highestsalary);


        //Find duplicate elements from a list
//
//        List<Integer> numbers = Arrays.asList(2, 4, 5, 2, 3, 5, 7, 8);
//        Set<Integer> uniqueset = new HashSet<>();
//
//        Set<Integer> duplicates = numbers.stream().filter(number -> !uniqueset.add(number)).collect(Collectors.toSet());
//
////        System.out.println(uniqueset.toString());
//        System.out.println(duplicates);
////        numbers.stream().filter(num ->)


//        Find the first non-repeated character in a string

//        String s = "aabbcddeef";
//String map = Arrays.stream(s.split("")).
//                collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).
//                entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);
//      System.out.println(map);


//        List<String> palindromeNames = Arrays.asList("Telugu", "Tamil", "Malayalam");
//        List<String> findPalindromeStrings = palindromeNames
//                .stream()
//                .filter(s -> s.toLowerCase().contentEquals(new StringBuilder(s.toLowerCase()).reverse())).toList();
//        System.out.println(findPalindromeStrings);


//        String s1 = "RaceCar";
//        String s2 = "CarRace";
//
//        s1 = Stream.of(s1.split(""))
//                .map(s -> s.toUpperCase())
//                .sorted()
//                .collect(Collectors.joining());
//
//        s2 = Stream.of(s2.split(""))
//                .map(String::toUpperCase)
//                .sorted()
//                .collect(Collectors.joining());
//        if (s1.equals(s2)) {
//            System.out.println("Two strings are anagrams");
//        } else {
//            System.out.println("Two strings are not anagrams");
//        }


//        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
//        listOfIntegers.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().ifPresent(System.out::println);

//
//        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
//        listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);


//        int[] a = new int[] { 4, 2, 7, 1 ,1,5};
//        int[] b = new int[] { 8, 3, 9, 5 ,2,7};
//
//        int[] c = IntStream.concat(Arrays.stream(a), Arrays.stream(b))
//                .boxed() // convert int -> Integer
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .mapToInt(Integer::intValue)
//                .toArray();
//        System.out.println(Arrays.toString(c));
//
//        IntStream.concat(Arrays.stream(a), Arrays.stream(b)).max().ifPresent(System.out::println);

//        int[] c = Stream.concat(Arrays.stream(a).boxed(), Arrays.stream(b).boxed())
//                .sorted()
//                .mapToInt(i -> i)
//                .toArray();
        // System.out.println(Arrays.toString(c));

//        List<Integer> list1 = Arrays.asList(4, 2, 7, 1);
//        List<Integer> list2 = Arrays.asList(8, 3, 9, 5 );
//
//        List<Integer> list3 = Stream.concat(list1.stream(), list2.stream()).sorted().collect(Collectors.toList());
//        System.out.println(list3);

//        List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);
//        list.stream().filter(integer -> integer%2 == 0).findFirst().ifPresent(System.out::println);
//        list.stream().sorted().filter(integer ->  integer % 2 == 0).forEach(System.out::println);
//        Java 8 program to perform cube on list elements and filter numbers greater than 50
//        list.stream().map(integer ->  integer * integer * integer).forEach(System.out::println);
//        list.stream().filter(integer ->   integer > 50 ).forEach(System.out::println);


//List<String> words = Arrays.asList("cat", "elephant", "dog", "giraffe", "zebra");
//        words.stream().max(Comparator.comparingInt(String::length)).ifPresent(System.out::println);
//        words.stream().max(Comparator.comparing(String::length)).ifPresent(System.out::println);
//        words.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
//      words.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);


//        List<String> palindromeNames = Arrays.asList("Telugu", "Tamil", "Malayalam");
//
////        palindromeNames.stream().filter(s -> s.toLowerCase().contentEquals(new StringBuffer(s.toLowerCase()).reverse())).forEach(System.out::println);
////
////        System.out.println(palindromeNames.stream().anyMatch(s -> s.toLowerCase().contentEquals(new StringBuffer(s.toLowerCase()).reverse())));
//


//        List<String> palindromeNames = Arrays.asList("Telugu", "Tamil", "Malayalam");
//        List<String> findPalindromeStrings = palindromeNames.stream()
//                .filter(s -> {
//                    return s.toLowerCase().contentEquals(new StringBuilder(s.toLowerCase()).reverse());
//                                    }).toList();
//        System.out.println(findPalindromeStrings);


//        List<Integer> numbers = Arrays.asList(10, 12, 20, null, 19, 30);
//        numbers.stream().filter(i -> String.valueOf(i).startsWith("1")).forEach(System.out::println);

//        List<String> nameList = Arrays.asList("Banana", "Apple", "Cat", "Andrew");
//        System.out.println(      nameList.stream().filter(name -> name.startsWith("A")).count());

//        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);
//        System.out.println( numbers.stream().allMatch(number -> number % 2 == 0));

//        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);
//        System.out.println(numbers.stream().filter(number -> number % 2 == 0).count());

//        List<Integer> numbers = Arrays.asList(1, 2, 4, 41, 4);
//        numbers.stream().max(Comparator.naturalOrder()).ifPresent(System.out::println);


//        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
//        decimalList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);


//        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C","C");
//        listOfStrings.stream().distinct().sorted(String::compareTo).forEach(System.out::println);


//        List<Integer> list = Arrays.asList(11, 11, 1, 3, 5, 6, 5);
//        List<Integer> desc = list.stream().distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
//        System.out.println(desc);
//

//        List<Integer> duplicateNumbers = Arrays.asList(1, 2, 3, 2, 4, 3, 5, 1);
//        HashSet<Integer> seen = new HashSet<>();
//        List<Integer> uniqueNumbers = duplicateNumbers
//                .stream()
//                .filter(i -> !seen.add(i))
//                .collect(Collectors.toList());
//        System.out.println("Unique Numbers: " + uniqueNumbers);


//        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5,7,7,7,8,8,4,4,3,3);
//
//        List<Integer> unique = list.stream().distinct().collect(Collectors.toList());
//        System.out.println(unique);


//        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5,5,5,5,5);
//        HashSet<Integer> set = new HashSet<>(list);
//        System.out.println(set);
//
//        List<Integer> duplicateNumbers = Arrays.asList(1, 2, 3, 2, 4, 3, 5, 1);
//        HashSet<Integer> seen = new HashSet<>();
//        List<Integer> uniqueNumbers =
//                duplicateNumbers.stream().filter(seen::add).collect(Collectors.toList());
//        System.out.println("Unique Numbers: " + uniqueNumbers);
    }
}

