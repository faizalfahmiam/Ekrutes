package m0.a.a.d.e.z0;

import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.KelolaPendidikanActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class b<T> implements p<a> {
    public final /* synthetic */ KelolaPendidikanActivity a;

    public b(KelolaPendidikanActivity kelolaPendidikanActivity) {
        this.a = kelolaPendidikanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    this.a.finish();
                } else if (!(ordinal == 2 || ordinal == 4)) {
                    return;
                }
                f.c();
                return;
            }
            KelolaPendidikanActivity kelolaPendidikanActivity = this.a;
            String string = kelolaPendidikanActivity.getString(2131886296);
            i.b(string, "getString(R.string.str_menuunggu)");
            f.f(kelolaPendidikanActivity, string);
        }
    }
}
