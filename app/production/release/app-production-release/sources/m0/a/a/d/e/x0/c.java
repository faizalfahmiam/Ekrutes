package m0.a.a.d.e.x0;

import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class c<T> implements p<a> {
    public final /* synthetic */ ProfileInformasiPribadiActivity a;

    public c(ProfileInformasiPribadiActivity profileInformasiPribadiActivity) {
        this.a = profileInformasiPribadiActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    ProfileInformasiPribadiActivity profileInformasiPribadiActivity = this.a;
                    int i = ProfileInformasiPribadiActivity.H;
                    profileInformasiPribadiActivity.z().m();
                } else if (!(ordinal == 2 || ordinal == 4)) {
                    return;
                }
                f.c();
                return;
            }
            ProfileInformasiPribadiActivity profileInformasiPribadiActivity2 = this.a;
            String string = profileInformasiPribadiActivity2.getString(2131886296);
            i.b(string, "getString(R.string.str_menuunggu)");
            f.f(profileInformasiPribadiActivity2, string);
        }
    }
}
