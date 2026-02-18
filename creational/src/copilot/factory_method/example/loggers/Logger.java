package copilot.factory_method.example.loggers;

import java.io.Closeable;
import java.io.IOException;
import java.io.Writer;

/**
Explanation:
 - writer is created once, lazily
 - All log calls reuse the same writer
 - Only file writers are closed
 - Console writers stay open
 - The factory method still “creates” (but only once), so the pattern is intact
 - Cleaner than conditional try‑with‑resources
*/

public abstract class Logger implements Closeable {

    private Writer writer;

    // Factory method
    protected abstract Writer createWriter() throws IOException;

    // Should this writer be closed after use?
    protected abstract boolean shouldCloseWriter();


    private Writer getOrCreateWriter() throws IOException {
        if (writer == null) {
            writer = createWriter();
        }
        return writer;
    }


    public void log(String message) throws IOException {
            Writer writer = getOrCreateWriter();
            writer.write(message);
            writer.write(System.lineSeparator());
            writer.flush();
    }


    @Override
    public void close() throws IOException {
        if (shouldCloseWriter() && writer != null) {
            writer.close();
        }
    }

}
