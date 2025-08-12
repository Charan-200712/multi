public class Person
  {
    String person_Name="charan";
    int person_Age=18;
    float person_Height=167.7;
    double mobile_Number=9100516455;
    void pdisplay()
    {
      System.out.println("person details");
       System.out.println("person_Name"+person_Name);
      System.out.println("person_Age"+person_Age);
      System.out.println("person_Heigth"+person_height);
      System.out.println("person_Mobile_Number"+mobile_Number);
    }
  }
public class Student extends Person
  {
    int student_Id=12345;
    String subjects1="Telegu";
     String subjects2="English"; 
      String subjects3="Hindi";
      String subjects4="maths";
       String subjects5="social";
      String subjects6="science";
    void sdisplay()
    {
      System.out.println("student details");
      System.out.println("student_Id"+student_Id);
       System.out.println("subject1"+subject1);
       System.out.println("subject2"+subject2);
       System.out.println("subject3"+subject3);
       System.out.println("subject4"+subject4);
       System.out.println("subject5"+subject5);
       System.out.println("subject6"+subject6);
    }
  }
public class CollegeStudent extends Student
  {
    int pin=012;
    float persentage=79.9;
    void csdisplay()
    {
      System.out.println("college student details");
    System.out.println("pin"+pin);  
       System.out.println("persentage"+persentage);
    }
  }
class Charan
  {
    public static void main(String args[])
    {
      CollegeStudent obj=new CollegeStudent();
      obj.pdisplay();
      obj.sdisplay();
      obj.csdisplay();
    }
  }
