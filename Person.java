package assignment2oop;

public abstract class Person implements Payable, Comparable<Person> {
	public abstract String getPosition();
	
  private int id;
  private static int idGen = 0;
  private String name;
  private String surname;




  public Person() {
    this("", "");
  }




  public Person(String name, String surname) {
    id = ++idGen;
    this.name = name;
    this.surname = surname;
  }


  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


	public void setSurname(String surname) {
    this.surname = surname;
  }

  public String getSurname() {
    return surname;
  }

  @Override
  public String toString() {
    return id + ". " + name + " " + surname;
  }


}
