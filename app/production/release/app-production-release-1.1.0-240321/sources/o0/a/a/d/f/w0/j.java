package o0.a.a.d.f.w0;

import android.view.View;
import android.widget.EditText;
import com.csdev.ekrutes.data.model.Ekspektasi;
import com.csdev.ekrutes.data.model.lokasiHarapan;
import com.csdev.ekrutes.industriui.editprofiletalent.ekspektasilokasi.ProfileEkspektasiActivity;
import com.karumi.dexter.R;
import java.util.List;
import p0.z.c.i;
import u0.o.p;

public final class j<T> implements p<Ekspektasi> {
    public final /* synthetic */ ProfileEkspektasiActivity a;

    public j(ProfileEkspektasiActivity profileEkspektasiActivity) {
        this.a = profileEkspektasiActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Ekspektasi ekspektasi) {
        Ekspektasi ekspektasi2 = ekspektasi;
        if (ekspektasi2 != null) {
            if (ekspektasi2.getGaji() != null) {
                ((EditText) this.a.y(R.id.et_gaji)).setText(String.valueOf(ekspektasi2.getGaji()));
            }
            List<lokasiHarapan> lokasiHarapan = ekspektasi2.getLokasiHarapan();
            Integer valueOf = lokasiHarapan != null ? Integer.valueOf(lokasiHarapan.size()) : null;
            if (valueOf != null) {
                if (valueOf.intValue() > 0) {
                    View y = this.a.y(R.id.inc_no_data);
                    i.b(y, "inc_no_data");
                    y.setVisibility(4);
                }
                List<lokasiHarapan> lokasiHarapan2 = ekspektasi2.getLokasiHarapan();
                if (lokasiHarapan2 != null) {
                    ProfileEkspektasiActivity profileEkspektasiActivity = this.a;
                    i iVar = profileEkspektasiActivity.v;
                    if (iVar != null) {
                        iVar.c.clear();
                        iVar.c.addAll(lokasiHarapan2);
                        i iVar2 = profileEkspektasiActivity.v;
                        if (iVar2 != null) {
                            iVar2.a.b();
                        } else {
                            i.g("adapter");
                            throw null;
                        }
                    } else {
                        i.g("adapter");
                        throw null;
                    }
                }
            } else {
                i.e();
                throw null;
            }
        }
    }
}
