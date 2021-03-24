package o0.a.a.d.f.x0;

import android.widget.EditText;
import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import o0.d.a.b;
import p0.z.c.i;
import u0.o.p;

public final class a<T> implements p<InformasiPribadi> {
    public final /* synthetic */ ProfileInformasiPribadiActivity a;

    public a(ProfileInformasiPribadiActivity profileInformasiPribadiActivity) {
        this.a = profileInformasiPribadiActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(InformasiPribadi informasiPribadi) {
        String str;
        EditText editText;
        InformasiPribadi informasiPribadi2 = informasiPribadi;
        if (informasiPribadi2 != null) {
            ProfileInformasiPribadiActivity profileInformasiPribadiActivity = this.a;
            profileInformasiPribadiActivity.v = informasiPribadi2;
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_namadepan)).setText(informasiPribadi2.getNamaDepan());
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_namabelakang)).setText(informasiPribadi2.getNamaBelakang());
            if (informasiPribadi2.getTanggalLahir() != null) {
                ((EditText) profileInformasiPribadiActivity.y(R.id.et_tanggallahir)).setText(informasiPribadi2.getTanggalLahir());
            }
            if (informasiPribadi2.getJenisKelamin() != null) {
                int parseInt = Integer.parseInt(informasiPribadi2.getJenisKelamin());
                profileInformasiPribadiActivity.z = parseInt;
                if (parseInt == 1) {
                    editText = (EditText) profileInformasiPribadiActivity.y(R.id.et_jeniskelamin);
                    str = "Pria";
                } else {
                    editText = (EditText) profileInformasiPribadiActivity.y(R.id.et_jeniskelamin);
                    str = "Wanita";
                }
                editText.setText(str);
            }
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_provinsi)).setText(informasiPribadi2.getNamaProvinsi());
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_kota)).setText(informasiPribadi2.getNamaKota());
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_kecamatan)).setText(informasiPribadi2.getNamaKecamatan());
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_alamat)).setText(informasiPribadi2.getAlamatLengkap());
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_email)).setText(informasiPribadi2.getEmail());
            ((EditText) profileInformasiPribadiActivity.y(R.id.et_nohp)).setText(informasiPribadi2.getNotelpon());
            profileInformasiPribadiActivity.w = informasiPribadi2.getIdProvinsi();
            profileInformasiPribadiActivity.x = informasiPribadi2.getIdKota();
            profileInformasiPribadiActivity.y = informasiPribadi2.getIdKecamatan();
            b.g(profileInformasiPribadiActivity).p(informasiPribadi2.getUrlFotoProfile()).B((CircleImageView) profileInformasiPribadiActivity.y(R.id.civ_foto));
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
