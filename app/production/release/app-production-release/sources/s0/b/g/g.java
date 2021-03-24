package s0.b.g;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import s0.h.j.q;
import s0.h.j.r;
import s0.h.j.s;

public class g {
    public final ArrayList<q> a = new ArrayList<>();
    public long b = -1;
    public Interpolator c;
    public r d;
    public boolean e;
    public final s f = new a();

    public class a extends s {
        public boolean a = false;
        public int b = 0;

        public a() {
        }

        @Override // s0.h.j.r
        public void b(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == g.this.a.size()) {
                r rVar = g.this.d;
                if (rVar != null) {
                    rVar.b(null);
                }
                this.b = 0;
                this.a = false;
                g.this.e = false;
            }
        }

        @Override // s0.h.j.r, s0.h.j.s
        public void c(View view) {
            if (!this.a) {
                this.a = true;
                r rVar = g.this.d;
                if (rVar != null) {
                    rVar.c(null);
                }
            }
        }
    }

    public void a() {
        if (this.e) {
            Iterator<q> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.e = false;
        }
    }

    public void b() {
        View view;
        if (!this.e) {
            Iterator<q> it = this.a.iterator();
            while (it.hasNext()) {
                q next = it.next();
                long j = this.b;
                if (j >= 0) {
                    next.c(j);
                }
                Interpolator interpolator = this.c;
                if (!(interpolator == null || (view = next.a.get()) == null)) {
                    view.animate().setInterpolator(interpolator);
                }
                if (this.d != null) {
                    next.d(this.f);
                }
                View view2 = next.a.get();
                if (view2 != null) {
                    view2.animate().start();
                }
            }
            this.e = true;
        }
    }
}
