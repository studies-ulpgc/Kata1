package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Jose", LocalDate.of(2005, 2, 11));
        System.out.println(person);
    }
}
