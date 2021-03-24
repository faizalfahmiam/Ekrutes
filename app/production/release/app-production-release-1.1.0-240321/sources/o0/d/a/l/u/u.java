package o0.d.a.l.u;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import o0.b.a.a.a;
import o0.d.a.l.o;
import o0.d.a.l.t.e;
import o0.d.a.l.u.j;
import u0.h.i.c;

public class u<Data, ResourceType, Transcode> {
    public final c<List<Throwable>> a;
    public final List<? extends j<Data, ResourceType, Transcode>> b;
    public final String c;

    public u(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<j<Data, ResourceType, Transcode>> list, c<List<Throwable>> cVar) {
        this.a = cVar;
        if (!list.isEmpty()) {
            this.b = list;
            StringBuilder s = a.s("Failed LoadPath{");
            s.append(cls.getSimpleName());
            s.append("->");
            s.append(cls2.getSimpleName());
            s.append("->");
            s.append(cls3.getSimpleName());
            s.append("}");
            this.c = s.toString();
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public w<Transcode> a(e<Data> eVar, o oVar, int i, int i2, j.a<ResourceType> aVar) {
        List<Throwable> b2 = this.a.b();
        Objects.requireNonNull(b2, "Argument must not be null");
        List<Throwable> list = b2;
        try {
            int size = this.b.size();
            w<Transcode> wVar = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    wVar = ((j) this.b.get(i3)).a(eVar, i, i2, oVar, aVar);
                } catch (r e) {
                    list.add(e);
                }
                if (wVar != null) {
                    break;
                }
            }
            if (wVar != null) {
                return wVar;
            }
            throw new r(this.c, new ArrayList(list));
        } finally {
            this.a.a(list);
        }
    }

    public String toString() {
        StringBuilder s = a.s("LoadPath{decodePaths=");
        s.append(Arrays.toString(this.b.toArray()));
        s.append('}');
        return s.toString();
    }
}
