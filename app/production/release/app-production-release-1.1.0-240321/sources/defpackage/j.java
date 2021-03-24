package defpackage;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.KelolaPengalamanActivity;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.util.Calendar;
import o0.a.a.e.b;
import p0.d0.g;
import p0.q;
import p0.z.c.i;

/* renamed from: j  reason: default package */
/* compiled from: java-style lambda group */
public final class j implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public j(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        EditProfileTalentViewModel editProfileTalentViewModel;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        int i = this.f;
        if (i != 0) {
            boolean z = true;
            if (i == 1) {
                KelolaPengalamanActivity kelolaPengalamanActivity = (KelolaPengalamanActivity) this.g;
                EditText editText = (EditText) kelolaPengalamanActivity.y(R.id.et_tanggalmulai);
                i.b(editText, "et_tanggalmulai");
                Calendar instance = Calendar.getInstance();
                new DatePickerDialog(kelolaPengalamanActivity, new b(editText), instance.get(1), instance.get(2), instance.get(5)).show();
            } else if (i != 2) {
                int i2 = 0;
                if (i == 3) {
                    Intent intent = new Intent((KelolaPengalamanActivity) this.g, ListActivity.class);
                    intent.putExtra("type", "posisi");
                    intent.putExtra("search", 0);
                    KelolaPengalamanActivity kelolaPengalamanActivity2 = (KelolaPengalamanActivity) this.g;
                    kelolaPengalamanActivity2.startActivityForResult(intent, kelolaPengalamanActivity2.v);
                } else if (i == 4) {
                    Intent intent2 = new Intent((KelolaPengalamanActivity) this.g, ListActivity.class);
                    intent2.putExtra("type", "levelstruktural");
                    intent2.putExtra("search", 1);
                    KelolaPengalamanActivity kelolaPengalamanActivity3 = (KelolaPengalamanActivity) this.g;
                    kelolaPengalamanActivity3.startActivityForResult(intent2, kelolaPengalamanActivity3.w);
                } else if (i == 5) {
                    KelolaPengalamanActivity kelolaPengalamanActivity4 = (KelolaPengalamanActivity) this.g;
                    int i3 = KelolaPengalamanActivity.G;
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) kelolaPengalamanActivity4.y(R.id.et_nama_perusahaan);
                    i.b(autoCompleteTextView, "et_nama_perusahaan");
                    String obj = autoCompleteTextView.getText().toString();
                    if (obj != null) {
                        String obj2 = g.J(obj).toString();
                        EditText editText2 = (EditText) kelolaPengalamanActivity4.y(R.id.et_posisi);
                        i.b(editText2, "et_posisi");
                        String obj3 = editText2.getText().toString();
                        if (obj3 != null) {
                            String obj4 = g.J(obj3).toString();
                            EditText editText3 = (EditText) kelolaPengalamanActivity4.y(R.id.et_struktural);
                            i.b(editText3, "et_struktural");
                            String obj5 = editText3.getText().toString();
                            if (obj5 != null) {
                                String obj6 = g.J(obj5).toString();
                                EditText editText4 = (EditText) kelolaPengalamanActivity4.y(R.id.et_gaji);
                                i.b(editText4, "et_gaji");
                                String obj7 = editText4.getText().toString();
                                if (obj7 != null) {
                                    String obj8 = g.J(obj7).toString();
                                    EditText editText5 = (EditText) kelolaPengalamanActivity4.y(R.id.et_deskripsi);
                                    i.b(editText5, "et_deskripsi");
                                    String obj9 = editText5.getText().toString();
                                    if (obj9 != null) {
                                        String obj10 = g.J(obj9).toString();
                                        EditText editText6 = (EditText) kelolaPengalamanActivity4.y(R.id.et_tanggalmulai);
                                        i.b(editText6, "et_tanggalmulai");
                                        String obj11 = editText6.getText().toString();
                                        if (obj11 != null) {
                                            String obj12 = g.J(obj11).toString();
                                            EditText editText7 = (EditText) kelolaPengalamanActivity4.y(R.id.et_tanggalberhenti);
                                            i.b(editText7, "et_tanggalberhenti");
                                            String obj13 = editText7.getText().toString();
                                            if (obj13 != null) {
                                                String obj14 = g.J(obj13).toString();
                                                EditText editText8 = (EditText) kelolaPengalamanActivity4.y(R.id.et_posisi_lainnya);
                                                i.b(editText8, "et_posisi_lainnya");
                                                String obj15 = editText8.getText().toString();
                                                if (obj15 != null) {
                                                    String obj16 = g.J(obj15).toString();
                                                    if (obj2.length() == 0) {
                                                        str = "Perusahaan tidak boleh kosong";
                                                    } else {
                                                        if (obj4.length() == 0) {
                                                            str = "Posisi tidak boleh kosong";
                                                        } else {
                                                            if (obj6.length() == 0) {
                                                                str = "Level struktural tidak boleh kosong";
                                                            } else {
                                                                if (obj10.length() == 0) {
                                                                    str = "Deskripsi tidak boleh kosong";
                                                                } else {
                                                                    if (obj12.length() == 0) {
                                                                        str = "Tanggal mulai tidak boleh kosong";
                                                                    } else {
                                                                        String str23 = obj14.length() == 0 ? BuildConfig.FLAVOR : obj14;
                                                                        if (obj8.length() != 0) {
                                                                            z = false;
                                                                        }
                                                                        String str24 = "0";
                                                                        String str25 = z ? str24 : obj8;
                                                                        CheckBox checkBox = (CheckBox) kelolaPengalamanActivity4.y(R.id.cb_pengalaman);
                                                                        i.b(checkBox, "cb_pengalaman");
                                                                        if (!checkBox.isChecked()) {
                                                                            str24 = "1";
                                                                        }
                                                                        if (kelolaPengalamanActivity4.D) {
                                                                            if (kelolaPengalamanActivity4.A == 0) {
                                                                                int i4 = kelolaPengalamanActivity4.x;
                                                                                EditProfileTalentViewModel z2 = kelolaPengalamanActivity4.z();
                                                                                if (i4 == 0) {
                                                                                    str21 = String.valueOf(kelolaPengalamanActivity4.z);
                                                                                    str20 = String.valueOf(kelolaPengalamanActivity4.A);
                                                                                    str19 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                    str18 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                    str22 = kelolaPengalamanActivity4.B;
                                                                                } else {
                                                                                    str21 = String.valueOf(kelolaPengalamanActivity4.z);
                                                                                    String valueOf = String.valueOf(kelolaPengalamanActivity4.A);
                                                                                    str19 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                    str18 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                    str22 = kelolaPengalamanActivity4.B;
                                                                                    str20 = valueOf;
                                                                                    obj16 = BuildConfig.FLAVOR;
                                                                                }
                                                                                str9 = str22;
                                                                                str14 = str21;
                                                                                str10 = obj16;
                                                                                editProfileTalentViewModel = z2;
                                                                                str13 = str20;
                                                                                str12 = str19;
                                                                                str11 = str18;
                                                                            } else {
                                                                                int size = kelolaPengalamanActivity4.C.size();
                                                                                while (i2 < size) {
                                                                                    if (i.a(kelolaPengalamanActivity4.C.get(i2).getNamaPerusahaan(), kelolaPengalamanActivity4.B)) {
                                                                                        String idPerusahaan = kelolaPengalamanActivity4.C.get(i2).getIdPerusahaan();
                                                                                        String namaPerusahaan = kelolaPengalamanActivity4.C.get(i2).getNamaPerusahaan();
                                                                                        int i5 = kelolaPengalamanActivity4.x;
                                                                                        EditProfileTalentViewModel z3 = kelolaPengalamanActivity4.z();
                                                                                        if (i5 == 0) {
                                                                                            str16 = String.valueOf(kelolaPengalamanActivity4.z);
                                                                                            str15 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                            str17 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                        } else {
                                                                                            String valueOf2 = String.valueOf(kelolaPengalamanActivity4.z);
                                                                                            str15 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                            str17 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                            str16 = valueOf2;
                                                                                            obj16 = BuildConfig.FLAVOR;
                                                                                        }
                                                                                        str11 = str17;
                                                                                        str13 = idPerusahaan;
                                                                                        str10 = obj16;
                                                                                        str9 = namaPerusahaan;
                                                                                        str14 = str16;
                                                                                        str12 = str15;
                                                                                        editProfileTalentViewModel = z3;
                                                                                    } else {
                                                                                        i2++;
                                                                                    }
                                                                                }
                                                                                return;
                                                                            }
                                                                            editProfileTalentViewModel.o(str14, str13, str12, str11, str10, str25, obj10, obj12, str23, str24, str9);
                                                                            return;
                                                                        } else if (kelolaPengalamanActivity4.A == 0) {
                                                                            int i6 = kelolaPengalamanActivity4.x;
                                                                            EditProfileTalentViewModel z4 = kelolaPengalamanActivity4.z();
                                                                            if (i6 == 0) {
                                                                                String valueOf3 = String.valueOf(kelolaPengalamanActivity4.z);
                                                                                String valueOf4 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                str6 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                str8 = valueOf3;
                                                                                str5 = obj16;
                                                                                str7 = valueOf4;
                                                                            } else {
                                                                                String valueOf5 = String.valueOf(kelolaPengalamanActivity4.z);
                                                                                String valueOf6 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                str6 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                str8 = valueOf5;
                                                                                str7 = valueOf6;
                                                                                str5 = BuildConfig.FLAVOR;
                                                                            }
                                                                            z4.k(str8, obj2, str7, str6, str5, str25, obj10, obj12, str23, str24);
                                                                            return;
                                                                        } else {
                                                                            int size2 = kelolaPengalamanActivity4.C.size();
                                                                            while (i2 < size2) {
                                                                                if (i.a(kelolaPengalamanActivity4.C.get(i2).getNamaPerusahaan(), kelolaPengalamanActivity4.B)) {
                                                                                    String idPerusahaan2 = kelolaPengalamanActivity4.C.get(i2).getIdPerusahaan();
                                                                                    String namaPerusahaan2 = kelolaPengalamanActivity4.C.get(i2).getNamaPerusahaan();
                                                                                    int i7 = kelolaPengalamanActivity4.x;
                                                                                    EditProfileTalentViewModel z5 = kelolaPengalamanActivity4.z();
                                                                                    if (i7 == 0) {
                                                                                        String valueOf7 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                        str3 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                        str4 = valueOf7;
                                                                                        str2 = obj16;
                                                                                    } else {
                                                                                        String valueOf8 = String.valueOf(kelolaPengalamanActivity4.x);
                                                                                        str3 = String.valueOf(kelolaPengalamanActivity4.y);
                                                                                        str4 = valueOf8;
                                                                                        str2 = BuildConfig.FLAVOR;
                                                                                    }
                                                                                    z5.k(idPerusahaan2, namaPerusahaan2, str4, str3, str2, str25, obj10, obj12, str23, str24);
                                                                                    return;
                                                                                }
                                                                                i2++;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Toast.makeText(kelolaPengalamanActivity4, str, 0).show();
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
                        }
                        throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    throw new q("null cannot be cast to non-null type kotlin.CharSequence");
                } else {
                    throw null;
                }
            } else {
                KelolaPengalamanActivity kelolaPengalamanActivity5 = (KelolaPengalamanActivity) this.g;
                EditText editText9 = (EditText) kelolaPengalamanActivity5.y(R.id.et_tanggalberhenti);
                i.b(editText9, "et_tanggalberhenti");
                Calendar instance2 = Calendar.getInstance();
                new DatePickerDialog(kelolaPengalamanActivity5, new b(editText9), instance2.get(1), instance2.get(2), instance2.get(5)).show();
            }
        } else {
            ((KelolaPengalamanActivity) this.g).finish();
        }
    }
}
