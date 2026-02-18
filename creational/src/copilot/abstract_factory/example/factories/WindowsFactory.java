package copilot.abstract_factory.example.factories;

import copilot.abstract_factory.example.buttons.Button;
import copilot.abstract_factory.example.buttons.WindowsButton;
import copilot.abstract_factory.example.checkboxes.CheckBox;
import copilot.abstract_factory.example.checkboxes.WindowsCheckBox;

public class WindowsFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WindowsCheckBox();
    }

}
