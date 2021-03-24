package o0.a.a.d.d;

import android.content.Context;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.industriui.detaillowongan.DetaiLowonganActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class d<T> implements p<a> {
    public final /* synthetic */ DetaiLowonganActivity a;

    public d(DetaiLowonganActivity detaiLowonganActivity) {
        this.a = detaiLowonganActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                Context context = App.f;
                if (context != null) {
                    String string = this.a.getString(R.string.str_menuunggu);
                    i.b(string, "getString(R.string.str_menuunggu)");
                    f.f(context, string);
                }
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
