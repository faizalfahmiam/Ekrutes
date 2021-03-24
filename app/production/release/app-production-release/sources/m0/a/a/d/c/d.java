package m0.a.a.d.c;

import android.content.Context;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import m0.a.a.b.c.a;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.o.p;

public final class d<T> implements p<a> {
    public final /* synthetic */ DetaiLowonganActivity a;

    public d(DetaiLowonganActivity detaiLowonganActivity) {
        this.a = detaiLowonganActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                Context context = App.f;
                if (context != null) {
                    String string = this.a.getString(2131886296);
                    i.b(string, "getString(R.string.str_menuunggu)");
                    f.f(context, string);
                }
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
