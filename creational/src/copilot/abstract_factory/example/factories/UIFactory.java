package copilot.abstract_factory.example.factories;

import copilot.abstract_factory.example.buttons.Button;
import copilot.abstract_factory.example.checkboxes.CheckBox;

public interface UIFactory {
    Button createButton();
    CheckBox createCheckBox();
}
