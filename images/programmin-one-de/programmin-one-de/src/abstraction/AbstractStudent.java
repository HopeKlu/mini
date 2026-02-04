package abstraction;

public abstract class AbstractStudent {

    // combines class and interface
    // fully implemented methods together with abstract methods
    // you cannot create objects using abstract classes
    // AbstractStudent std = new AbstractStudent() will not work

    public AbstractStudent() {

    }

    public void printInfo(){
        System.out.println("Student Info");
    }

    public abstract void printStudentInfo();
}
