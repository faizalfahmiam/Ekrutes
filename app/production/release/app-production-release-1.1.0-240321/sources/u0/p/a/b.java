package u0.p.a;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;
import u0.e.i;
import u0.h.b.c;
import u0.o.j;
import u0.o.o;
import u0.o.p;
import u0.o.v;
import u0.o.w;
import u0.o.x;

public class b extends a {
    public final j a;
    public final C0240b b;

    public static class a<D> extends o<D> {
        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void f() {
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: u0.o.p<? super D> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void g(p<? super D> pVar) {
            super.g(pVar);
        }

        @Override // androidx.lifecycle.LiveData, u0.o.o
        public void h(D d) {
            super.h(d);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            c.c(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: u0.p.a.b$b  reason: collision with other inner class name */
    public static class C0240b extends v {
        public static final w.a d = new a();
        public i<a> c = new i<>(10);

        /* renamed from: u0.p.a.b$b$a */
        public static class a implements w.a {
            @Override // u0.o.w.a
            public <T extends v> T a(Class<T> cls) {
                return new C0240b();
            }
        }

        @Override // u0.o.v
        public void g() {
            if (this.c.o() <= 0) {
                i<a> iVar = this.c;
                int i = iVar.i;
                Object[] objArr = iVar.h;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                iVar.i = 0;
                iVar.f = false;
                return;
            }
            Objects.requireNonNull(this.c.p(0));
            throw null;
        }
    }

    public b(j jVar, x xVar) {
        this.a = jVar;
        w.a aVar = C0240b.d;
        String canonicalName = C0240b.class.getCanonicalName();
        if (canonicalName != null) {
            String h = o0.b.a.a.a.h("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            v vVar = xVar.a.get(h);
            if (!C0240b.class.isInstance(vVar)) {
                vVar = aVar instanceof w.b ? ((w.b) aVar).c(h, C0240b.class) : ((C0240b.a) aVar).a(C0240b.class);
                v put = xVar.a.put(h, vVar);
                if (put != null) {
                    put.g();
                }
            } else if (aVar instanceof w.c) {
                ((w.c) aVar).b(vVar);
            }
            this.b = (C0240b) vVar;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // u0.p.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0240b bVar = this.b;
        if (bVar.c.o() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            if (bVar.c.o() > 0) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(bVar.c.k(0));
                printWriter.print(": ");
                printWriter.println(bVar.c.p(0).toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println((Object) null);
                throw null;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        c.c(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
