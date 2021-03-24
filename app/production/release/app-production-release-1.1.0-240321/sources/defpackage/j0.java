package defpackage;

import android.app.DatePickerDialog;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.csdev.ekrutes.industriui.detailwawancara.DetailWawancaraActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.karumi.dexter.R;
import java.util.Calendar;
import o0.a.a.e.b;
import o0.a.a.e.c;
import o0.a.a.e.d;
import o0.a.a.e.i.f;
import p0.z.c.i;
import x0.a.j.a;

/* renamed from: j0  reason: default package */
/* compiled from: java-style lambda group */
public final class j0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public j0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                int i = DetailWawancaraActivity.C;
                ((DetailWawancaraActivity) this.g).C();
                return;
            case 1:
                ((DetailWawancaraActivity) this.g).finish();
                return;
            case 2:
                f.a(DetailWawancaraActivity.z((DetailWawancaraActivity) this.g), DetailWawancaraActivity.A((DetailWawancaraActivity) this.g));
                LinearLayout linearLayout = (LinearLayout) ((DetailWawancaraActivity) this.g).y(R.id.ll_transparant);
                i.b(linearLayout, "ll_transparant");
                linearLayout.setVisibility(0);
                return;
            case 3:
                LinearLayout linearLayout2 = (LinearLayout) ((DetailWawancaraActivity) this.g).y(R.id.ll_transparant);
                i.b(linearLayout2, "ll_transparant");
                linearLayout2.setVisibility(8);
                DetailWawancaraActivity.B((DetailWawancaraActivity) this.g, "hadiri");
                f.b(DetailWawancaraActivity.z((DetailWawancaraActivity) this.g));
                return;
            case 4:
                DetailWawancaraActivity detailWawancaraActivity = (DetailWawancaraActivity) this.g;
                BottomSheetBehavior<?> bottomSheetBehavior = detailWawancaraActivity.x;
                if (bottomSheetBehavior != null) {
                    f.a(bottomSheetBehavior, (a) detailWawancaraActivity.v.getValue());
                    LinearLayout linearLayout3 = (LinearLayout) ((DetailWawancaraActivity) this.g).y(R.id.ll_transparant);
                    i.b(linearLayout3, "ll_transparant");
                    linearLayout3.setVisibility(0);
                    f.b(DetailWawancaraActivity.z((DetailWawancaraActivity) this.g));
                    return;
                }
                i.g("bottomSheetTolakBehavior");
                throw null;
            case 5:
                DetailWawancaraActivity detailWawancaraActivity2 = (DetailWawancaraActivity) this.g;
                BottomSheetBehavior<?> bottomSheetBehavior2 = detailWawancaraActivity2.y;
                if (bottomSheetBehavior2 != null) {
                    f.a(bottomSheetBehavior2, (a) detailWawancaraActivity2.v.getValue());
                    LinearLayout linearLayout4 = (LinearLayout) ((DetailWawancaraActivity) this.g).y(R.id.ll_transparant);
                    i.b(linearLayout4, "ll_transparant");
                    linearLayout4.setVisibility(0);
                    f.b(DetailWawancaraActivity.z((DetailWawancaraActivity) this.g));
                    return;
                }
                i.g("bottomSheetRescheduleBehavior");
                throw null;
            case 6:
                DetailWawancaraActivity detailWawancaraActivity3 = (DetailWawancaraActivity) this.g;
                EditText editText = (EditText) detailWawancaraActivity3.y(R.id.et_tanggal);
                i.b(editText, "et_tanggal");
                Calendar instance = Calendar.getInstance();
                new DatePickerDialog(detailWawancaraActivity3, new b(editText), instance.get(1), instance.get(2), instance.get(5)).show();
                return;
            case 7:
                DetailWawancaraActivity detailWawancaraActivity4 = (DetailWawancaraActivity) this.g;
                EditText editText2 = (EditText) detailWawancaraActivity4.y(R.id.et_waktu);
                i.b(editText2, "et_waktu");
                Calendar instance2 = Calendar.getInstance();
                editText2.setOnClickListener(new c(detailWawancaraActivity4, new d(instance2, editText2), instance2));
                return;
            case 8:
                DetailWawancaraActivity.B((DetailWawancaraActivity) this.g, "reschedule");
                return;
            case 9:
                DetailWawancaraActivity.B((DetailWawancaraActivity) this.g, "tolak");
                return;
            default:
                throw null;
        }
    }
}
