package a1.a.c.j;

import a1.a.c.a;
import a1.a.c.k.b;
import java.util.ArrayList;
import n0.d0.g;
import n0.v.f;
import n0.z.c.i;

public abstract class c<T> {
    public final a a;
    public final a1.a.c.h.a<T> b;

    public c(a aVar, a1.a.c.h.a<T> aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public T a(b bVar) {
        if (this.a.b.e(b.DEBUG)) {
            a1.a.c.k.c cVar = this.a.b;
            StringBuilder s = m0.b.a.a.a.s("| create instance for ");
            s.append(this.b);
            cVar.a(s.toString());
        }
        try {
            return this.b.d.h(bVar.b, bVar.a);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(e.toString());
            sb.append("\n\t");
            StackTraceElement[] stackTrace = e.getStackTrace();
            i.b(stackTrace, "e.stackTrace");
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                i.b(stackTraceElement, "it");
                String className = stackTraceElement.getClassName();
                i.b(className, "it.className");
                if (!(!g.c(className, "sun.reflect", false, 2))) {
                    break;
                }
                arrayList.add(stackTraceElement);
            }
            sb.append(f.x(arrayList, "\n\t", null, null, 0, null, null, 62));
            String sb2 = sb.toString();
            a1.a.c.k.c cVar2 = this.a.b;
            StringBuilder s2 = m0.b.a.a.a.s("Instance creation error : could not create instance for ");
            s2.append(this.b);
            s2.append(": ");
            s2.append(sb2);
            cVar2.c(s2.toString());
            StringBuilder s3 = m0.b.a.a.a.s("Could not create instance for ");
            s3.append(this.b);
            throw new a1.a.c.i.c(s3.toString(), e);
        }
    }

    public abstract T b(b bVar);
}
