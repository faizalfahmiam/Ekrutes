package m0.h.c;

import java.io.IOException;
import java.io.StringWriter;
import m0.h.c.a0.z.o;
import m0.h.c.c0.c;

public abstract class n {
    public s f() {
        if (this instanceof s) {
            return (s) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            c cVar = new c(stringWriter);
            cVar.k = true;
            o.X.b(cVar, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
