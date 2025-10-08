import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface AuthorInfo { String author(); String version(); }

@AuthorInfo(author = "Yusuf", version = "7.0")
class ExampleClass {}

public class code4 {
    public static void main(String[] args) {
        AuthorInfo info = ExampleClass.class.getAnnotation(AuthorInfo.class);
        System.out.println(info.author());
        System.out.println(info.version());
    }
}