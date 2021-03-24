package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.KelolaPendidikanActivity;
import com.karumi.dexter.R;
import com.whiteelephant.monthpicker.MonthPickerView;
import com.whiteelephant.monthpicker.YearPickerView;
import java.util.Calendar;
import java.util.Objects;
import o0.a.a.d.f.z0.c;
import o0.j.a.d;
import o0.j.a.l;
import o0.j.a.n;
import p0.d0.g;
import p0.q;
import p0.z.c.i;
import p0.z.c.r;

/* renamed from: w  reason: default package */
/* compiled from: java-style lambda group */
public final class w implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public w(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        TextView textView;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        EditProfileTalentViewModel editProfileTalentViewModel;
        String str6;
        EditProfileTalentViewModel editProfileTalentViewModel2;
        String str7;
        int i = this.f;
        if (i != 0) {
            boolean z = true;
            if (i != 1) {
                int i2 = 0;
                if (i == 2) {
                    Intent intent = new Intent((KelolaPendidikanActivity) this.g, ListActivity.class);
                    intent.putExtra("type", "programstudi");
                    intent.putExtra("search", 0);
                    KelolaPendidikanActivity kelolaPendidikanActivity = (KelolaPendidikanActivity) this.g;
                    kelolaPendidikanActivity.startActivityForResult(intent, kelolaPendidikanActivity.w);
                } else if (i != 3) {
                    String str8 = null;
                    if (i == 4) {
                        KelolaPendidikanActivity kelolaPendidikanActivity2 = (KelolaPendidikanActivity) this.g;
                        int i3 = KelolaPendidikanActivity.C;
                        EditText editText = (EditText) kelolaPendidikanActivity2.y(R.id.et_nama_instansi);
                        i.b(editText, "et_nama_instansi");
                        String obj = editText.getText().toString();
                        if (obj != null) {
                            String obj2 = g.J(obj).toString();
                            String valueOf = String.valueOf(kelolaPendidikanActivity2.y);
                            EditText editText2 = (EditText) kelolaPendidikanActivity2.y(R.id.et_program_studi);
                            i.b(editText2, "et_program_studi");
                            String obj3 = editText2.getText().toString();
                            if (obj3 != null) {
                                String obj4 = g.J(obj3).toString();
                                EditText editText3 = (EditText) kelolaPendidikanActivity2.y(R.id.et_kelulusan);
                                i.b(editText3, "et_kelulusan");
                                String obj5 = editText3.getText().toString();
                                if (obj5 != null) {
                                    String obj6 = g.J(obj5).toString();
                                    EditText editText4 = (EditText) kelolaPendidikanActivity2.y(R.id.et_ipk);
                                    i.b(editText4, "et_ipk");
                                    String obj7 = editText4.getText().toString();
                                    if (obj7 != null) {
                                        String obj8 = g.J(obj7).toString();
                                        if (obj2.length() == 0) {
                                            str = "Nama instansi tidak boleh kosong";
                                        } else {
                                            if (valueOf.length() == 0) {
                                                str = "Jenjang pendidikan tidak boleh kosong";
                                            } else {
                                                if (obj6.length() == 0) {
                                                    str = "Tahun kelulusan tidak boleh kosong";
                                                } else {
                                                    String str9 = "0";
                                                    if (!kelolaPendidikanActivity2.z) {
                                                        if (!(!i.a(valueOf, "1")) || !(!i.a(valueOf, "2")) || !(!i.a(valueOf, "3"))) {
                                                            str7 = obj6 + "-01";
                                                            editProfileTalentViewModel2 = kelolaPendidikanActivity2.z();
                                                            str6 = str9;
                                                        } else {
                                                            if (!(obj4.length() == 0)) {
                                                                if (obj8.length() != 0) {
                                                                    z = false;
                                                                }
                                                                if (!z) {
                                                                    EditProfileTalentViewModel z2 = kelolaPendidikanActivity2.z();
                                                                    str6 = String.valueOf(kelolaPendidikanActivity2.x);
                                                                    editProfileTalentViewModel2 = z2;
                                                                    str7 = obj6 + "-01";
                                                                    str9 = obj8;
                                                                }
                                                                str = "IPK tidak boleh kosong";
                                                            }
                                                        }
                                                        editProfileTalentViewModel2.j(str6, obj2, valueOf, str7, str9);
                                                        return;
                                                    }
                                                    if (!(!i.a(valueOf, "SD")) || !(!i.a(valueOf, "SMP")) || !(!i.a(valueOf, "SMA/SMK"))) {
                                                        EditProfileTalentViewModel z3 = kelolaPendidikanActivity2.z();
                                                        Pendidikan pendidikan = kelolaPendidikanActivity2.A;
                                                        if (pendidikan != null) {
                                                            str8 = pendidikan.getIdUserPendidikan();
                                                        }
                                                        if (str8 != null) {
                                                            editProfileTalentViewModel = z3;
                                                            str5 = str8;
                                                            str4 = str9;
                                                            str2 = str4;
                                                            str3 = obj6 + "-01";
                                                        } else {
                                                            throw new q("null cannot be cast to non-null type kotlin.String");
                                                        }
                                                    } else {
                                                        if (!(obj4.length() == 0)) {
                                                            if (obj8.length() != 0) {
                                                                z = false;
                                                            }
                                                            if (!z) {
                                                                EditProfileTalentViewModel z4 = kelolaPendidikanActivity2.z();
                                                                Pendidikan pendidikan2 = kelolaPendidikanActivity2.A;
                                                                if (pendidikan2 != null) {
                                                                    str8 = pendidikan2.getIdUserPendidikan();
                                                                }
                                                                if (str8 != null) {
                                                                    str4 = String.valueOf(kelolaPendidikanActivity2.x);
                                                                    editProfileTalentViewModel = z4;
                                                                    str5 = str8;
                                                                    str3 = obj6 + "-01";
                                                                    str2 = obj8;
                                                                } else {
                                                                    throw new q("null cannot be cast to non-null type kotlin.String");
                                                                }
                                                            }
                                                            str = "IPK tidak boleh kosong";
                                                        }
                                                    }
                                                    editProfileTalentViewModel.n(str5, str4, obj2, valueOf, str3, str2);
                                                    return;
                                                    str = "Program studi tidak boleh kosong";
                                                }
                                            }
                                        }
                                        Toast.makeText(kelolaPendidikanActivity2, str, 0).show();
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
                    throw null;
                } else {
                    KelolaPendidikanActivity kelolaPendidikanActivity3 = (KelolaPendidikanActivity) this.g;
                    int i4 = KelolaPendidikanActivity.C;
                    Objects.requireNonNull(kelolaPendidikanActivity3);
                    Calendar instance = Calendar.getInstance();
                    r rVar = new r();
                    rVar.f = instance.get(1);
                    d.a aVar = new d.a(kelolaPendidikanActivity3, new c(kelolaPendidikanActivity3, rVar), rVar.f, 0);
                    aVar.h = true;
                    aVar.f = 1950;
                    aVar.g = 2030;
                    aVar.i = "Tahun Kelulusan";
                    int i5 = aVar.e;
                    if (i5 >= 0) {
                        int i6 = aVar.c;
                        if (i6 < 0 || i6 > i5) {
                            throw new IllegalArgumentException("Activated month should always in between Minimum and maximum month.");
                        }
                        int i7 = aVar.d;
                        if (i7 < 1950 || i7 > 2030) {
                            throw new IllegalArgumentException("Activated year should always in between Minimum year and maximum year.");
                        }
                        d dVar = new d(aVar.a, aVar.b, aVar.d, aVar.c, null);
                        aVar.j = dVar;
                        if (aVar.h) {
                            MonthPickerView monthPickerView = dVar.i;
                            monthPickerView.g.setVisibility(8);
                            monthPickerView.f.setVisibility(0);
                            monthPickerView.i.setVisibility(8);
                            monthPickerView.j.setTextColor(monthPickerView.l);
                            aVar.e = 0;
                            aVar.c = 0;
                        }
                        MonthPickerView monthPickerView2 = aVar.j.i;
                        Objects.requireNonNull(monthPickerView2);
                        l lVar = monthPickerView2.h;
                        Objects.requireNonNull(lVar);
                        lVar.f = 0;
                        d dVar2 = aVar.j;
                        int i8 = aVar.e;
                        MonthPickerView monthPickerView3 = dVar2.i;
                        Objects.requireNonNull(monthPickerView3);
                        if (i8 > 11 || i8 < 0) {
                            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
                        }
                        l lVar2 = monthPickerView3.h;
                        Objects.requireNonNull(lVar2);
                        if (i8 > 11 || i8 < 0) {
                            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
                        }
                        lVar2.g = i8;
                        d dVar3 = aVar.j;
                        int i9 = aVar.f;
                        YearPickerView.b bVar = dVar3.i.f.f;
                        bVar.i = i9;
                        bVar.k = (bVar.j - i9) + 1;
                        bVar.notifyDataSetInvalidated();
                        d dVar4 = aVar.j;
                        int i10 = aVar.g;
                        YearPickerView.b bVar2 = dVar4.i.f.f;
                        bVar2.j = i10;
                        bVar2.k = (i10 - bVar2.i) + 1;
                        bVar2.notifyDataSetInvalidated();
                        d dVar5 = aVar.j;
                        int i11 = aVar.c;
                        MonthPickerView monthPickerView4 = dVar5.i;
                        Objects.requireNonNull(monthPickerView4);
                        if (i11 < 0 || i11 > 11) {
                            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
                        }
                        l lVar3 = monthPickerView4.h;
                        Objects.requireNonNull(lVar3);
                        if (i11 < 0 || i11 > 11) {
                            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
                        }
                        lVar3.h = i11;
                        monthPickerView4.i.setText(monthPickerView4.u[i11]);
                        d dVar6 = aVar.j;
                        int i12 = aVar.d;
                        MonthPickerView monthPickerView5 = dVar6.i;
                        YearPickerView.b bVar3 = monthPickerView5.f.f;
                        if (i12 < bVar3.i || i12 > bVar3.j) {
                            throw new IllegalArgumentException("activated date is not in range");
                        }
                        bVar3.h = i12;
                        YearPickerView yearPickerView = YearPickerView.this;
                        YearPickerView.b bVar4 = yearPickerView.f;
                        if (bVar4.h != i12) {
                            bVar4.h = i12;
                            bVar4.notifyDataSetChanged();
                        }
                        yearPickerView.post(new n(yearPickerView, i12));
                        monthPickerView5.j.setText(Integer.toString(i12));
                        String str10 = aVar.i;
                        if (str10 != null) {
                            d dVar7 = aVar.j;
                            String trim = str10.trim();
                            MonthPickerView monthPickerView6 = dVar7.i;
                            Objects.requireNonNull(monthPickerView6);
                            if (trim == null || trim.trim().length() <= 0) {
                                textView = monthPickerView6.k;
                                i2 = 8;
                            } else {
                                monthPickerView6.k.setText(trim);
                                textView = monthPickerView6.k;
                            }
                            textView.setVisibility(i2);
                        }
                        aVar.j.show();
                        return;
                    }
                    throw new IllegalArgumentException("Minimum month should always smaller then maximum month.");
                }
            } else {
                Intent intent2 = new Intent((KelolaPendidikanActivity) this.g, ListActivity.class);
                intent2.putExtra("type", "jenjangpendidikan");
                intent2.putExtra("search", 1);
                KelolaPendidikanActivity kelolaPendidikanActivity4 = (KelolaPendidikanActivity) this.g;
                kelolaPendidikanActivity4.startActivityForResult(intent2, kelolaPendidikanActivity4.v);
            }
        } else {
            ((KelolaPendidikanActivity) this.g).finish();
        }
    }
}
