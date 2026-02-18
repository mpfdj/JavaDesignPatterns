package copilot.abstract_factory.example;

import copilot.abstract_factory.example.buttons.Button;
import copilot.abstract_factory.example.checkboxes.CheckBox;
import copilot.abstract_factory.example.factories.MacFactory;
import copilot.abstract_factory.example.factories.UIFactory;
import copilot.abstract_factory.example.factories.WindowsFactory;

public class Client {

    private static final String OPERATION_SYSTEM = "MacOS";

    public static void main(String[] args) {

        UIFactory factory = switch (OPERATION_SYSTEM) {
            case "Windows"      ->  new WindowsFactory();
            case "MacOS"        ->  new MacFactory();
            case null, default  ->  throw new RuntimeException("Undefined OPERATION_SYSTEM");
        };


        Button button = factory.createButton();
        CheckBox checkBox = factory.createCheckBox();

        button.paint();
        checkBox.paint();

    }

}
