package s0.p.a;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;
import s0.e.i;
import s0.h.b.c;
import s0.o.j;
import s0.o.o;
import s0.o.p;
import s0.o.v;
import s0.o.w;
import s0.o.x;

public class b extends a {
    public final j a;
    public final C0226b b;

    public static class a<D> extends o<D> {
        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void f() {
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: s0.o.p<? super D> */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void g(p<? super D> pVar) {
            super.g(pVar);
        }

        @Override // androidx.lifecycle.LiveData, s0.o.o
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

    /* renamed from: s0.p.a.b$b  reason: collision with other inner class name */
    public static class C0226b extends v {
        public static final w.a d = new a();
        public i<a> c = new i<>(10);

        /* renamed from: s0.p.a.b$b$a */
        public static class a implements w.a {
            @Override // s0.o.w.a
            public <T extends v> T a(Class<T> cls) {
                return new C0226b();
            }
        }

        @Override // s0.o.v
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
        w.a aVar = C0226b.d;
        String canonicalName = C0226b.class.getCanonicalName();
        if (canonicalName != null) {
            String h = m0.b.a.a.a.h("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
            v vVar = xVar.a.get(h);
            if (!C0226b.class.isInstance(vVar)) {
                vVar = aVar instanceof w.b ? ((w.b) aVar).c(h, C0226b.class) : ((C0226b.a) aVar).a(C0226b.class);
                v put = xVar.a.put(h, vVar);
                if (put != null) {
                    put.g();
                }
            } else if (aVar instanceof w.c) {
                ((w.c) aVar).b(vVar);
            }
            this.b = (C0226b) vVar;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // s0.p.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0226b bVar = this.b;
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
