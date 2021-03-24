package m0.d.a.l.u;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import m0.d.a.l.o;
import m0.d.a.l.q;
import m0.d.a.l.w.h.e;
import s0.h.i.c;

public class j<DataType, ResourceType, Transcode> {
    public final Class<DataType> a;
    public final List<? extends q<DataType, ResourceType>> b;
    public final e<ResourceType, Transcode> c;
    public final c<List<Throwable>> d;
    public final String e;

    public interface a<ResourceType> {
    }

    public j(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends q<DataType, ResourceType>> list, e<ResourceType, Transcode> eVar, c<List<Throwable>> cVar) {
        this.a = cls;
        this.b = list;
        this.c = eVar;
        this.d = cVar;
        StringBuilder s = m0.b.a.a.a.s("Failed DecodePath{");
        s.append(cls.getSimpleName());
        s.append("->");
        s.append(cls2.getSimpleName());
        s.append("->");
        s.append(cls3.getSimpleName());
        s.append("}");
        this.e = s.toString();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [m0.d.a.l.u.w] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0.d.a.l.u.w<Transcode> a(m0.d.a.l.t.e<DataType> r11, int r12, int r13, m0.d.a.l.o r14, m0.d.a.l.u.j.a<ResourceType> r15) {
        /*
        // Method dump skipped, instructions count: 293
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.a.l.u.j.a(m0.d.a.l.t.e, int, int, m0.d.a.l.o, m0.d.a.l.u.j$a):m0.d.a.l.u.w");
    }

    public final w<ResourceType> b(m0.d.a.l.t.e<DataType> eVar, int i, int i2, o oVar, List<Throwable> list) {
        int size = this.b.size();
        w<ResourceType> wVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = (q) this.b.get(i3);
            try {
                if (qVar.b(eVar.a(), oVar)) {
                    wVar = qVar.a(eVar.a(), i, i2, oVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + qVar, e2);
                }
                list.add(e2);
            }
            if (wVar != null) {
                break;
            }
        }
        if (wVar != null) {
            return wVar;
        }
        throw new r(this.e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("DecodePath{ dataClass=");
        s.append(this.a);
        s.append(", decoders=");
        s.append(this.b);
        s.append(", transcoder=");
        s.append(this.c);
        s.append('}');
        return s.toString();
    }
}
