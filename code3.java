import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MinLength { int value(); }

class Data {
    @MinLength(6)
    String password;
    Data(String password) { this.password = password; }
}

public class code3 {
    public static void main(String[] args) throws Exception {
        Data d = new Data("pass12");
        for(Field f : Data.class.getDeclaredFields()) {
            if(f.isAnnotationPresent(MinLength.class)) {
                MinLength m = f.getAnnotation(MinLength.class);
                String val = (String)f.get(d);
                System.out.println(val.length() >= m.value());
            }
        }
    }
}