package a1.l0.e;

import a1.l0.c;
import a1.l0.e.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p0.z.c.i;

public final class b {
    public boolean a;
    public a b;
    public final List<a> c;
    public boolean d;
    public final c e;
    public final String f;

    public b(c cVar, String str) {
        if (str != null) {
            this.e = cVar;
            this.f = str;
            this.c = new ArrayList();
            return;
        }
        i.f("name");
        throw null;
    }

    public static /* synthetic */ void d(b bVar, a aVar, long j, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        bVar.c(aVar, j);
    }

    public final void a() {
        byte[] bArr = c.a;
        synchronized (this.e) {
            if (b()) {
                this.e.e(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.b;
        if (aVar != null) {
            if (aVar == null) {
                i.e();
                throw null;
            } else if (aVar.d) {
                this.d = true;
            }
        }
        boolean z = false;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            if (this.c.get(size).d) {
                a aVar2 = this.c.get(size);
                c.b bVar = c.j;
                if (c.i.isLoggable(Level.FINE)) {
                    p0.a.a.a.u0.m.o1.c.b(aVar2, this, "canceled");
                }
                this.c.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(a aVar, long j) {
        if (aVar != null) {
            synchronized (this.e) {
                if (!this.a) {
                    if (e(aVar, j, false)) {
                        this.e.e(this);
                    }
                } else if (aVar.d) {
                    c.b bVar = c.j;
                    if (c.i.isLoggable(Level.FINE)) {
                        p0.a.a.a.u0.m.o1.c.b(aVar, this, "schedule canceled (queue is shutdown)");
                    }
                } else {
                    c.b bVar2 = c.j;
                    if (c.i.isLoggable(Level.FINE)) {
                        p0.a.a.a.u0.m.o1.c.b(aVar, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
            }
        } else {
            i.f("task");
            throw null;
        }
    }

    public final boolean e(a aVar, long j, boolean z) {
        StringBuilder sb;
        String str;
        b bVar = aVar.a;
        if (bVar != this) {
            if (bVar == null) {
                aVar.a = this;
            } else {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
        }
        long c2 = this.e.g.c();
        long j2 = c2 + j;
        int indexOf = this.c.indexOf(aVar);
        if (indexOf != -1) {
            if (aVar.b <= j2) {
                c.b bVar2 = c.j;
                if (c.i.isLoggable(Level.FINE)) {
                    p0.a.a.a.u0.m.o1.c.b(aVar, this, "already scheduled");
                }
                return false;
            }
            this.c.remove(indexOf);
        }
        aVar.b = j2;
        c.b bVar3 = c.j;
        if (c.i.isLoggable(Level.FINE)) {
            if (z) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(p0.a.a.a.u0.m.o1.c.B(j2 - c2));
            p0.a.a.a.u0.m.o1.c.b(aVar, this, sb.toString());
        }
        Iterator<a> it = this.c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().b - c2 > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = this.c.size();
        }
        this.c.add(i, aVar);
        if (i == 0) {
            return true;
        }
        return false;
    }

    public final void f() {
        byte[] bArr = a1.l0.c.a;
        synchronized (this.e) {
            this.a = true;
            if (b()) {
                this.e.e(this);
            }
        }
    }

    public String toString() {
        return this.f;
    }
}
