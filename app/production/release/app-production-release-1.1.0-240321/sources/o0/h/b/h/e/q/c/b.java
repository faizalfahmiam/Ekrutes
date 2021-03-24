package o0.h.b.h.e.q.c;

import java.io.File;
import java.util.Map;
import o0.b.a.a.a;
import o0.h.b.h.e.q.c.c;

public class b implements c {
    public final File a;

    public b(File file) {
        this.a = file;
    }

    @Override // o0.h.b.h.e.q.c.c
    public c.a b() {
        return c.a.NATIVE;
    }

    @Override // o0.h.b.h.e.q.c.c
    public Map<String, String> c() {
        return null;
    }

    @Override // o0.h.b.h.e.q.c.c
    public File[] d() {
        return this.a.listFiles();
    }

    @Override // o0.h.b.h.e.q.c.c
    public String e() {
        return null;
    }

    @Override // o0.h.b.h.e.q.c.c
    public String f() {
        return this.a.getName();
    }

    @Override // o0.h.b.h.e.q.c.c
    public File g() {
        return null;
    }

    @Override // o0.h.b.h.e.q.c.c
    public void remove() {
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        File[] d = d();
        for (File file : d) {
            StringBuilder s = a.s("Removing native report file at ");
            s.append(file.getPath());
            bVar.b(s.toString());
            file.delete();
        }
        StringBuilder s2 = a.s("Removing native report directory at ");
        s2.append(this.a);
        bVar.b(s2.toString());
        this.a.delete();
    }
}
