package o0.h.b.m;

import android.os.Bundle;
import java.io.IOException;
import java.util.Objects;
import o0.h.a.b.h.i;

public final /* synthetic */ class c1 implements Runnable {
    public final d1 f;
    public final String g;
    public final String h;
    public final String i;
    public final Bundle j;
    public final i k;

    public c1(d1 d1Var, String str, String str2, String str3, Bundle bundle, i iVar) {
        this.f = d1Var;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = bundle;
        this.k = iVar;
    }

    public final void run() {
        d1 d1Var = this.f;
        String str = this.g;
        String str2 = this.h;
        String str3 = this.i;
        Bundle bundle = this.j;
        i iVar = this.k;
        Objects.requireNonNull(d1Var);
        try {
            d1Var.b(str, str2, str3, bundle);
            iVar.a.p(d1Var.c.a(bundle));
        } catch (IOException e) {
            iVar.a.o(e);
        }
    }
}
