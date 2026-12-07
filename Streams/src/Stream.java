import java.util.ArrayList;
import java.util.List;

public class Stream {
    Repository repository = new Repository();
    List<Employee> employees = repository.employees();

    public void execute() {
/*
        //print even employee id's
       employees.stream()
                .map(Employee::getEmpId)
                .filter(empId -> empId %2 == 0)
                .forEach(System.out :: println);


       //conver string to lowercase
       employees.stream()
               .map(emp -> emp.getName())
               .map(String :: toLowerCase)
               .forEach(System.out :: println);

        //find max value
        double max = employees.stream()
                .map(Employee::getSalary)
                .max((a,b)->a.compareTo(b))
                .get();
        System.out.println(max);

        //find min value
        double min = employees.stream()
                .map(Employee :: getSalary)
                .min((a,b) -> a.compareTo(b))
                .get();
        System.out.println(min);

        //count names starting with A

        long count = employees.stream()
                .map(Employee::getName)
                .filter(name -> name.startsWith("A"))
                .count();
        System.out.println("Count : "+count);

        //sort list of strings
        employees.stream()
                .map(employee -> employee.getName())
                .sorted()
                .forEach(System.out::println);

        //sort list of strings in descending
        employees.stream()
                .map(Employee :: getSalary)
                .sorted((a,b)->b.compareTo(a))
                .forEach(s->System.out.println(s));

        //sort list of strings in descending
        //*****For all string and numbers also use compareTo
        employees.stream()
                .map(employee -> employee.getName())
                .sorted((a,b) -> b.compareTo(a))
                .forEach(System.out::println);

        //sum of all integers in list
        long sum = employees.stream()
                .map(e -> e.getExperience()) // this returns Stream<Integer> which directly have no sum and average functions. so we use reduce
                .reduce((a,b) -> a+b)
                .orElse(0); //For optional functions above ,we can use orElse to return default value.
        System.out.println(sum);

        //Sum of integers using IntegerStream approach
        long sum2 = employees.stream()
                .mapToInt(e -> e.getExperience()) // this returns IntegerStream which directly has sum and average functions.
                        .sum();
        System.out.println("Integer Stream : " + sum);

        //average of list of doubles
        double sum1 = employees.stream()
                .mapToDouble(e->e.getSalary())
                        .average()
                                .orElse(0.0);

        System.out.println("Average :" + sum1);



### **4. Important concept to remember**

Java Streams has two types of streams:

**Object Stream**

`Stream<Employee>`

**Primitive Streams**

- `IntStream`
- `LongStream`
- `DoubleStream`

When performing numerical operations like sum, average, min and max, prefer primitive streams.

For example:

| Operation | Method      |
| --------- | ----------- |
| Sum       | `sum()`     |
| Average   | `average()` |
| Maximum   | `max()`     |
| Minimum   | `min()`     |
| Count     | `count()`   |


### **4. Remember these three methods**

| Method          | Return type    |
| --------------- | -------------- |
| `map()`         | `Stream<R>`    |
| `mapToInt()`    | `IntStream`    |
| `mapToLong()`   | `LongStream`   |
| `mapToDouble()` | `DoubleStream` |

**One important interview point:**

Java provides primitive streams to avoid unnecessary boxing and unboxing overhead when performing numerical operations.

For your Java Streams practice, remember:

- Transforming an object into another object → `map()`
- Transforming an object into an int → `mapToInt()`
- Transforming an object into a long → `mapToLong()`
- Transforming an object into a double → `mapToDouble()`

That's the key distinction!

        //list contains any negative integer
        System.out.println(employees.stream()
                .anyMatch(e->e.getSalary()<0));

        //check if all the strigs in list have length>5
        System.out.println(
                employees.stream()
                        .allMatch(e->e.getName().length()>5)
        );

        //find the first string in a list, return null if empty
        System.out.println(
          employees.stream()
                  .map(e->e.getName())
                  .findFirst()
                  .orElse(null)
        );


        //skip first 5 entries in the stream

        //Returns a stream consisting of the remaining elements of this stream after discarding the first n elements of the stream. If this stream contains fewer than n elements then an empty stream will be returned.
        //This is a stateful intermediate operation.
        employees.stream()
                .map(Employee :: getEmpId)
                .skip(5) // to skip first n in the list
                .forEach(System.out :: println);

        //limit stream to 10 entries and collect them in list

        List<Long> ids = employees.stream()
                .map(e -> e.getEmpId())
                .limit(10) //limit first n numbers
                .toList();
        ids.forEach(System.out::println);

        //skip and limit can be used together

        List<Long> ids = employees.stream()
                .map(e -> e.getEmpId())
                .skip(5) //skip first n numbers
                .limit(10) //limit first n numbers
                .toList();
        ids.forEach(System.out::println);


        //remove duplicate entries
        employees.stream()
                .map(Employee::getRole)
                .distinct()
                .forEach(System.out :: println);

        //concatenate two streams
        //Stream.concat(s1,s2); -> but concat will take two parameters only
        //Stream.of(s1,s2,s3,s4).flatMap(s->S);

        //find the longest length of a stream of string
        System.out.println(employees.stream()
                .mapToInt(e->e.getName().length())
                .max()
                .orElse(0));
        */
    }
}
