package o0.a.a.d.c;

import com.csdev.ekrutes.industriui.detailevent.DetailEventActivity;
import com.karumi.dexter.R;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class d<T> implements p<a> {
    public final /* synthetic */ DetailEventActivity a;

    public d(DetailEventActivity detailEventActivity) {
        this.a = detailEventActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal == 0) {
                DetailEventActivity detailEventActivity = this.a;
                String string = detailEventActivity.getString(R.string.str_menuunggu);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(detailEventActivity, string);
            } else if (ordinal == 1 || ordinal == 2 || ordinal == 4) {
                f.c();
            }
        }
    }
}
