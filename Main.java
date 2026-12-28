package assignment2oop;

import java.util.ArrayList;
import java.util.Collections;

public class Main {

  public static void printData(Iterable<Person> persons) {
    for (Person a : persons) {
      System.out.printf("%s earns %.2f tenge%n", a, a.getPaymentAmount());
    }
  }

  public static void main(String[] args) {
    ArrayList<Person> persons = new ArrayList<>();

    Employee em1 = new Employee("John", "Lennon", "Manager", 27045.78); //Student: 3. Ringo Starr earns 0.00 tenge 
    Employee em22 = new Employee("George", "Harrison", "Developer", 50000.00); //Employee: 1. John Lennon earns 27045.78 tenge
    Student st1 = new Student("Ringo", "Starr", 2.5); // Student: 4. Paul McCartney earns 36660.00 tenge 
    Student st2 = new Student("Paul", "McCartney", 3.4); // Employee 2:  George Harrison earns 50000.00 tenge
		

		// System.out.println(st1);
		//em1.setName("SentFromAbovvveee");

    persons.add(em1);
    persons.add(em22);
    persons.add(st1);
    persons.add(st2);

    Collections.sort(persons); // with: by cash ascending; without: by id ascending

    printData(persons);
  }

}
// Locale отпесек оны колданайнба
// просто у меня в output "." меняется на ","
// решением будет импортировка java.util.Locale
// и в принтеф прописать сперва `Locale.UK(либо US),`