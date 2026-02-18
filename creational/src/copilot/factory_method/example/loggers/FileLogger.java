package copilot.factory_method.example.loggers;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileLogger extends Logger {

    @Override
    protected boolean shouldCloseWriter() {
        return true;
    }

    @Override
    protected Writer createWriter() throws IOException {
        String userDir = System.getProperty("user.dir");
        Path path = Paths.get(userDir, "creational/src/copilot/factory_method/example/app.log");
        return new FileWriter(path.toFile(), true);
    }

}
