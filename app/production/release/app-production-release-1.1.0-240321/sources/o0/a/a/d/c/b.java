package o0.a.a.d.c;

import android.text.Spanned;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.AlamatEvent;
import com.csdev.ekrutes.data.model.DetailEvent;
import com.csdev.ekrutes.data.model.PerusahaanEvent;
import com.csdev.ekrutes.industriui.detailevent.DetailEventActivity;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import o0.d.a.g;
import p0.q;
import p0.v.f;
import p0.z.c.i;
import u0.h.b.c;
import u0.o.p;

public final class b<T> implements p<DetailEvent> {
    public final /* synthetic */ DetailEventActivity a;

    public b(DetailEventActivity detailEventActivity) {
        this.a = detailEventActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(DetailEvent detailEvent) {
        String str;
        TextView textView;
        DetailEvent detailEvent2 = detailEvent;
        if (detailEvent2 != null) {
            DetailEventActivity detailEventActivity = this.a;
            int i = DetailEventActivity.x;
            Objects.requireNonNull(detailEventActivity);
            if (detailEvent2.getGambarHeader() != null) {
                ((g) o0.d.a.b.g(detailEventActivity).p(detailEvent2.getGambarHeader()).o(R.color.colorPrimary)).B((ImageView) detailEventActivity.y(R.id.iv_header_banner));
            }
            if (detailEvent2.getJudul() != null) {
                TextView textView2 = (TextView) detailEventActivity.y(R.id.tv_judul_event);
                i.b(textView2, "tv_judul_event");
                textView2.setText(detailEvent2.getJudul());
            }
            if (detailEvent2.getWaktuBuka() != null) {
                TextView textView3 = (TextView) detailEventActivity.y(R.id.tv_waktu_mulai);
                i.b(textView3, "tv_waktu_mulai");
                textView3.setText(detailEvent2.getWaktuBuka());
            }
            if (detailEvent2.getWaktuTutup() != null) {
                TextView textView4 = (TextView) detailEventActivity.y(R.id.tv_waktu_selesai);
                i.b(textView4, "tv_waktu_selesai");
                textView4.setText(detailEvent2.getWaktuTutup());
            }
            if (detailEvent2.getDeskripsi1() == null || detailEvent2.getDeskripsi2() == null) {
                if (detailEvent2.getDeskripsi1() != null) {
                    textView = (TextView) detailEventActivity.y(R.id.tv_deskripsi_event);
                    i.b(textView, "tv_deskripsi_event");
                    str = detailEvent2.getDeskripsi1();
                    if (str == null) {
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (detailEvent2.getDeskripsi2() != null) {
                    textView = (TextView) detailEventActivity.y(R.id.tv_deskripsi_event);
                    i.b(textView, "tv_deskripsi_event");
                    str = detailEvent2.getDeskripsi2();
                    if (str == null) {
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                textView.setText(c.x(str, 0));
            } else {
                String deskripsi1 = detailEvent2.getDeskripsi1();
                if (deskripsi1 != null) {
                    Spanned x = c.x(deskripsi1, 0);
                    i.b(x, "HtmlCompat.fromHtml(deta…at.FROM_HTML_MODE_LEGACY)");
                    String deskripsi2 = detailEvent2.getDeskripsi2();
                    if (deskripsi2 != null) {
                        Spanned x2 = c.x(deskripsi2, 0);
                        i.b(x2, "HtmlCompat.fromHtml(deta…at.FROM_HTML_MODE_LEGACY)");
                        TextView textView5 = (TextView) detailEventActivity.y(R.id.tv_deskripsi_event);
                        i.b(textView5, "tv_deskripsi_event");
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) x);
                        sb.append((Object) x2);
                        textView5.setText(sb.toString());
                    } else {
                        throw new q("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.String");
                }
            }
            ArrayList arrayList = new ArrayList();
            if (detailEvent2.getAlamatEvent() != null) {
                List<AlamatEvent> alamatEvent = detailEvent2.getAlamatEvent();
                if (alamatEvent != null) {
                    int size = alamatEvent.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        List<AlamatEvent> alamatEvent2 = detailEvent2.getAlamatEvent();
                        if (alamatEvent2 != null) {
                            String alamat = alamatEvent2.get(i2).getAlamat();
                            if (alamat != null) {
                                arrayList.add(alamat);
                            }
                        } else {
                            i.e();
                            throw null;
                        }
                    }
                    String x3 = arrayList.size() > 0 ? f.x(arrayList, "\n\n", null, null, 0, null, null, 62) : "-";
                    TextView textView6 = (TextView) detailEventActivity.y(R.id.tv_lokasi_event);
                    i.b(textView6, "tv_lokasi_event");
                    textView6.setText(x3);
                } else {
                    i.e();
                    throw null;
                }
            }
            if (detailEvent2.getPerusahaan() != null) {
                List<PerusahaanEvent> perusahaan = detailEvent2.getPerusahaan();
                if (perusahaan != null) {
                    h hVar = new h(a.g);
                    hVar.c.clear();
                    hVar.c.addAll(perusahaan);
                    RecyclerView recyclerView = (RecyclerView) detailEventActivity.y(R.id.rv_perusahaan_event);
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    recyclerView.setHasFixedSize(true);
                    recyclerView.setAdapter(hVar);
                    return;
                }
                throw new q("null cannot be cast to non-null type kotlin.collections.List<com.csdev.ekrutes.data.model.PerusahaanEvent>");
            }
        }
    }
}
