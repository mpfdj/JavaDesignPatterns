package copilot.abstract_factory.example.checkboxes;

public class WindowsCheckBox implements CheckBox {

    @Override
    public void paint() {
        System.out.println("Windows CheckBox");
    }

}
