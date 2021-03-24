package o0.a.a.d.i;

import android.content.Intent;
import com.csdev.ekrutes.industriui.kirimlamaran.BerhasilOrGagalKirimActivity;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimiLamaranActivity;
import p0.z.c.i;
import u0.o.p;

public final class e<T> implements p<Boolean> {
    public final /* synthetic */ KirimiLamaranActivity a;

    public e(KirimiLamaranActivity kirimiLamaranActivity) {
        this.a = kirimiLamaranActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Boolean bool) {
        Boolean bool2 = bool;
        if (i.a(bool2, Boolean.TRUE)) {
            Intent intent = new Intent(this.a, BerhasilOrGagalKirimActivity.class);
            intent.putExtra("status", bool2.booleanValue());
            this.a.startActivity(intent);
        }
    }
}
