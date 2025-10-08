import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface TestMethod {}

class TestClass {
    @TestMethod
    public void display() { System.out.println("Display called"); }
}

public class code6 {
    public static void main(String[] args) throws Exception {
        TestClass obj = new TestClass();
        for(Method m : TestClass.class.getDeclaredMethods()) {
            if(m.isAnnotationPresent(TestMethod.class)) {
                m.invoke(obj);
            }
        }
    }
}