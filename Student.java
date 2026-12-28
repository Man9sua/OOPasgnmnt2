package assignment2oop;

public class Student extends Person {
  private double gpa;

  public Student() {
    super();
    gpa = 0;
  }

  public Student(String name, String surname, double gpa) {
    super(name, surname);
    this.gpa = gpa;
  }

	public void setGpa(double gpa) {
    this.gpa = gpa;
  }
  public double getGpa() {
    return gpa;
  }

  @Override
  public String getPosition() {
    return "Student";
  }

  @Override
  public double getPaymentAmount() {
    if (gpa > 2.67) {
      return 36660.00;
    }
    return 0;
  }

  @Override
  public int compareTo(Person other) {
    return Double.compare(getPaymentAmount(), other.getPaymentAmount());
  }

  @Override
  public String toString() {
    return "Student: " + super.toString();
  }
}
