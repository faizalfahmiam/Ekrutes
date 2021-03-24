package m0.a.a.d.e.a1;

import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class e<T> implements p<a> {
    public final /* synthetic */ KelolaPengalamanActivity a;

    public e(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.a = kelolaPengalamanActivity;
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
            KelolaPengalamanActivity kelolaPengalamanActivity = this.a;
            String string = kelolaPengalamanActivity.getString(2131886296);
            i.b(string, "getString(R.string.str_menuunggu)");
            f.f(kelolaPengalamanActivity, string);
        }
    }
}
