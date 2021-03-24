package o0.h.b.j.i;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import o0.h.b.j.a;

public class d implements a {
    public final /* synthetic */ e a;

    public d(e eVar) {
        this.a = eVar;
    }

    public String a(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            b(obj, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public void b(Object obj, Writer writer) {
        e eVar = this.a;
        f fVar = new f(writer, eVar.a, eVar.b, eVar.c, eVar.d);
        fVar.g(obj, false);
        fVar.i();
        fVar.b.flush();
    }
}
