package abstraction;

public interface IStudent {

    final static int MAXIMUM_SCORE = 50;
    //abstract methods: methods without a body
    //abstract methods are always public
    //abstract methods are defined using the abstract keyword

    public abstract boolean addCourse(String course);
    boolean removeCourse(String course);
    void studentDetails();
}
