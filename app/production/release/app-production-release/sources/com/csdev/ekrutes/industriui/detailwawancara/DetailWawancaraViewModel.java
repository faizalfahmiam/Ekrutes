package com.csdev.ekrutes.industriui.detailwawancara;

import b1.a0;
import com.csdev.ekrutes.data.model.DetailWawancara;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.e.f;
import m0.a.a.e.g;
import m0.a.a.e.h.e;
import n0.t;
import n0.z.b.l;
import n0.z.b.q;
import n0.z.c.i;
import n0.z.c.j;
import org.json.JSONObject;
import y0.h0;

public final class DetailWawancaraViewModel extends BaseViewModel {
    public g<m0.a.a.b.c.a> d;
    public g<m0.a.a.b.c.a> e;
    public g<DetailWawancara> f;
    public g<String> g;
    public final String h;
    public final m0.a.a.b.d.a i;

    public static final class a extends j implements l<e, t> {
        public final /* synthetic */ DetailWawancaraViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(DetailWawancaraViewModel detailWawancaraViewModel) {
            super(1);
            this.g = detailWawancaraViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(e eVar) {
            g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar;
            e eVar2 = eVar;
            if (eVar2 != null) {
                if (eVar2.a) {
                    this.g.g.i(eVar2.b);
                    gVar = this.g.e;
                    aVar = m0.a.a.b.c.a.g;
                } else {
                    this.g.g.i(eVar2.b);
                    gVar = this.g.e;
                    aVar = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar);
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ DetailWawancaraViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(DetailWawancaraViewModel detailWawancaraViewModel) {
            super(3);
            this.g = detailWawancaraViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // n0.z.b.q
        public t g(Throwable th, Integer num, b1.l lVar) {
            h0 h0Var;
            Throwable th2 = th;
            int intValue = num.intValue();
            b1.l lVar2 = lVar;
            String str = null;
            if (th2 == null) {
                i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.e.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        i.b(string, "jsonObject.getString(\"error\")");
                        this.g.g.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                i.f("http");
                throw null;
            }
        }
    }

    public DetailWawancaraViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.i = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            this.h = m0.b.a.a.a.J(aVar, m0.b.a.a.a.s("Bearer "));
            return;
        }
        i.f("repository");
        throw null;
    }

    public final void j(String str, String str2, String str3, String str4) {
        if (str == null) {
            i.f("idUndangan");
            throw null;
        } else if (str3 == null) {
            i.f("keterangan");
            throw null;
        } else if (str4 != null) {
            this.e.i(m0.a.a.b.c.a.f);
            v0.a.j.a i2 = i();
            m0.a.a.b.d.a aVar = this.i;
            String str5 = this.h;
            if (str5 != null) {
                f.e(i2, aVar.a.a.Y(str5, str, str2, str3, str4), new a(this), null, new b(this), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            i.f("reschedule");
            throw null;
        }
    }
}
