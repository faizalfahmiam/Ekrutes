package s0.o;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import s0.o.e;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface q {
    e.a value();
}
