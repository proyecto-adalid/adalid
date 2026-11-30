/*
 * Copyright 2017 Jorge Campins y David Uzcategui
 *
 * Este archivo forma parte de Adalid.
 *
 * Adalid es software libre; usted puede redistribuirlo y/o modificarlo bajo los terminos de la
 * licencia "GNU General Public License" publicada por la Fundacion "Free Software Foundation".
 * Adalid se distribuye con la esperanza de que pueda ser util, pero SIN NINGUNA GARANTIA; sin
 * siquiera las garantias implicitas de COMERCIALIZACION e IDONEIDAD PARA UN PROPOSITO PARTICULAR.
 *
 * Para mas detalles vea la licencia "GNU General Public License" en http://www.gnu.org/licenses
 */
package adalid.util.io;

import adalid.commons.util.ThrowableUtils;
import java.io.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Utility class to attach the current console to a running Process, handling its output and error streams asynchronously while forwarding user input
 * to the process.
 *
 * This version reads both stdout and stderr streams in separate threads to avoid blocking and ensures proper interaction with processes that use
 * stderr for prompts or important messages.
 *
 * @author Jorge Campins
 */
public class InteractiveConsole {

    private static final Logger logger = LogManager.getLogger(InteractiveConsole.class);

    /**
     * Attaches the current console to the given process. This method:
     * <ul>
     * <li>Starts separate threads to print process stdout and stderr.</li>
     * <li>Reads user input from System.in and sends it to process stdin.</li>
     * <li>Waits for the process to exit and for output threads to finish.</li>
     * </ul>
     *
     * @param process the Process to attach to
     */
    public static void attachTo(Process process) {
        logger.info("starting " + process);
        Thread stdoutThread = startStreamReaderThread(process.getInputStream(), false, process);
        Thread stderrThread = startStreamReaderThread(process.getErrorStream(), true, process);
        handleUserInput(process);
        waitForProcessAndStreams(process, stdoutThread, stderrThread);
        logger.info("finishing " + process);
    }

    /**
     * Starts a new thread that reads from the given InputStream and prints characters to System.out or System.err depending on the stream type.
     *
     * @param stream InputStream to read from
     * @param isErrorStream true if this stream is stderr, false if stdout
     * @param process the Process instance (for logging)
     * @return the Thread that was started
     */
    private static Thread startStreamReaderThread(InputStream stream, boolean isErrorStream, Process process) {
        Thread thread = new Thread(() -> {
            try (InputStreamReader isr = new InputStreamReader(stream)) {
                int ch;
                while ((ch = isr.read()) != -1) {
                    if (isErrorStream) {
                        System.err.print((char) ch);
                        System.err.flush();
                    } else {
                        System.out.print((char) ch);
                        System.out.flush();
                    }
                }
                logger.info("after reading " + (isErrorStream ? "stderr" : "stdout") + ": " + process);
            } catch (IOException e) {
                // Stream closed by process
            }
        });
        thread.setDaemon(true);
        thread.start();
        return thread;
    }

    /**
     * Reads user input from System.in and writes it to the process's stdin. It checks if user input is ready to avoid blocking unnecessarily and
     * sleeps briefly when no input is available.
     *
     * @param process the Process to write input to
     */
    @SuppressWarnings("SleepWhileInLoop")
    private static void handleUserInput(Process process) {
        try (
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream())); BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in))) {
            while (process.isAlive()) {
                if (userInput.ready()) {
                    String inputLine = userInput.readLine();
                    writer.write(inputLine);
                    writer.newLine();
                    writer.flush();
                    logger.info("after writing: " + process);
                } else {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        } catch (IOException ex) {
            if (process.isAlive()) {
                logger.fatal(ThrowableUtils.getString(ex), ex);
            }
        }
    }

    /**
     * Waits for the process to terminate and for the stdout and stderr reader threads to finish their execution.
     *
     * @param process the Process to wait for
     * @param stdoutThread thread reading the process's stdout
     * @param stderrThread thread reading the process's stderr
     */
    private static void waitForProcessAndStreams(Process process, Thread stdoutThread, Thread stderrThread) {
        try {
            logger.info("before waiting: " + process);
            process.waitFor();
            logger.info("after waiting: " + process);
            stdoutThread.join();
            stderrThread.join();
            logger.info("after joining: " + process);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            logger.fatal(ThrowableUtils.getString(ex), ex);
        }
    }

}
