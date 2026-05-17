package model;

import lombok.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@ToString
@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor

public class Employee {
//    private  static Long nextId = 1L;
    private static  DateTimeFormatter hireDateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private Long id;
    private String firstName;
    private String lastName;
    private Double salary;
    private LocalDate hireDate;

    public Employee (String firstName, String lastName, Double salary, LocalDate hireDate){
//        this.id = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.hireDate = LocalDate.parse(hireDate.format(hireDateFmt));
    }

//    static void main() {
//        DateTimeFormatter fm = DateTimeFormatter.ofPattern("dd-MM-yyy");
//
//        System.out.println(
//                LocalDate.now().format(fm)
//        );
//    }

}
