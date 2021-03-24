package o0.a.a.d.f;

import a1.h0;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import d1.a0;
import d1.l;
import o0.a.a.b.c.a;
import org.json.JSONObject;
import p0.t;
import p0.z.b.q;
import p0.z.c.i;
import p0.z.c.j;

public final class t0 extends j implements q<Throwable, Integer, l, t> {
    public final /* synthetic */ EditProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t0(EditProfileTalentViewModel editProfileTalentViewModel) {
        super(3);
        this.g = editProfileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.q
    public t g(Throwable th, Integer num, l lVar) {
        h0 h0Var;
        Throwable th2 = th;
        int intValue = num.intValue();
        l lVar2 = lVar;
        String str = null;
        if (th2 == null) {
            i.f("<anonymous parameter 0>");
            throw null;
        } else if (lVar2 != null) {
            this.g.m.i(a.i);
            if (intValue == 400) {
                a0<?> a0Var = lVar2.g;
                if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                    str = h0Var.h();
                }
                if (str != null) {
                    String string = new JSONObject(str).getString("error");
                    i.b(string, "jsonObject.getString(\"error\")");
                    this.g.q.i(string);
                } else {
                    throw new p0.q("null cannot be cast to non-null type kotlin.String");
                }
            } else if (intValue == 500) {
                this.g.q.i("Upload file gagal, untuk alternatif silahkan pilih file melalui google drive anda atau upload melalui website kami.");
            }
            return t.a;
        } else {
            i.f("http");
            throw null;
        }
    }
}
