package com.csdev.ekrutes.generalui.list;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListData;
import com.csdev.ekrutes.data.model.ProvKot;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import m0.a.a.c.a.a0;
import m0.a.a.c.a.b0;
import m0.a.a.c.a.c0;
import m0.a.a.c.a.d;
import m0.a.a.c.a.d0;
import m0.a.a.c.a.e0;
import m0.a.a.c.a.f0;
import m0.a.a.c.a.g0;
import m0.a.a.c.a.h0;
import m0.a.a.c.a.i0;
import m0.a.a.c.a.j0;
import m0.a.a.c.a.k0;
import m0.a.a.c.a.l0;
import m0.a.a.c.a.m;
import m0.a.a.c.a.n;
import m0.a.a.c.a.o;
import m0.a.a.c.a.p;
import m0.a.a.c.a.q;
import m0.a.a.c.a.r;
import m0.a.a.c.a.s;
import m0.a.a.c.a.t;
import m0.a.a.c.a.v;
import m0.a.a.c.a.w;
import m0.a.a.c.a.x;
import m0.a.a.c.a.z;
import m0.a.a.e.h.f;
import n0.a.a.a.u0.m.o1.c;
import n0.g;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class ListActivity extends f {
    public static final /* synthetic */ int A = 0;
    public final g u = m0.k.a.a.X1(h.NONE, new a(this, null, null));
    public v v;
    public final ArrayList<ListData> w = new ArrayList<>();
    public String x;
    public int y;
    public HashMap z;

    public static final class a extends j implements n0.z.b.a<ListViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public ListViewModel invoke() {
            return c.J(this.g, u.a(ListViewModel.class), null, null);
        }
    }

    public static final void A(ListActivity listActivity, List list) {
        Objects.requireNonNull(listActivity);
        listActivity.v = new v(new m(listActivity));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            listActivity.w.add(new ListData(String.valueOf(((ProvKot) list.get(i)).getId()), ((ProvKot) list.get(i)).getValue(), false));
        }
        v vVar = listActivity.v;
        if (vVar != null) {
            vVar.l(listActivity.w);
            RecyclerView recyclerView = (RecyclerView) listActivity.y(2131362361);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            v vVar2 = listActivity.v;
            if (vVar2 != null) {
                recyclerView.setAdapter(vVar2);
                ((EditText) listActivity.y(2131362104)).addTextChangedListener(new n(listActivity));
                return;
            }
            i.g("listAdapter");
            throw null;
        }
        i.g("listAdapter");
        throw null;
    }

    public static final /* synthetic */ v z(ListActivity listActivity) {
        v vVar = listActivity.v;
        if (vVar != null) {
            return vVar;
        }
        i.g("listAdapter");
        throw null;
    }

    public final ListViewModel B() {
        return (ListViewModel) this.u.getValue();
    }

    @Override // androidx.activity.ComponentActivity, s0.b.c.h, s0.l.b.e, s0.h.b.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131558491);
    }

    @Override // m0.a.a.e.h.f
    public void x() {
        B().e.d(this, new p(this));
        B().f.d(this, new q(this));
        B().g.d(this, new r(this));
        B().h.d(this, new i0(0, this));
        B().i.d(this, new i0(1, this));
        B().j.d(this, new i0(2, this));
        B().k.d(this, new s(this));
        B().l.d(this, new t(this));
        String stringExtra = getIntent().getStringExtra("type");
        if (stringExtra != null) {
            this.x = stringExtra;
            this.y = getIntent().getIntExtra("search", 0);
            m0.a.a.b.c.a aVar = m0.a.a.b.c.a.f;
            String str = this.x;
            if (str != null) {
                switch (str.hashCode()) {
                    case -2119229160:
                        if (str.equals("jenjangpendidikan")) {
                            this.v = new v(new d(this));
                            ListData listData = new ListData("1", "SD", false);
                            ListData listData2 = new ListData("2", "SMP / SLTP", false);
                            ListData listData3 = new ListData("3", "SMA / SMK / SLTA / SMEA / MA", false);
                            ListData listData4 = new ListData("4", "Diploma (1 / 2 / 3)", false);
                            ListData listData5 = new ListData("5", "Sarjana (S1 / D4)", false);
                            ListData listData6 = new ListData("6", "Master (S2)", false);
                            ListData listData7 = new ListData("7", "Doktoral (S3)", false);
                            this.w.add(listData);
                            this.w.add(listData2);
                            this.w.add(listData3);
                            this.w.add(listData4);
                            this.w.add(listData5);
                            this.w.add(listData6);
                            this.w.add(listData7);
                            v vVar = this.v;
                            if (vVar != null) {
                                vVar.l(this.w);
                                RecyclerView recyclerView = (RecyclerView) y(2131362361);
                                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                                recyclerView.setHasFixedSize(true);
                                v vVar2 = this.v;
                                if (vVar2 != null) {
                                    recyclerView.setAdapter(vVar2);
                                    break;
                                } else {
                                    i.g("listAdapter");
                                    throw null;
                                }
                            } else {
                                i.g("listAdapter");
                                throw null;
                            }
                        }
                        break;
                    case -1396533818:
                        if (str.equals("bahasa")) {
                            ListViewModel B = B();
                            B.d.i(aVar);
                            v0.a.j.a i = B.i();
                            m0.a.a.b.d.a aVar2 = B.o;
                            String str2 = B.n;
                            if (str2 != null) {
                                m0.a.a.e.f.e(i, aVar2.a.a.b(str2), new w(B), null, new x(B), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case -987484892:
                        if (str.equals("provinsi")) {
                            ListViewModel B2 = B();
                            B2.d.i(aVar);
                            v0.a.j.a i2 = B2.i();
                            m0.a.a.b.d.a aVar3 = B2.o;
                            String str3 = B2.n;
                            if (str3 != null) {
                                m0.a.a.e.f.e(i2, aVar3.a.a.v(str3), new k0(B2), null, new l0(B2), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case -982461013:
                        if (str.equals("posisi")) {
                            ListViewModel B3 = B();
                            B3.d.i(aVar);
                            v0.a.j.a i3 = B3.i();
                            m0.a.a.b.d.a aVar4 = B3.o;
                            String str4 = B3.n;
                            if (str4 != null) {
                                m0.a.a.e.f.e(i3, aVar4.a.a.R(str4, BuildConfig.FLAVOR), new g0(B3), null, new h0(B3), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case -407417767:
                        if (str.equals("levelstruktural")) {
                            ListViewModel B4 = B();
                            B4.d.i(aVar);
                            v0.a.j.a i4 = B4.i();
                            m0.a.a.b.d.a aVar5 = B4.o;
                            String str5 = B4.n;
                            if (str5 != null) {
                                m0.a.a.e.f.e(i4, aVar5.a.a.Q(str5), new e0(B4), null, new f0(B4), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case -177901333:
                        if (str.equals("keahlian")) {
                            ListViewModel B5 = B();
                            B5.d.i(aVar);
                            v0.a.j.a i5 = B5.i();
                            m0.a.a.b.d.a aVar6 = B5.o;
                            String str6 = B5.n;
                            if (str6 != null) {
                                m0.a.a.e.f.e(i5, aVar6.a.a.s(str6), new m0.a.a.c.a.y(B5), null, new z(B5), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case 3298001:
                        if (str.equals("kota")) {
                            int intExtra = getIntent().getIntExtra("id_provinsi", 0);
                            ListViewModel B6 = B();
                            B6.d.i(aVar);
                            v0.a.j.a i6 = B6.i();
                            m0.a.a.b.d.a aVar7 = B6.o;
                            String str7 = B6.n;
                            if (str7 != null) {
                                m0.a.a.e.f.e(i6, aVar7.a.a.E(str7, intExtra), new c0(B6), null, new d0(B6), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case 355332437:
                        if (str.equals("kecamatan")) {
                            int intExtra2 = getIntent().getIntExtra("id_kota", 0);
                            ListViewModel B7 = B();
                            B7.d.i(aVar);
                            v0.a.j.a i7 = B7.i();
                            m0.a.a.b.d.a aVar8 = B7.o;
                            String str8 = B7.n;
                            if (str8 != null) {
                                m0.a.a.e.f.e(i7, aVar8.a.a.q(str8, intExtra2), new a0(B7), null, new b0(B7), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                    case 776220166:
                        if (str.equals("jeniskelamin")) {
                            this.v = new v(new m0.a.a.c.a.c(this));
                            ListData listData8 = new ListData("1", "Pria", false);
                            ListData listData9 = new ListData("2", "Wanita", false);
                            this.w.add(listData8);
                            this.w.add(listData9);
                            v vVar3 = this.v;
                            if (vVar3 != null) {
                                vVar3.l(this.w);
                                RecyclerView recyclerView2 = (RecyclerView) y(2131362361);
                                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
                                recyclerView2.setHasFixedSize(true);
                                v vVar4 = this.v;
                                if (vVar4 != null) {
                                    recyclerView2.setAdapter(vVar4);
                                    break;
                                } else {
                                    i.g("listAdapter");
                                    throw null;
                                }
                            } else {
                                i.g("listAdapter");
                                throw null;
                            }
                        }
                        break;
                    case 1291739573:
                        if (str.equals("programstudi")) {
                            ListViewModel B8 = B();
                            B8.d.i(aVar);
                            v0.a.j.a i8 = B8.i();
                            m0.a.a.b.d.a aVar9 = B8.o;
                            String str9 = B8.n;
                            if (str9 != null) {
                                m0.a.a.e.f.e(i8, aVar9.a.a.n(str9), new i0(B8), null, new j0(B8), 4);
                                break;
                            } else {
                                i.f("token");
                                throw null;
                            }
                        }
                        break;
                }
                if (this.y == 1) {
                    EditText editText = (EditText) y(2131362104);
                    i.b(editText, "et_search");
                    editText.setVisibility(8);
                }
                ((Toolbar) y(2131362466)).setNavigationOnClickListener(new o(this));
                return;
            }
            i.g("type");
            throw null;
        }
        throw new n0.q("null cannot be cast to non-null type kotlin.String");
    }

    public View y(int i) {
        if (this.z == null) {
            this.z = new HashMap();
        }
        View view = (View) this.z.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.z.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
