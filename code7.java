import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface LogTime {}

class LoggingExample {
    @LogTime
    public void execute() {
        for(int i = 0; i < 100000; i++);
    }
}

public class code7 {
    public static void main(String[] args) throws Exception {
        LoggingExample obj = new LoggingExample();
        for(Method m : LoggingExample.class.getDeclaredMethods()) {
            if(m.isAnnotationPresent(LogTime.class)) {
                long start = System.nanoTime();
                m.invoke(obj);
                long end = System.nanoTime();
                System.out.println(end - start);
            }
        }
    }
}