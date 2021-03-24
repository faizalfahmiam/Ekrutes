package u0.o;

import android.os.Handler;
import u0.o.e;
import u0.o.t;

public class r implements j {
    public static final r n = new r();
    public int f = 0;
    public int g = 0;
    public boolean h = true;
    public boolean i = true;
    public Handler j;
    public final k k = new k(this);
    public Runnable l = new a();
    public t.a m = new b();

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            r rVar = r.this;
            if (rVar.g == 0) {
                rVar.h = true;
                rVar.k.d(e.a.ON_PAUSE);
            }
            r rVar2 = r.this;
            if (rVar2.f == 0 && rVar2.h) {
                rVar2.k.d(e.a.ON_STOP);
                rVar2.i = true;
            }
        }
    }

    public class b implements t.a {
        public b() {
        }
    }

    @Override // u0.o.j
    public e a() {
        return this.k;
    }

    public void b() {
        int i2 = this.g + 1;
        this.g = i2;
        if (i2 != 1) {
            return;
        }
        if (this.h) {
            this.k.d(e.a.ON_RESUME);
            this.h = false;
            return;
        }
        this.j.removeCallbacks(this.l);
    }

    public void e() {
        int i2 = this.f + 1;
        this.f = i2;
        if (i2 == 1 && this.i) {
            this.k.d(e.a.ON_START);
            this.i = false;
        }
    }
}
