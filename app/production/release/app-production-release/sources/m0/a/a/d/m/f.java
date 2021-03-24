package m0.a.a.d.m;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.BahasaProfile;
import com.csdev.ekrutes.data.model.KeahlianProfile;
import com.csdev.ekrutes.data.model.PendidikanProfile;
import com.csdev.ekrutes.data.model.PengalamanProfile;
import com.csdev.ekrutes.data.model.ProfileTalent;
import com.csdev.ekrutes.industriui.profiletalent.ProfileTalentFragment;
import de.hdodenhof.circleimageview.CircleImageView;
import java.text.DecimalFormat;
import java.util.List;
import m0.a.a.d.m.k.b;
import m0.a.a.d.m.k.d;
import m0.a.a.d.m.k.e;
import m0.b.a.a.a;
import n0.q;
import n0.z.c.i;
import s0.o.p;

public final class f<T> implements p<ProfileTalent> {
    public final /* synthetic */ ProfileTalentFragment a;

    public f(ProfileTalentFragment profileTalentFragment) {
        this.a = profileTalentFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(ProfileTalent profileTalent) {
        DecimalFormat decimalFormat;
        StringBuilder sb;
        TextView textView;
        String str;
        TextView textView2;
        ProfileTalent profileTalent2 = profileTalent;
        if (profileTalent2 != null) {
            ProfileTalentFragment profileTalentFragment = this.a;
            int i = ProfileTalentFragment.a0;
            TextView textView3 = (TextView) profileTalentFragment.v0(2131362555);
            i.b(textView3, "tv_nama");
            textView3.setText(profileTalent2.getInfoPribadiProfile().getNamaLengkap());
            String str2 = "0";
            if (!i.a(profileTalent2.getInfoPribadiProfile().getUmur(), str2)) {
                TextView textView4 = (TextView) profileTalentFragment.v0(2131362604);
                StringBuilder r = a.r(textView4, "tv_umur");
                r.append(profileTalent2.getInfoPribadiProfile().getUmur());
                r.append(" Tahun");
                textView4.setText(r.toString());
            }
            if (profileTalent2.getInfoPribadiProfile().getGajiHarapan() != null) {
                textView = (TextView) profileTalentFragment.v0(2131362573);
                i.b(textView, "tv_salary");
                str2 = profileTalent2.getInfoPribadiProfile().getGajiHarapan();
                if (str2 != null) {
                    decimalFormat = new DecimalFormat("###,###,##0");
                    sb = new StringBuilder();
                } else {
                    i.f("nominal");
                    throw null;
                }
            } else {
                textView = (TextView) profileTalentFragment.v0(2131362573);
                i.b(textView, "tv_salary");
                decimalFormat = new DecimalFormat("###,###,##0");
                sb = new StringBuilder();
            }
            sb.append("Rp ");
            sb.append(decimalFormat.format(Double.parseDouble(str2)));
            textView.setText(sb.toString());
            if (profileTalent2.getInfoPribadiProfile().getLokasiHarapan().length() > 0) {
                textView2 = (TextView) profileTalentFragment.v0(2131362547);
                i.b(textView2, "tv_lokasi");
                str = profileTalent2.getInfoPribadiProfile().getLokasiHarapan();
            } else {
                textView2 = (TextView) profileTalentFragment.v0(2131362547);
                i.b(textView2, "tv_lokasi");
                str = "Belum ada";
            }
            textView2.setText(str);
            TextView textView5 = (TextView) profileTalentFragment.v0(2131362561);
            i.b(textView5, "tv_nohp");
            textView5.setText(profileTalent2.getInfoPribadiProfile().getNotelpon());
            TextView textView6 = (TextView) profileTalentFragment.v0(2131362497);
            i.b(textView6, "tv_email");
            textView6.setText(profileTalent2.getInfoPribadiProfile().getEmail());
            if (profileTalent2.getInfoPribadiProfile().getAlamatLengkap() != null) {
                TextView textView7 = (TextView) profileTalentFragment.v0(2131362480);
                i.b(textView7, "tv_alamat");
                textView7.setText(profileTalent2.getInfoPribadiProfile().getAlamatLengkap());
                TextView textView8 = (TextView) profileTalentFragment.v0(2131362480);
                i.b(textView8, "tv_alamat");
                textView8.setVisibility(0);
            }
            if (profileTalent2.getInfoPribadiProfile().getPosisi() != null) {
                TextView textView9 = (TextView) profileTalentFragment.v0(2131362485);
                i.b(textView9, "tv_bidang");
                textView9.setText(profileTalent2.getInfoPribadiProfile().getPosisi());
            }
            if (!profileTalent2.getPengalamanProfile().isEmpty()) {
                View v02 = profileTalentFragment.v0(2131362179);
                i.b(v02, "inc_no_data_pengalaman");
                v02.setVisibility(8);
                RecyclerView recyclerView = (RecyclerView) profileTalentFragment.v0(2131362360);
                i.b(recyclerView, "rv_pengalaman");
                recyclerView.setVisibility(0);
                List<PengalamanProfile> pengalamanProfile = profileTalent2.getPengalamanProfile();
                e eVar = new e(e.g);
                if (pengalamanProfile != null) {
                    eVar.c.clear();
                    eVar.c.addAll(pengalamanProfile);
                }
                RecyclerView recyclerView2 = (RecyclerView) profileTalentFragment.v0(2131362360);
                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
                recyclerView2.setHasFixedSize(true);
                recyclerView2.setAdapter(eVar);
            } else {
                RecyclerView recyclerView3 = (RecyclerView) profileTalentFragment.v0(2131362360);
                i.b(recyclerView3, "rv_pengalaman");
                recyclerView3.setVisibility(8);
                View v03 = profileTalentFragment.v0(2131362179);
                i.b(v03, "inc_no_data_pengalaman");
                v03.setVisibility(0);
            }
            if (!profileTalent2.getPendidikanProfile().isEmpty()) {
                View v04 = profileTalentFragment.v0(2131362178);
                i.b(v04, "inc_no_data_pendidikan");
                v04.setVisibility(8);
                RecyclerView recyclerView4 = (RecyclerView) profileTalentFragment.v0(2131362359);
                i.b(recyclerView4, "rv_pendidikan");
                recyclerView4.setVisibility(0);
                List<PendidikanProfile> pendidikanProfile = profileTalent2.getPendidikanProfile();
                d dVar = new d(d.g);
                if (pendidikanProfile != null) {
                    dVar.c.clear();
                    dVar.c.addAll(pendidikanProfile);
                }
                RecyclerView recyclerView5 = (RecyclerView) profileTalentFragment.v0(2131362359);
                recyclerView5.setLayoutManager(new LinearLayoutManager(recyclerView5.getContext()));
                recyclerView5.setHasFixedSize(true);
                recyclerView5.setAdapter(dVar);
            } else {
                RecyclerView recyclerView6 = (RecyclerView) profileTalentFragment.v0(2131362359);
                i.b(recyclerView6, "rv_pendidikan");
                recyclerView6.setVisibility(8);
                View v05 = profileTalentFragment.v0(2131362178);
                i.b(v05, "inc_no_data_pendidikan");
                v05.setVisibility(0);
            }
            if (!profileTalent2.getKeahlianProfile().isEmpty()) {
                View v06 = profileTalentFragment.v0(2131362177);
                i.b(v06, "inc_no_data_keahlian");
                v06.setVisibility(8);
                RecyclerView recyclerView7 = (RecyclerView) profileTalentFragment.v0(2131362355);
                i.b(recyclerView7, "rv_keahlian");
                recyclerView7.setVisibility(0);
                List<KeahlianProfile> keahlianProfile = profileTalent2.getKeahlianProfile();
                b bVar = new b(c.g);
                if (keahlianProfile != null) {
                    bVar.c.clear();
                    bVar.c.addAll(keahlianProfile);
                }
                RecyclerView recyclerView8 = (RecyclerView) profileTalentFragment.v0(2131362355);
                recyclerView8.setLayoutManager(new LinearLayoutManager(recyclerView8.getContext()));
                recyclerView8.setHasFixedSize(true);
                recyclerView8.setAdapter(bVar);
            } else {
                RecyclerView recyclerView9 = (RecyclerView) profileTalentFragment.v0(2131362355);
                i.b(recyclerView9, "rv_keahlian");
                recyclerView9.setVisibility(8);
                View v07 = profileTalentFragment.v0(2131362177);
                i.b(v07, "inc_no_data_keahlian");
                v07.setVisibility(0);
            }
            if (!profileTalent2.getBahasaProfile().isEmpty()) {
                View v08 = profileTalentFragment.v0(2131362176);
                i.b(v08, "inc_no_data_bahasa");
                v08.setVisibility(8);
                RecyclerView recyclerView10 = (RecyclerView) profileTalentFragment.v0(2131362351);
                i.b(recyclerView10, "rv_bahasa");
                recyclerView10.setVisibility(0);
                List<BahasaProfile> bahasaProfile = profileTalent2.getBahasaProfile();
                m0.a.a.d.m.k.a aVar = new m0.a.a.d.m.k.a(b.g);
                if (bahasaProfile != null) {
                    aVar.c.clear();
                    aVar.c.addAll(bahasaProfile);
                }
                RecyclerView recyclerView11 = (RecyclerView) profileTalentFragment.v0(2131362351);
                recyclerView11.setLayoutManager(new LinearLayoutManager(recyclerView11.getContext()));
                recyclerView11.setHasFixedSize(true);
                recyclerView11.setAdapter(aVar);
            } else {
                RecyclerView recyclerView12 = (RecyclerView) profileTalentFragment.v0(2131362351);
                i.b(recyclerView12, "rv_bahasa");
                recyclerView12.setVisibility(8);
                View v09 = profileTalentFragment.v0(2131362176);
                i.b(v09, "inc_no_data_bahasa");
                v09.setVisibility(0);
            }
            Context h = profileTalentFragment.h();
            if (h != null) {
                m0.d.a.b.e(h).p(profileTalent2.getInfoPribadiProfile().getUrlFotoProfile()).B((CircleImageView) profileTalentFragment.v0(2131362210));
                return;
            }
            throw new q("null cannot be cast to non-null type android.content.Context");
        }
    }
}
