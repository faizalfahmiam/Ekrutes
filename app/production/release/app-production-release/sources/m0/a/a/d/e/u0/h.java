package m0.a.a.d.e.u0;

import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class h<T> implements p<a> {
    public final /* synthetic */ ProfileBahasaActivity a;

    public h(ProfileBahasaActivity profileBahasaActivity) {
        this.a = profileBahasaActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                ProfileBahasaActivity profileBahasaActivity = this.a;
                String string = profileBahasaActivity.getString(2131886296);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(profileBahasaActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
