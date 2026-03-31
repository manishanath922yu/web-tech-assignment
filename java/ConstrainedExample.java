import java.beans.*;

public class ConstrainedExample {
    private int age;
    private VetoableChangeSupport support;

    public ConstrainedExample() {
        support = new VetoableChangeSupport(this);
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        support.addVetoableChangeListener(listener);
    }

    public void setAge(int newAge) throws PropertyVetoException {
        support.fireVetoableChange("age", this.age, newAge);
        this.age = newAge;
        System.out.println("Age set to " + newAge);
    }

    public static void main(String[] args) {
        ConstrainedExample obj = new ConstrainedExample();

        obj.addVetoableChangeListener(evt -> {
            int newAge = (int) evt.getNewValue();
            if (newAge < 18) {
                throw new PropertyVetoException("Age must be 18+", evt);
            }
        });

        try {
            obj.setAge(20);
            obj.setAge(15);
        } catch (PropertyVetoException e) {
            System.out.println(e.getMessage());
        }
    }
}