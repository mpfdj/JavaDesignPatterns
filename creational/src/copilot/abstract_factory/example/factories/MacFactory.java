package copilot.abstract_factory.example.factories;

import copilot.abstract_factory.example.buttons.Button;
import copilot.abstract_factory.example.buttons.MacButton;
import copilot.abstract_factory.example.checkboxes.CheckBox;
import copilot.abstract_factory.example.checkboxes.MacCheckBox;

public class MacFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacCheckBox();
    }

}
