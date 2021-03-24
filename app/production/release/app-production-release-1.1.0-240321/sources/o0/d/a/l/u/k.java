package o0.d.a.l.u;

public abstract class k {
    public static final k a = new a();
    public static final k b = new b();
    public static final k c = new c();

    public class a extends k {
        @Override // o0.d.a.l.u.k
        public boolean a() {
            return false;
        }

        @Override // o0.d.a.l.u.k
        public boolean b() {
            return false;
        }

        @Override // o0.d.a.l.u.k
        public boolean c(o0.d.a.l.a aVar) {
            return false;
        }

        @Override // o0.d.a.l.u.k
        public boolean d(boolean z, o0.d.a.l.a aVar, o0.d.a.l.c cVar) {
            return false;
        }
    }

    public class b extends k {
        @Override // o0.d.a.l.u.k
        public boolean a() {
            return true;
        }

        @Override // o0.d.a.l.u.k
        public boolean b() {
            return false;
        }

        @Override // o0.d.a.l.u.k
        public boolean c(o0.d.a.l.a aVar) {
            return (aVar == o0.d.a.l.a.DATA_DISK_CACHE || aVar == o0.d.a.l.a.MEMORY_CACHE) ? false : true;
        }

        @Override // o0.d.a.l.u.k
        public boolean d(boolean z, o0.d.a.l.a aVar, o0.d.a.l.c cVar) {
            return false;
        }
    }

    public class c extends k {
        @Override // o0.d.a.l.u.k
        public boolean a() {
            return true;
        }

        @Override // o0.d.a.l.u.k
        public boolean b() {
            return true;
        }

        @Override // o0.d.a.l.u.k
        public boolean c(o0.d.a.l.a aVar) {
            return aVar == o0.d.a.l.a.REMOTE;
        }

        @Override // o0.d.a.l.u.k
        public boolean d(boolean z, o0.d.a.l.a aVar, o0.d.a.l.c cVar) {
            return ((z && aVar == o0.d.a.l.a.DATA_DISK_CACHE) || aVar == o0.d.a.l.a.LOCAL) && cVar == o0.d.a.l.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(o0.d.a.l.a aVar);

    public abstract boolean d(boolean z, o0.d.a.l.a aVar, o0.d.a.l.c cVar);
}
