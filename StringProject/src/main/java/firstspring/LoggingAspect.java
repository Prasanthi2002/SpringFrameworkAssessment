package firstspring;

public class LoggingAspect {
    public void logBeforeMethodExecution() {
        System.out.println("[LOG] Method execution started...");
    }

    public void logAfterMethodReturn() {
        System.out.println("[LOG] Method executed successfully!");
    }

    public void logAfterException(Throwable ex) {
        System.out.println("[LOG] Exception occurred: " + ex.getMessage());
    }
}