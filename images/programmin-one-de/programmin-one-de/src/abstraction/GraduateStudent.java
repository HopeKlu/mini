package abstraction;

import encapsulation.Student;

public class GraduateStudent implements IStudent {
    @Override
    public boolean addCourse(String course) {
        System.out.println(MAXIMUM_SCORE);
        return false;
    }

    @Override
    public boolean removeCourse(String course) {
        return false;
    }

    public void studentDetails(){
        System.out.println("Graduate Student details");
    }

}
