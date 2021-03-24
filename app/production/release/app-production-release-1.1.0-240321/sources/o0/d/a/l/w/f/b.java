package o0.d.a.l.w.f;

import java.io.File;
import java.util.Objects;
import o0.d.a.l.u.w;

/* JADX WARN: Incorrect class signature, class is equals to this class: Lo0/d/a/l/w/f/b<Ljava/io/File;>; */
public class b implements w {
    public final T f;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.io.File */
    /* JADX WARN: Multi-variable type inference failed */
    public b(File file) {
        Objects.requireNonNull(file, "Argument must not be null");
        this.f = file;
    }

    @Override // o0.d.a.l.u.w
    public final /* bridge */ /* synthetic */ int b() {
        return 1;
    }

    @Override // o0.d.a.l.u.w
    public Class c() {
        return this.f.getClass();
    }

    @Override // o0.d.a.l.u.w
    public void d() {
    }

    @Override // o0.d.a.l.u.w
    public final Object get() {
        return this.f;
    }
}
