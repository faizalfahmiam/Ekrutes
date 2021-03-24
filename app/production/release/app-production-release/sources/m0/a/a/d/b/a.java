package m0.a.a.d.b;

import android.content.Intent;
import com.csdev.ekrutes.data.model.BasicTes;
import com.csdev.ekrutes.industriui.daftartes.DaftarTesActivity;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;

public final class a extends j implements p<BasicTes, Integer, t> {
    public final /* synthetic */ DaftarTesActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(DaftarTesActivity daftarTesActivity) {
        super(2);
        this.g = daftarTesActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(BasicTes basicTes, Integer num) {
        BasicTes basicTes2 = basicTes;
        num.intValue();
        if (basicTes2 != null) {
            Intent intent = new Intent(this.g, WebviewTesActivity.class);
            intent.putExtra("url", basicTes2.getUrlTes());
            intent.putExtra("idSesi", basicTes2.getIdSesi());
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("tes");
        throw null;
    }
}
