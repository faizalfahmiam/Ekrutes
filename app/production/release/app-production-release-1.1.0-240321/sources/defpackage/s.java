package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.csdev.ekrutes.industriui.filterlowongan.FilterActivity;
import com.karumi.dexter.R;
import p0.d0.g;
import p0.q;
import p0.z.c.i;

/* renamed from: s  reason: default package */
/* compiled from: java-style lambda group */
public final class s implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public s(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        Intent intent;
        int i;
        FilterActivity filterActivity;
        FilterActivity filterActivity2;
        String str;
        int i2 = this.f;
        if (i2 != 0) {
            boolean z = true;
            if (i2 == 1) {
                FilterActivity filterActivity3 = (FilterActivity) this.g;
                if (filterActivity3.u != 0) {
                    Toast.makeText(filterActivity3, "Silahkan pilih kota", 0).show();
                    intent = new Intent((FilterActivity) this.g, ListActivity.class);
                    intent.putExtra("type", "kota");
                    intent.putExtra("search", 0);
                    intent.putExtra("id_provinsi", ((FilterActivity) this.g).u);
                    filterActivity = (FilterActivity) this.g;
                    i = filterActivity.x;
                } else {
                    Toast.makeText(filterActivity3, "Silahkan pilih provinsi terlebih dahulu", 0).show();
                    intent = new Intent((FilterActivity) this.g, ListActivity.class);
                    intent.putExtra("type", "provinsi");
                    intent.putExtra("search", 0);
                    filterActivity = (FilterActivity) this.g;
                    i = filterActivity.w;
                }
                filterActivity.startActivityForResult(intent, i);
            } else if (i2 == 2) {
                FilterActivity filterActivity4 = (FilterActivity) this.g;
                filterActivity4.u = 0;
                filterActivity4.v = 0;
                ConstraintLayout constraintLayout = (ConstraintLayout) filterActivity4.y(R.id.cl_kota);
                i.b(constraintLayout, "cl_kota");
                constraintLayout.setVisibility(8);
            } else if (i2 == 3) {
                EditText editText = (EditText) ((FilterActivity) this.g).y(R.id.et_gaji_minimal);
                i.b(editText, "et_gaji_minimal");
                String obj = editText.getText().toString();
                if (obj != null) {
                    String obj2 = g.J(obj).toString();
                    EditText editText2 = (EditText) ((FilterActivity) this.g).y(R.id.et_gaji_maksimal);
                    i.b(editText2, "et_gaji_maksimal");
                    String obj3 = editText2.getText().toString();
                    if (obj3 != null) {
                        String obj4 = g.J(obj3).toString();
                        if (obj2.length() == 0) {
                            filterActivity2 = (FilterActivity) this.g;
                            str = "Gaji minimal tidak boleh kosong";
                        } else {
                            if (obj4.length() != 0) {
                                z = false;
                            }
                            if (z) {
                                filterActivity2 = (FilterActivity) this.g;
                                str = "Gaji maksimal tidak boleh kosong";
                            } else {
                                Intent intent2 = new Intent();
                                intent2.putExtra("gajiDari", Integer.parseInt(obj2));
                                intent2.putExtra("gajiSampai", Integer.parseInt(obj4));
                                intent2.putExtra("idKota", ((FilterActivity) this.g).v);
                                ((FilterActivity) this.g).setResult(-1, intent2);
                                ((FilterActivity) this.g).finish();
                                return;
                            }
                        }
                        Toast.makeText(filterActivity2, str, 0).show();
                        return;
                    }
                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                }
                throw new q("null cannot be cast to non-null type kotlin.CharSequence");
            } else {
                throw null;
            }
        } else {
            ((FilterActivity) this.g).finish();
        }
    }
}
