package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class StreamsExample {

    List<Employee> employees = new ArrayList<>();
    @BeforeEach
    public void setUp(){
        Employee employee1 =  new Employee("Luke", "Cucumber", 25, List.of("java", "JavaScript","Python"));
        Employee employee2 =  new Employee("Andrew", "Fork", 28, List.of("java", "JavaScript","Python"));
        Employee employee3 =  new Employee("Barry", "Spencer", 34, List.of("java", "JavaScript","Python"));
        Employee employee4 =  new Employee("Matt", "Macintosh", 56, List.of("java", "JavaScript","Python"));
        Employee employee5 =  new Employee("Joe", "Jobs", 78, List.of("java", "JavaScript","Python"));
        Employee employee6 =  new Employee("Marta", "Wozniak", 90, List.of("C#"));
        Employee employee7 =  new Employee("Michaela", "Carel", 36, List.of("Python"));
        Employee employee8 =  new Employee("Michael", "Scott", 21, List.of("JavaScript"));

        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);
        employees.add(employee4);
        employees.add(employee5);
        employees.add(employee6);
        employees.add(employee7);
        employees.add(employee8);



    }



    @Test
    public void firstStream(){
            employees.forEach(System.out::println);
    }

    @Test
    public void mapOperartion(){
        employees.stream().map(employee -> employee.getFirstName() + " " + employee.getLastName())
                .forEach(System.out::println);
    }

    @Test
    public void flatMapOperation(){
         List<String> allSkills = employees.stream().flatMap(employee -> employee.getSkills().stream())
                 .distinct()
                 .toList();
        System.out.println(allSkills);
    }

    @Test
    public void filterOperation(){
        employees.stream()
                .filter(employee -> employee.getFirstName().startsWith("M")).map(Employee::getFirstName)
                .forEach(System.out::println);
    }

    @Test
    public void sortedOperation(){
        employees.stream()
                .sorted(Comparator.comparing(Employee::getAge))
                .map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge())
                .forEach(System.out::println);
    }

    @Test

    public void limitOperation(){
        employees.stream()
                .sorted(Comparator.comparing(Employee::getLastName))
                .limit(2).map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge())
                .forEach(System.out::println);
    }

    @Test
    public void skipOperation(){
        employees.stream()
                .sorted(Comparator.comparing(Employee::getLastName))
                .skip(2).map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge())
                .forEach(System.out::println);
    }

    @Test
    public void countOperarion(){
       long numberOfEmployees =  employees.stream()
                .filter(employee -> employee.getFirstName().startsWith("B"))
                .count();
        System.out.println(numberOfEmployees);
    }

    @Test
    public void minMaxOperartions(){
       String theYoungest =employees.stream()
                .min(Comparator.comparing(Employee::getAge))
                        .map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge()).get();
        System.out.println(theYoungest);
    }

    @Test
    public void findAnyFindFirstOperation(){
        String firstOperation = employees.stream().filter(employee -> employee.getFirstName().startsWith("M"))
                .findAny()
                .map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge()).get();
        System.out.println(firstOperation);

    }

    @Test
    public void matchOperations(){
        boolean b = employees.stream()
                .noneMatch(employee -> employee.getFirstName().startsWith("a"));
        System.out.println(b);
    }
    @Test
    public void reduceOperation(){
        Integer  sumOfAllAges = employees.stream()
                .map(Employee::getAge)
                .reduce(Integer::sum).get();
        System.out.println(sumOfAllAges);

        int sumOfAllAges2 = employees.stream()
                .map(Employee::getAge)
                .reduce(0,Integer::sum)
                .intValue();
        System.out.println(sumOfAllAges2);

        Integer sumOfAllAges3 = employees.stream()
                .reduce(0,(age, employee) -> age + employee.getAge(), Integer::sum);
        System.out.println(sumOfAllAges3);

        String allNames = employees.stream()
                .map(Employee::getFirstName)
                .reduce((name, name2) -> name + ", " + name2)
                .get();
        System.out.println(allNames);
    }
    @Test
    public void takeWhileOperation(){
        employees.stream()
                .sorted(Comparator.comparing(Employee::getFirstName))
                .takeWhile(employee -> employee.getAge() < 30)
                .map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge())
                .forEach(System.out::println);
    }

    @Test
    public void dropWhileOparation(){
        employees.stream()
                .sorted(Comparator.comparing(Employee::getAge))
                .dropWhile(employee -> employee.getAge() < 30)
                .map(employee -> employee.getFirstName() + " " + employee.getLastName() + " " + employee.getAge())
                .forEach(System.out::println);
    }

    @Test
    public void forEachOrderd(){
        String sentence = "Jak nauczyć się programować";

        sentence.chars().forEach(s -> System.out.print((char)s));

        sentence.chars().parallel().forEachOrdered(s -> System.out.print(" " + (char)s));
    }

    // Method  peek is for debbuging purposes only
    @Test
    public void  peekOperation(){
        List<Employee> newEmployees = employees.stream()
                .peek(employee -> employee.setFirstName("Damian"))
                .collect(Collectors.toList());

        System.out.println(newEmployees);
        System.out.println();
        System.out.println(employees);
    }
}
