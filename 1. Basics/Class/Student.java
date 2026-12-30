package Class;

public class Student {
    
    String name;
    String age;
    int rollNo;
    String address;
    
    void study() {
        System.out.println(name + " is studying.");
    }
    void attendClass() {
        System.out.println(rollNo + " is attending class.");
    }
    void displayinfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Address: " + address);
    }


}
//A class in Java is a blueprint or template used to create objects. It contains attributes (variables) and methods (behaviours).
    
/* A class is a blueprint or template used to create objects.

A class defines:
- Attributes: What an object has (data).
- Methods: What an object can do (behaviour).
*/