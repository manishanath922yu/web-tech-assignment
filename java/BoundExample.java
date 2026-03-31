import java.beans.*;

public class BoundExample {
    private String name;
    private PropertyChangeSupport support;

    public BoundExample() {
        support = new PropertyChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        support.firePropertyChange("name", oldName, newName);
    }

    public static void main(String[] args) {
        BoundExample obj = new BoundExample();

        obj.addPropertyChangeListener(evt -> {
            System.out.println("Property changed from " + evt.getOldValue() + " to " + evt.getNewValue());
        });

        obj.setName("Alice");
        obj.setName("Bob");
    }
}