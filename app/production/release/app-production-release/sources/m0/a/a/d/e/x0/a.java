package m0.a.a.d.e.x0;

import android.widget.EditText;
import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import de.hdodenhof.circleimageview.CircleImageView;
import m0.d.a.b;
import n0.z.c.i;
import s0.o.p;

public final class a<T> implements p<InformasiPribadi> {
    public final /* synthetic */ ProfileInformasiPribadiActivity a;

    public a(ProfileInformasiPribadiActivity profileInformasiPribadiActivity) {
        this.a = profileInformasiPribadiActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // s0.o.p
    public void a(InformasiPribadi informasiPribadi) {
        String str;
        EditText editText;
        InformasiPribadi informasiPribadi2 = informasiPribadi;
        if (informasiPribadi2 != null) {
            ProfileInformasiPribadiActivity profileInformasiPribadiActivity = this.a;
            profileInformasiPribadiActivity.v = informasiPribadi2;
            ((EditText) profileInformasiPribadiActivity.y(2131362097)).setText(informasiPribadi2.getNamaDepan());
            ((EditText) profileInformasiPribadiActivity.y(2131362096)).setText(informasiPribadi2.getNamaBelakang());
            if (informasiPribadi2.getTanggalLahir() != null) {
                ((EditText) profileInformasiPribadiActivity.y(2131362108)).setText(informasiPribadi2.getTanggalLahir());
            }
            if (informasiPribadi2.getJenisKelamin() != null) {
                int parseInt = Integer.parseInt(informasiPribadi2.getJenisKelamin());
                profileInformasiPribadiActivity.z = parseInt;
                if (parseInt == 1) {
                    editText = (EditText) profileInformasiPribadiActivity.y(2131362085);
                    str = "Pria";
                } else {
                    editText = (EditText) profileInformasiPribadiActivity.y(2131362085);
                    str = "Wanita";
                }
                editText.setText(str);
            }
            ((EditText) profileInformasiPribadiActivity.y(2131362103)).setText(informasiPribadi2.getNamaProvinsi());
            ((EditText) profileInformasiPribadiActivity.y(2131362091)).setText(informasiPribadi2.getNamaKota());
            ((EditText) profileInformasiPribadiActivity.y(2131362088)).setText(informasiPribadi2.getNamaKecamatan());
            ((EditText) profileInformasiPribadiActivity.y(2131362074)).setText(informasiPribadi2.getAlamatLengkap());
            ((EditText) profileInformasiPribadiActivity.y(2131362080)).setText(informasiPribadi2.getEmail());
            ((EditText) profileInformasiPribadiActivity.y(2131362098)).setText(informasiPribadi2.getNotelpon());
            profileInformasiPribadiActivity.w = informasiPribadi2.getIdProvinsi();
            profileInformasiPribadiActivity.x = informasiPribadi2.getIdKota();
            profileInformasiPribadiActivity.y = informasiPribadi2.getIdKecamatan();
            b.f(profileInformasiPribadiActivity).p(informasiPribadi2.getUrlFotoProfile()).B((CircleImageView) profileInformasiPribadiActivity.y(2131361943));
            EditProfileTalentViewModel z = profileInformasiPribadiActivity.z();
            String urlFotoProfile = informasiPribadi2.getUrlFotoProfile();
            if (urlFotoProfile != null) {
                z.t.e(urlFotoProfile);
            } else {
                i.f("foto");
                throw null;
            }
        }
    }
}
