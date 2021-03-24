package o0.d.a.p.h;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import o0.b.a.a.a;
import o0.d.a.p.b;
import o0.d.a.p.g;
import o0.d.a.r.j;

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

    @Override // o0.d.a.p.h.h
    public final void a(g gVar) {
    }

    @Override // o0.d.a.p.h.h
    public void c(Drawable drawable) {
    }

    @Override // o0.d.a.m.i
    public void d() {
    }

    @Override // o0.d.a.p.h.h
    public void e(Drawable drawable) {
    }

    @Override // o0.d.a.p.h.h
    public final b f() {
        return this.h;
    }

    @Override // o0.d.a.p.h.h
    public final void h(g gVar) {
        ((g) gVar).e(this.f, this.g);
    }

    @Override // o0.d.a.m.i
    public void i() {
    }

    @Override // o0.d.a.p.h.h
    public final void j(b bVar) {
        this.h = bVar;
    }

    @Override // o0.d.a.m.i
    public void k() {
    }
}
