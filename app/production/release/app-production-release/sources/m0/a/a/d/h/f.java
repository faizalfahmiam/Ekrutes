package m0.a.a.d.h;

import android.widget.TextView;
import com.csdev.ekrutes.data.model.infoLamaranUser;
import com.csdev.ekrutes.industriui.kirimlamaran.KirimiLamaranActivity;
import n0.z.c.i;
import s0.o.p;

public final class f<T> implements p<infoLamaranUser> {
    public final /* synthetic */ KirimiLamaranActivity a;

    public f(KirimiLamaranActivity kirimiLamaranActivity) {
        this.a = kirimiLamaranActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(infoLamaranUser infolamaranuser) {
        infoLamaranUser infolamaranuser2 = infolamaranuser;
        if (infolamaranuser2 != null) {
            KirimiLamaranActivity kirimiLamaranActivity = this.a;
            kirimiLamaranActivity.w = infolamaranuser2;
            TextView textView = (TextView) kirimiLamaranActivity.y(2131362555);
            i.b(textView, "tv_nama");
            textView.setText(infolamaranuser2.getNamaLengkap());
            TextView textView2 = (TextView) kirimiLamaranActivity.y(2131362604);
            i.b(textView2, "tv_umur");
            textView2.setText(String.valueOf(infolamaranuser2.getUmur()));
            TextView textView3 = (TextView) kirimiLamaranActivity.y(2131362566);
            i.b(textView3, "tv_pengalaman");
            textView3.setText(infolamaranuser2.getPengalaman());
            TextView textView4 = (TextView) kirimiLamaranActivity.y(2131362564);
            i.b(textView4, "tv_pendidikan");
            textView4.setText(infolamaranuser2.getPendidikan());
            TextView textView5 = (TextView) kirimiLamaranActivity.y(2131362497);
            i.b(textView5, "tv_email");
            textView5.setText(infolamaranuser2.getEmail());
            TextView textView6 = (TextView) kirimiLamaranActivity.y(2131362500);
            i.b(textView6, "tv_gaji");
            textView6.setText(infolamaranuser2.getGaji());
            TextView textView7 = (TextView) kirimiLamaranActivity.y(2131362561);
            i.b(textView7, "tv_nohp");
            textView7.setText(infolamaranuser2.getNotelpon());
            TextView textView8 = (TextView) kirimiLamaranActivity.y(2131362490);
            i.b(textView8, "tv_cv");
            textView8.setText(infolamaranuser2.getCv());
        }
    }
}
