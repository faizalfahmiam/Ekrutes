package o0.a.a.d.g;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.Home;
import com.csdev.ekrutes.data.model.Skor;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;
import java.util.Objects;
import o0.b.a.a.a;
import o0.d.a.b;
import o0.d.a.g;
import p0.q;
import p0.z.c.i;
import u0.o.p;

public final class c<T> implements p<Home> {
    public final /* synthetic */ a a;

    public c(a aVar) {
        this.a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Home home) {
        Boolean bool;
        String str;
        TextView textView;
        Home home2 = home;
        if (home2 != null) {
            a aVar = this.a;
            ((g) b.c(aVar.h()).g(aVar).p(home2.getUrlFoto()).j(R.drawable.img_profil_default)).B((CircleImageView) this.a.v0(R.id.iv_user));
            TextView textView2 = (TextView) this.a.v0(R.id.tv_nama);
            i.b(textView2, "tv_nama");
            textView2.setText(home2.getNama());
            TextView textView3 = (TextView) this.a.v0(R.id.tv_bidang);
            i.b(textView3, "tv_bidang");
            textView3.setText(home2.getPengalaman());
            TextView textView4 = (TextView) this.a.v0(R.id.tv_jumlah_lamaran);
            i.b(textView4, "tv_jumlah_lamaran");
            textView4.setText(String.valueOf(home2.getJumlahLamaran()));
            TextView textView5 = (TextView) this.a.v0(R.id.tv_jumlah_bookmark);
            i.b(textView5, "tv_jumlah_bookmark");
            textView5.setText(String.valueOf(home2.getJumlahBookmark()));
            TextView textView6 = (TextView) this.a.v0(R.id.tv_jumlah_profile);
            StringBuilder r = a.r(textView6, "tv_jumlah_profile");
            r.append(String.valueOf(home2.getPersentase()));
            r.append("%");
            textView6.setText(r.toString());
            String jadwalUndanganTerdekat = home2.getJadwalUndanganTerdekat();
            if (jadwalUndanganTerdekat != null) {
                bool = Boolean.valueOf(jadwalUndanganTerdekat.length() > 0);
            } else {
                bool = null;
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    textView = (TextView) this.a.v0(R.id.tv_belum_ada_wawancara);
                    i.b(textView, "tv_belum_ada_wawancara");
                    str = home2.getJadwalUndanganTerdekat();
                } else {
                    textView = (TextView) this.a.v0(R.id.tv_belum_ada_wawancara);
                    i.b(textView, "tv_belum_ada_wawancara");
                    str = "Belum ada wawancara";
                }
                textView.setText(str);
                List<Skor> skor = home2.getSkor();
                if (skor == null) {
                    i.e();
                    throw null;
                } else if (!skor.isEmpty()) {
                    List<Skor> skor2 = home2.getSkor();
                    if (skor2 != null) {
                        a aVar2 = this.a;
                        Objects.requireNonNull(aVar2);
                        o0.a.a.d.g.h.b bVar = new o0.a.a.d.g.h.b();
                        bVar.c.clear();
                        bVar.c.addAll(skor2);
                        RecyclerView recyclerView = (RecyclerView) aVar2.v0(R.id.rv_skor);
                        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                        recyclerView.setHasFixedSize(true);
                        recyclerView.setAdapter(bVar);
                        bVar.a.b();
                    }
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.a.v0(R.id.cl_nodata);
                    i.b(constraintLayout, "cl_nodata");
                    constraintLayout.setVisibility(8);
                } else {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) this.a.v0(R.id.cl_nodata);
                    i.b(constraintLayout2, "cl_nodata");
                    constraintLayout2.setVisibility(0);
                }
            } else {
                throw new q("null cannot be cast to non-null type kotlin.Boolean");
            }
        }
    }
}
