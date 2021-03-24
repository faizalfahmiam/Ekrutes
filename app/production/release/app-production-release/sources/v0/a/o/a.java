package v0.a.o;

import java.util.concurrent.Callable;
import v0.a.m.g.i;
import v0.a.m.g.j;

public final class a {
    public static final v0.a.g a = m0.k.a.a.u(new b());
    public static final v0.a.g b = m0.k.a.a.u(new c());

    /* renamed from: v0.a.o.a$a  reason: collision with other inner class name */
    public static final class C0250a {
        public static final v0.a.g a = new v0.a.m.g.a();
    }

    public static final class b implements Callable<v0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public v0.a.g call() {
            return C0250a.a;
        }
    }

    public static final class c implements Callable<v0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public v0.a.g call() {
            return d.a;
        }
    }

    public static final class d {
        public static final v0.a.g a = new v0.a.m.g.b();
    }

    public static final class e {
        public static final v0.a.g a = new v0.a.m.g.c();
    }

    public static final class f implements Callable<v0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public v0.a.g call() {
            return e.a;
        }
    }

    public static final class g {
        public static final v0.a.g a = new i();
    }

    public static final class h implements Callable<v0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public v0.a.g call() {
            return g.a;
        }
    }

    static {
        m0.k.a.a.u(new h());
        j jVar = j.a;
        j jVar2 = j.a;
        m0.k.a.a.u(new f());
    }
}
