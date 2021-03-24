package defpackage;

import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

/* renamed from: u  reason: default package */
/* compiled from: java-style lambda group */
public final class u<T> implements p<a> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public u(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public final void a(a aVar) {
        int i = this.a;
        if (i == 0) {
            a aVar2 = aVar;
            if (aVar2 != null) {
                int ordinal = aVar2.ordinal();
                if (ordinal == 0) {
                    DetailWawancaraActivity detailWawancaraActivity = (DetailWawancaraActivity) this.b;
                    String string = detailWawancaraActivity.getString(R.string.str_menuunggu);
                    i.b(string, "getString(R.string.str_menuunggu)");
                    f.f(detailWawancaraActivity, string);
                } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                    f.c();
                }
            }
        } else if (i == 1) {
            a aVar3 = aVar;
            if (aVar3 != null) {
                int ordinal2 = aVar3.ordinal();
                if (ordinal2 == 0) {
                    DetailWawancaraActivity detailWawancaraActivity2 = (DetailWawancaraActivity) this.b;
                    String string2 = detailWawancaraActivity2.getString(R.string.str_menuunggu);
                    i.b(string2, "getString(R.string.str_menuunggu)");
                    f.f(detailWawancaraActivity2, string2);
                } else if (ordinal2 == 1) {
                    f.c();
                    ((DetailWawancaraActivity) this.b).finish();
                } else if (ordinal2 == 2 || ordinal2 == 4) {
                    f.c();
                }
            }
        } else {
            throw null;
        }
    }
}
