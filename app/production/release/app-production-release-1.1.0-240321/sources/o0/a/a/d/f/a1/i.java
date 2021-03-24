package o0.a.a.d.f.a1;

import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import u0.o.p;

public final class i<T> implements p<a> {
    public final /* synthetic */ ProfilePengalamanActivity a;

    public i(ProfilePengalamanActivity profilePengalamanActivity) {
        this.a = profilePengalamanActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                ProfilePengalamanActivity profilePengalamanActivity = this.a;
                String string = profilePengalamanActivity.getString(R.string.str_menuunggu);
                p0.z.c.i.b(string, "getString(R.string.str_menuunggu)");
                f.f(profilePengalamanActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
