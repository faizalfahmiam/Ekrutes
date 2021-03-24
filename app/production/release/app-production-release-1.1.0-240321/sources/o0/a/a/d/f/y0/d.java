package o0.a.a.d.f.y0;

import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.KelolaKeahlianActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class d<T> implements p<a> {
    public final /* synthetic */ KelolaKeahlianActivity a;

    public d(KelolaKeahlianActivity kelolaKeahlianActivity) {
        this.a = kelolaKeahlianActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                KelolaKeahlianActivity kelolaKeahlianActivity = this.a;
                String string = kelolaKeahlianActivity.getString(R.string.str_menuunggu);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(kelolaKeahlianActivity, string);
            } else if (ordinal == 1) {
                f.c();
                this.a.finish();
            } else if (ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
