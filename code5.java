import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface JsonField { String name(); }

class Employee {
    @JsonField(name = "emp_name")
    String name = "Yusuf Khan";
}

public class code5 {
    public static void main(String[] args) throws Exception {
        Employee emp = new Employee();
        for(Field f : Employee.class.getDeclaredFields()) {
            if(f.isAnnotationPresent(JsonField.class)) {
                JsonField jf = f.getAnnotation(JsonField.class);
                System.out.print(jf.name() + "=");
                System.out.println(f.get(emp));
            }
        }
    }
}