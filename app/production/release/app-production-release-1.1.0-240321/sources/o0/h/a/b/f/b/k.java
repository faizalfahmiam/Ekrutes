package o0.h.a.b.f.b;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Objects;
import o0.g.a.a.c;

public final class k {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final m f;

    public k(a5 a5Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        m mVar;
        c.e(str2);
        c.e(str3);
        this.a = str2;
        this.b = str3;
        this.c = TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            a5Var.j().i.b("Event created with reverse previous/current timestamps. appId", w3.s(str2));
        }
        if (!bundle.isEmpty()) {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    a5Var.j().f.a("Param name can't be null");
                } else {
                    Object C = a5Var.t().C(next, bundle2.get(next));
                    if (C == null) {
                        a5Var.j().i.b("Param value can't be null", a5Var.u().x(next));
                    } else {
                        a5Var.t().H(bundle2, next, C);
                    }
                }
                it.remove();
            }
            mVar = new m(bundle2);
        } else {
            mVar = new m(new Bundle());
        }
        this.f = mVar;
    }

    public final k a(a5 a5Var, long j) {
        return new k(a5Var, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String valueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(valueOf.length() + String.valueOf(str2).length() + String.valueOf(str).length() + 33);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(valueOf);
        sb.append('}');
        return sb.toString();
    }

    public k(a5 a5Var, String str, String str2, String str3, long j, long j2, m mVar) {
        c.e(str2);
        c.e(str3);
        Objects.requireNonNull(mVar, "null reference");
        this.a = str2;
        this.b = str3;
        this.c = TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            a5Var.j().i.c("Event created with reverse previous/current timestamps. appId, name", w3.s(str2), w3.s(str3));
        }
        this.f = mVar;
    }
}
