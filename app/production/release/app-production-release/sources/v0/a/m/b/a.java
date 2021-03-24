package v0.a.m.b;

public final class a {
    public static final Runnable a = new c();
    public static final v0.a.l.a b = new C0245a();
    public static final v0.a.l.b<Object> c = new b();
    public static final v0.a.l.b<Throwable> d = new d();

    /* renamed from: v0.a.m.b.a$a  reason: collision with other inner class name */
    public static final class C0245a implements v0.a.l.a {
        public String toString() {
            return "EmptyAction";
        }
    }

    public static final class b implements v0.a.l.b<Object> {
        @Override // v0.a.l.b
        public void a(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class c implements Runnable {
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class d implements v0.a.l.b<Throwable> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // v0.a.l.b
        public void a(Throwable th) {
            m0.k.a.a.l2(new v0.a.k.b(th));
        }
    }
}
