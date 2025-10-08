import java.lang.annotation.*;

@Repeatable(Roles.class)
@interface Role { String value(); }

@Retention(RetentionPolicy.RUNTIME)
@interface Roles { Role[] value(); }

@Role("admin")
@Role("user")
class Person {}

public class code2 {
    public static void main(String[] args) {
        Roles r = Person.class.getAnnotation(Roles.class);
        if(r != null) {
            for(Role ro : r.value()) {
                System.out.println(ro.value());
            }
        } else {
            for(Role ro : Person.class.getAnnotationsByType(Role.class)) {
                System.out.println(ro.value());
            }
        }
    }
}