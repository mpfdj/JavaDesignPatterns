package copilot.factory_method.example.loggers;

import java.io.OutputStreamWriter;
import java.io.Writer;

public class ConsoleLogger extends Logger {

    @Override
    protected boolean shouldCloseWriter() {
        return false;
    }

    @Override
    protected Writer createWriter() {
        return new OutputStreamWriter(System.out);
    }

}
