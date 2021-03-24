package m0.a.a.d.b;

import com.csdev.ekrutes.industriui.daftartes.DaftarTesActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class e<T> implements p<a> {
    public final /* synthetic */ DaftarTesActivity a;

    public e(DaftarTesActivity daftarTesActivity) {
        this.a = daftarTesActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                DaftarTesActivity daftarTesActivity = this.a;
                String string = daftarTesActivity.getString(2131886296);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(daftarTesActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
