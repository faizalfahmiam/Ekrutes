package u0.o;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import u0.o.e;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface q {
    e.a value();
}
