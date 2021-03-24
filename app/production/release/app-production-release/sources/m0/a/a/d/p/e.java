package m0.a.a.d.p;

import com.csdev.ekrutes.industriui.undangantes.UndanganTesActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class e<T> implements p<a> {
    public final /* synthetic */ UndanganTesActivity a;

    public e(UndanganTesActivity undanganTesActivity) {
        this.a = undanganTesActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                UndanganTesActivity undanganTesActivity = this.a;
                String string = undanganTesActivity.getString(2131886296);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(undanganTesActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
