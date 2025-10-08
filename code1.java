import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@interface ValidateLength { int min(); int max(); }

class User {
    @ValidateLength(min = 3, max = 10)
    String username;
    User(String username) { this.username = username; }
}

public class code1 {
    public static void main(String[] args) throws Exception {
        User u1 = new User("abcde");
        User u2 = new User("ab");
        for(Field f : User.class.getDeclaredFields()) {
            if(f.isAnnotationPresent(ValidateLength.class)) {
                ValidateLength v = f.getAnnotation(ValidateLength.class);
                String val1 = (String)f.get(u1);
                String val2 = (String)f.get(u2);
                System.out.println(val1.length() >= v.min() && val1.length() <= v.max());
                System.out.println(val2.length() >= v.min() && val2.length() <= v.max());
            }
        }
    }
}