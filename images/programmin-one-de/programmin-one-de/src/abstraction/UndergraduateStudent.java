package abstraction;

public class UndergraduateStudent implements IStudent {
    @Override
    public boolean addCourse(String course) {
        return false;
    }

    @Override
    public boolean removeCourse(String course) {
        return false;
    }

    public void studentDetails(){
        System.out.println("Undergraduate Student details");
    }

}
