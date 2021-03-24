package o0.a.a.d.f.u0;

import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class h<T> implements p<a> {
    public final /* synthetic */ ProfileBahasaActivity a;

    public h(ProfileBahasaActivity profileBahasaActivity) {
        this.a = profileBahasaActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                ProfileBahasaActivity profileBahasaActivity = this.a;
                String string = profileBahasaActivity.getString(R.string.str_menuunggu);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(profileBahasaActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
