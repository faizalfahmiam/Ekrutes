package m0.d.a.p.h;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import m0.b.a.a.a;
import m0.d.a.p.b;
import m0.d.a.p.g;
import m0.d.a.r.j;

public abstract class c<T> implements h<T> {
    public final int f;
    public final int g;
    public b h;

    public c() {
        if (j.i(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION)) {
            this.f = RecyclerView.UNDEFINED_DURATION;
            this.g = RecyclerView.UNDEFINED_DURATION;
            return;
        }
        throw new IllegalArgumentException(a.d("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", RecyclerView.UNDEFINED_DURATION, " and height: ", RecyclerView.UNDEFINED_DURATION));
    }

    @Override // m0.d.a.p.h.h
    public final void a(g gVar) {
    }

    @Override // m0.d.a.p.h.h
    public void c(Drawable drawable) {
    }

    @Override // m0.d.a.m.i
    public void d() {
    }

    @Override // m0.d.a.p.h.h
    public void e(Drawable drawable) {
    }

    @Override // m0.d.a.p.h.h
    public final b f() {
        return this.h;
    }

    @Override // m0.d.a.p.h.h
    public final void h(g gVar) {
        ((g) gVar).e(this.f, this.g);
    }

    @Override // m0.d.a.m.i
    public void i() {
    }

    @Override // m0.d.a.p.h.h
    public final void j(b bVar) {
        this.h = bVar;
    }

    @Override // m0.d.a.m.i
    public void k() {
    }
}
