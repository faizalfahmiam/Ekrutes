package o0.a.a.e.h;

import u0.b.c.h;

public abstract class f extends h {
    @Override // u0.b.c.h, android.app.Activity
    public void setContentView(int i) {
        r().u(i);
        x();
    }

    @Override // u0.b.c.h
    public boolean w() {
        onBackPressed();
        return super.w();
    }

    public abstract void x();
}
