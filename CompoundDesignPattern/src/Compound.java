import java.util.ArrayList;
import java.util.List;

interface observer {
    void update();
}

//MOdel class
class StudentModel {
    private String name;
    private int age;
    private List<observer> observers = new ArrayList<>();

    public void setSudentData(String name, int age) {
        this.name = name;
        this.age = age;
        notifyObservers();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void addObserver(observer observer) {
        observers.add(observer);

    }

    private void notifyObservers() {
        for (observer obs : observers) {
            obs.update();
        }
    }
}

//View class
class StudentView implements observer {
    private StudentModel model;
    public StudentView(StudentModel model) {
        this.model = model;
        model.addObserver(this);
    }
    public void display() {
        System.out.println("========Displaying Student Information========");
        System.out.println("Student Name: " + model.getName());
        System.out.println("Student Age: " + model.getAge());
        System.out.println("===============================================");
    }


    @Override
    public void update() {
        display();
    }
}

//Controller class(Strategy)
interface ActionStrategy {
    void execute(StudentModel model, String name, int age);

}
class AddStudentAction implements ActionStrategy {
    @Override
    public void execute(StudentModel model, String name, int age) {
        System.out.println("[Controller] Adding Student");
        model.setSudentData(name, age);
    }
}

class UpdateStudentAction implements ActionStrategy {
    @Override
    public void execute(StudentModel model, String name, int age) {
        System.out.println("[Controller] Updating Student");
        model.setSudentData(name, age);
    }
}

//Controller class
class StudentController {
    private StudentModel model;
    private ActionStrategy actionStrategy;

    public StudentController(StudentModel model, ActionStrategy actionStrategy) {
        this.model = model;
        this.actionStrategy = actionStrategy;
    }
    public void setActionStrategy(ActionStrategy actionStrategy) {
        this.actionStrategy = actionStrategy;
    }
    public void handleRequest(String name, int age) {
        System.out.println("[Controller] Handling Request");
        actionStrategy.execute(model, name, age);
    }
}

public class Compound {
    public static void main(String[] args) {

        // Create the model
        StudentModel model = new StudentModel();

        // Create the view
        StudentView view = new StudentView(model);

        // Create the controller with AddStudentAction strategy
        StudentController controller = new StudentController(model, new AddStudentAction());

        // Add a student
        controller.handleRequest("John Doe", 20);

        // Update the action strategy to UpdateStudentAction
        controller.setActionStrategy(new UpdateStudentAction());

        // Update the student information
        controller.handleRequest("John Doe", 21);
    }
}