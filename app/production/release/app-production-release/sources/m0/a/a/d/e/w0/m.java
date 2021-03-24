package m0.a.a.d.e.w0;

import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class m<T> implements p<a> {
    public final /* synthetic */ ProfileEkspektasiActivity a;

    public m(ProfileEkspektasiActivity profileEkspektasiActivity) {
        this.a = profileEkspektasiActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                ProfileEkspektasiActivity profileEkspektasiActivity = this.a;
                String string = profileEkspektasiActivity.getString(2131886296);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(profileEkspektasiActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
