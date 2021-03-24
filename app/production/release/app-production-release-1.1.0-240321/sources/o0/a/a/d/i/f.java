package o0.a.a.d.i;

import android.widget.TextView;
import com.csdev.ekrutes.data.model.infoLamaranUser;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimiLamaranActivity;
import com.karumi.dexter.R;
import p0.z.c.i;
import u0.o.p;

public final class f<T> implements p<infoLamaranUser> {
    public final /* synthetic */ KirimiLamaranActivity a;

    public f(KirimiLamaranActivity kirimiLamaranActivity) {
        this.a = kirimiLamaranActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(infoLamaranUser infolamaranuser) {
        infoLamaranUser infolamaranuser2 = infolamaranuser;
        if (infolamaranuser2 != null) {
            KirimiLamaranActivity kirimiLamaranActivity = this.a;
            kirimiLamaranActivity.w = infolamaranuser2;
            TextView textView = (TextView) kirimiLamaranActivity.y(R.id.tv_nama);
            i.b(textView, "tv_nama");
            textView.setText(infolamaranuser2.getNamaLengkap());
            TextView textView2 = (TextView) kirimiLamaranActivity.y(R.id.tv_umur);
            i.b(textView2, "tv_umur");
            textView2.setText(String.valueOf(infolamaranuser2.getUmur()));
            TextView textView3 = (TextView) kirimiLamaranActivity.y(R.id.tv_pengalaman);
            i.b(textView3, "tv_pengalaman");
            textView3.setText(infolamaranuser2.getPengalaman());
            TextView textView4 = (TextView) kirimiLamaranActivity.y(R.id.tv_pendidikan);
            i.b(textView4, "tv_pendidikan");
            textView4.setText(infolamaranuser2.getPendidikan());
            TextView textView5 = (TextView) kirimiLamaranActivity.y(R.id.tv_email);
            i.b(textView5, "tv_email");
            textView5.setText(infolamaranuser2.getEmail());
            TextView textView6 = (TextView) kirimiLamaranActivity.y(R.id.tv_gaji);
            i.b(textView6, "tv_gaji");
            textView6.setText(infolamaranuser2.getGaji());
            TextView textView7 = (TextView) kirimiLamaranActivity.y(R.id.tv_nohp);
            i.b(textView7, "tv_nohp");
            textView7.setText(infolamaranuser2.getNotelpon());
            TextView textView8 = (TextView) kirimiLamaranActivity.y(R.id.tv_cv);
            i.b(textView8, "tv_cv");
            textView8.setText(infolamaranuser2.getCv());
        }
    }
}
