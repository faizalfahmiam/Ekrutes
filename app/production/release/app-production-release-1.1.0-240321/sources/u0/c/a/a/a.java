package u0.c.a.a;

import java.util.concurrent.Executor;

public class a extends c {
    public static volatile a c;
    public static final Executor d = new ExecutorC0221a();
    public c a;
    public c b;

    /* renamed from: u0.c.a.a.a$a  reason: collision with other inner class name */
    public static class ExecutorC0221a implements Executor {
        public void execute(Runnable runnable) {
            a.d().a.a(runnable);
        }
    }

    public a() {
        b bVar = new b();
        this.b = bVar;
        this.a = bVar;
    }

    public static a d() {
        if (c != null) {
            return c;
        }
        synchronized (a.class) {
            if (c == null) {
                c = new a();
            }
        }
        return c;
    }

    @Override // u0.c.a.a.c
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // u0.c.a.a.c
    public boolean b() {
        return this.a.b();
    }

    @Override // u0.c.a.a.c
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }
}
