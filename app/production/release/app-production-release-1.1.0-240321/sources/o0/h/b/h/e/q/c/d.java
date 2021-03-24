package o0.h.b.h.e.q.c;

import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o0.b.a.a.a;
import o0.h.b.h.e.b;
import o0.h.b.h.e.q.c.c;

public class d implements c {
    public final File a;
    public final File[] b;
    public final Map<String, String> c;

    public d(File file, Map<String, String> map) {
        this.a = file;
        this.b = new File[]{file};
        this.c = new HashMap(map);
    }

    @Override // o0.h.b.h.e.q.c.c
    public c.a b() {
        return c.a.JAVA;
    }

    @Override // o0.h.b.h.e.q.c.c
    public Map<String, String> c() {
        return Collections.unmodifiableMap(this.c);
    }

    @Override // o0.h.b.h.e.q.c.c
    public File[] d() {
        return this.b;
    }

    @Override // o0.h.b.h.e.q.c.c
    public String e() {
        return this.a.getName();
    }

    @Override // o0.h.b.h.e.q.c.c
    public String f() {
        String e = e();
        return e.substring(0, e.lastIndexOf(46));
    }

    @Override // o0.h.b.h.e.q.c.c
    public File g() {
        return this.a;
    }

    @Override // o0.h.b.h.e.q.c.c
    public void remove() {
        b bVar = b.a;
        StringBuilder s = a.s("Removing report at ");
        s.append(this.a.getPath());
        bVar.b(s.toString());
        this.a.delete();
    }
}
