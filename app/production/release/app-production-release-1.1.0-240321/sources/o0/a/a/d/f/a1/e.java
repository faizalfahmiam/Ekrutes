package o0.a.a.d.f.a1;

import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class e<T> implements p<a> {
    public final /* synthetic */ KelolaPengalamanActivity a;

    public e(KelolaPengalamanActivity kelolaPengalamanActivity) {
        this.a = kelolaPengalamanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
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
            String string = kelolaPengalamanActivity.getString(R.string.str_menuunggu);
            i.b(string, "getString(R.string.str_menuunggu)");
            f.f(kelolaPengalamanActivity, string);
        }
    }
}
