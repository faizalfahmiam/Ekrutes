package x0.a.o;

import java.util.concurrent.Callable;
import x0.a.m.g.i;
import x0.a.m.g.j;

public final class a {
    public static final x0.a.g a = o0.k.a.a.u(new b());
    public static final x0.a.g b = o0.k.a.a.u(new c());

    /* renamed from: x0.a.o.a$a  reason: collision with other inner class name */
    public static final class C0264a {
        public static final x0.a.g a = new x0.a.m.g.a();
    }

    public static final class b implements Callable<x0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public x0.a.g call() {
            return C0264a.a;
        }
    }

    public static final class c implements Callable<x0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public x0.a.g call() {
            return d.a;
        }
    }

    public static final class d {
        public static final x0.a.g a = new x0.a.m.g.b();
    }

    public static final class e {
        public static final x0.a.g a = new x0.a.m.g.c();
    }

    public static final class f implements Callable<x0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public x0.a.g call() {
            return e.a;
        }
    }

    public static final class g {
        public static final x0.a.g a = new i();
    }

    public static final class h implements Callable<x0.a.g> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public x0.a.g call() {
            return g.a;
        }
    }

    static {
        o0.k.a.a.u(new h());
        j jVar = j.a;
        j jVar2 = j.a;
        o0.k.a.a.u(new f());
    }
}
