package m0.a.a.e.h;

import s0.b.c.h;

public abstract class f extends h {
    @Override // s0.b.c.h, android.app.Activity
    public void setContentView(int i) {
        r().u(i);
        x();
    }

    @Override // s0.b.c.h
    public boolean w() {
        onBackPressed();
        return super.w();
    }

    public abstract void x();
}
