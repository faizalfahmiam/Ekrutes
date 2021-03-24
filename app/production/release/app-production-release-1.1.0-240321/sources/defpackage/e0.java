package defpackage;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import com.karumi.dexter.R;
import java.util.Calendar;
import java.util.Objects;
import o0.a.a.b.c.a;
import o0.a.a.d.f.o0;
import o0.a.a.d.f.p0;
import o0.a.a.d.f.x0.d;
import o0.a.a.e.b;
import o0.a.a.e.f;
import p0.d0.g;
import p0.q;
import p0.z.c.i;

/* renamed from: e0  reason: default package */
/* compiled from: java-style lambda group */
public final class e0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public e0(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        String str;
        boolean z = true;
        switch (this.f) {
            case 0:
                ((ProfileInformasiPribadiActivity) this.g).finish();
                return;
            case 1:
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity = (ProfileInformasiPribadiActivity) this.g;
                EditText editText = (EditText) profileInformasiPribadiActivity.y(R.id.et_tanggallahir);
                i.b(editText, "et_tanggallahir");
                Calendar instance = Calendar.getInstance();
                new DatePickerDialog(profileInformasiPribadiActivity, new b(editText), instance.get(1), instance.get(2), instance.get(5)).show();
                return;
            case 2:
                Intent intent = new Intent((ProfileInformasiPribadiActivity) this.g, ListActivity.class);
                intent.putExtra("type", "jeniskelamin");
                intent.putExtra("search", 1);
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity2 = (ProfileInformasiPribadiActivity) this.g;
                profileInformasiPribadiActivity2.startActivityForResult(intent, profileInformasiPribadiActivity2.D);
                return;
            case 3:
                Intent intent2 = new Intent((ProfileInformasiPribadiActivity) this.g, ListActivity.class);
                intent2.putExtra("type", "provinsi");
                intent2.putExtra("search", 0);
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity3 = (ProfileInformasiPribadiActivity) this.g;
                profileInformasiPribadiActivity3.startActivityForResult(intent2, profileInformasiPribadiActivity3.A);
                return;
            case 4:
                Intent intent3 = new Intent((ProfileInformasiPribadiActivity) this.g, ListActivity.class);
                intent3.putExtra("type", "kota");
                intent3.putExtra("search", 0);
                intent3.putExtra("id_provinsi", ((ProfileInformasiPribadiActivity) this.g).w);
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity4 = (ProfileInformasiPribadiActivity) this.g;
                profileInformasiPribadiActivity4.startActivityForResult(intent3, profileInformasiPribadiActivity4.B);
                return;
            case 5:
                Intent intent4 = new Intent((ProfileInformasiPribadiActivity) this.g, ListActivity.class);
                intent4.putExtra("type", "kecamatan");
                intent4.putExtra("search", 0);
                intent4.putExtra("id_kota", ((ProfileInformasiPribadiActivity) this.g).x);
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity5 = (ProfileInformasiPribadiActivity) this.g;
                profileInformasiPribadiActivity5.startActivityForResult(intent4, profileInformasiPribadiActivity5.C);
                return;
            case 6:
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity6 = (ProfileInformasiPribadiActivity) this.g;
                int i = ProfileInformasiPribadiActivity.H;
                Objects.requireNonNull(profileInformasiPribadiActivity6);
                AlertDialog.Builder builder = new AlertDialog.Builder(profileInformasiPribadiActivity6);
                builder.setTitle("Choose photo").setItems(profileInformasiPribadiActivity6.getResources().getTextArray(R.array.label_image_picker_items), new d(profileInformasiPribadiActivity6));
                builder.show();
                return;
            case 7:
                ProfileInformasiPribadiActivity profileInformasiPribadiActivity7 = (ProfileInformasiPribadiActivity) this.g;
                int i2 = ProfileInformasiPribadiActivity.H;
                EditText editText2 = (EditText) profileInformasiPribadiActivity7.y(R.id.et_namadepan);
                i.b(editText2, "et_namadepan");
                String obj = editText2.getText().toString();
                if (obj != null) {
                    String obj2 = g.J(obj).toString();
                    EditText editText3 = (EditText) profileInformasiPribadiActivity7.y(R.id.et_namabelakang);
                    i.b(editText3, "et_namabelakang");
                    String obj3 = editText3.getText().toString();
                    if (obj3 != null) {
                        String obj4 = g.J(obj3).toString();
                        EditText editText4 = (EditText) profileInformasiPribadiActivity7.y(R.id.et_tanggallahir);
                        i.b(editText4, "et_tanggallahir");
                        String obj5 = editText4.getText().toString();
                        if (obj5 != null) {
                            String obj6 = g.J(obj5).toString();
                            EditText editText5 = (EditText) profileInformasiPribadiActivity7.y(R.id.et_alamat);
                            i.b(editText5, "et_alamat");
                            String obj7 = editText5.getText().toString();
                            if (obj7 != null) {
                                String obj8 = g.J(obj7).toString();
                                EditText editText6 = (EditText) profileInformasiPribadiActivity7.y(R.id.et_email);
                                i.b(editText6, "et_email");
                                String obj9 = editText6.getText().toString();
                                if (obj9 != null) {
                                    String obj10 = g.J(obj9).toString();
                                    EditText editText7 = (EditText) profileInformasiPribadiActivity7.y(R.id.et_nohp);
                                    i.b(editText7, "et_nohp");
                                    String obj11 = editText7.getText().toString();
                                    if (obj11 != null) {
                                        String obj12 = g.J(obj11).toString();
                                        int i3 = profileInformasiPribadiActivity7.w;
                                        int i4 = profileInformasiPribadiActivity7.x;
                                        int i5 = profileInformasiPribadiActivity7.y;
                                        int i6 = profileInformasiPribadiActivity7.z;
                                        if (obj2.length() == 0) {
                                            str = "Nama depan tidak boleh kosong";
                                        } else {
                                            if (!(obj4.length() == 0)) {
                                                if (!(obj6.length() == 0)) {
                                                    if (i6 == 0) {
                                                        str = "Jenis kelamin tidak boleh kosong";
                                                    } else if (i3 == 0) {
                                                        str = "Provinsi tidak boleh kosong";
                                                    } else if (i4 == 0) {
                                                        str = "Kota tidak boleh kosong";
                                                    } else if (i5 == 0) {
                                                        str = "Kecamatan tidak boleh kosong";
                                                    } else {
                                                        if (obj8.length() == 0) {
                                                            str = "Alamat lengkap tidak boleh kosong";
                                                        } else {
                                                            if (obj10.length() == 0) {
                                                                str = "Email tidak boleh kosong";
                                                            } else {
                                                                if (obj12.length() != 0) {
                                                                    z = false;
                                                                }
                                                                if (z) {
                                                                    str = "No telepon tidak boleh kosong";
                                                                } else {
                                                                    EditProfileTalentViewModel z2 = profileInformasiPribadiActivity7.z();
                                                                    String valueOf = String.valueOf(profileInformasiPribadiActivity7.w);
                                                                    String valueOf2 = String.valueOf(profileInformasiPribadiActivity7.x);
                                                                    String valueOf3 = String.valueOf(profileInformasiPribadiActivity7.y);
                                                                    String valueOf4 = String.valueOf(profileInformasiPribadiActivity7.z);
                                                                    if (valueOf == null) {
                                                                        i.f("idProvinsi");
                                                                        throw null;
                                                                    } else if (valueOf2 == null) {
                                                                        i.f("idKota");
                                                                        throw null;
                                                                    } else if (valueOf3 == null) {
                                                                        i.f("idKecamatan");
                                                                        throw null;
                                                                    } else if (valueOf4 != null) {
                                                                        z2.m.i(a.f);
                                                                        x0.a.j.a i7 = z2.i();
                                                                        o0.a.a.b.d.a aVar = z2.t;
                                                                        String str2 = z2.s;
                                                                        if (str2 != null) {
                                                                            f.e(i7, aVar.a.a.X(str2, obj2, obj4, obj6, obj8, obj10, obj12, valueOf, valueOf2, valueOf3, valueOf4), new o0(z2), null, new p0(z2), 4);
                                                                            EditProfileTalentViewModel z3 = profileInformasiPribadiActivity7.z();
                                                                            String str3 = obj2 + ' ' + obj4;
                                                                            if (str3 != null) {
                                                                                z3.t.f(str3);
                                                                                return;
                                                                            } else {
                                                                                i.f("name");
                                                                                throw null;
                                                                            }
                                                                        } else {
                                                                            i.f("token");
                                                                            throw null;
                                                                        }
                                                                    } else {
                                                                        i.f("jenisKelamin");
                                                                        throw null;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            str = "Nama belakang tidak boleh kosong";
                                        }
                                        Toast.makeText(profileInformasiPribadiActivity7, str, 0).show();
                                        return;
                                    }
                                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                                }
                                throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                            throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                }
                throw new q("null cannot be cast to non-null type kotlin.CharSequence");
            default:
                throw null;
        }
    }
}
