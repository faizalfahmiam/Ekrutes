package com.csdev.ekrutes.industriui.editprofiletalent;

import b1.a0;
import com.csdev.ekrutes.data.model.Auth;
import com.csdev.ekrutes.data.model.BahasaUser;
import com.csdev.ekrutes.data.model.Ekspektasi;
import com.csdev.ekrutes.data.model.InformasiPribadi;
import com.csdev.ekrutes.data.model.KeahlianUser;
import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.data.model.Perusahaan;
import com.csdev.ekrutes.data.model.ProvKot;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import java.util.List;
import n0.t;
import n0.z.b.q;
import org.json.JSONObject;
import s0.o.o;
import y0.h0;

public final class EditProfileTalentViewModel extends BaseViewModel {
    public o<List<Pengalaman>> d;
    public m0.a.a.e.g<Ekspektasi> e;
    public o<List<ProvKot>> f;
    public o<List<ProvKot>> g;
    public o<List<KeahlianUser>> h;
    public o<List<BahasaUser>> i;
    public o<List<Pendidikan>> j;
    public o<InformasiPribadi> k;
    public m0.a.a.e.g<List<Perusahaan>> l;
    public m0.a.a.e.g<m0.a.a.b.c.a> m;
    public m0.a.a.e.g<m0.a.a.b.c.a> n;
    public m0.a.a.e.g<m0.a.a.b.c.a> o;
    public m0.a.a.e.g<Boolean> p;
    public m0.a.a.e.g<String> q;
    public m0.a.a.e.g<Auth> r;
    public final String s;
    public final m0.a.a.b.d.a t;

    public static final class a extends n0.z.c.j implements n0.z.b.l<m0.a.a.e.h.e, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(1);
            this.g = editProfileTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.e eVar) {
            m0.a.a.e.g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar;
            m0.a.a.e.h.e eVar2 = eVar;
            if (eVar2 != null) {
                if (eVar2.a) {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.m;
                    aVar = m0.a.a.b.c.a.g;
                } else {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.m;
                    aVar = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar);
                return t.a;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class b extends n0.z.c.j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(3);
            this.g = editProfileTalentViewModel;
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
                n0.z.c.i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.m.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        n0.z.c.i.b(string, "jsonObject.getString(\"error\")");
                        this.g.q.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                n0.z.c.i.f("http");
                throw null;
            }
        }
    }

    public static final class c extends n0.z.c.j implements n0.z.b.l<m0.a.a.e.h.e, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(1);
            this.g = editProfileTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.e eVar) {
            m0.a.a.e.g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar;
            m0.a.a.e.h.e eVar2 = eVar;
            if (eVar2 != null) {
                if (eVar2.a) {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.o;
                    aVar = m0.a.a.b.c.a.g;
                } else {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.o;
                    aVar = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar);
                return t.a;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class d extends n0.z.c.j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(3);
            this.g = editProfileTalentViewModel;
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
                n0.z.c.i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.o.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        n0.z.c.i.b(string, "jsonObject.getString(\"error\")");
                        this.g.q.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                n0.z.c.i.f("http");
                throw null;
            }
        }
    }

    public static final class e extends n0.z.c.j implements n0.z.b.l<m0.a.a.e.h.a<Auth>, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(1);
            this.g = editProfileTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.a<Auth> aVar) {
            m0.a.a.e.g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar2;
            m0.a.a.e.h.a<Auth> aVar3 = aVar;
            if (aVar3 != null) {
                if (aVar3.a) {
                    this.g.r.i(aVar3.c);
                    gVar = this.g.n;
                    aVar2 = m0.a.a.b.c.a.g;
                } else {
                    this.g.q.i(aVar3.b);
                    gVar = this.g.n;
                    aVar2 = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar2);
                return t.a;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class f extends n0.z.c.j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(3);
            this.g = editProfileTalentViewModel;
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
                n0.z.c.i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.n.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        n0.z.c.i.b(string, "jsonObject.getString(\"error\")");
                        this.g.q.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                n0.z.c.i.f("http");
                throw null;
            }
        }
    }

    public static final class g extends n0.z.c.j implements n0.z.b.l<m0.a.a.e.h.a<InformasiPribadi>, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(1);
            this.g = editProfileTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.a<InformasiPribadi> aVar) {
            m0.a.a.e.g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar2;
            m0.a.a.e.h.a<InformasiPribadi> aVar3 = aVar;
            if (aVar3 != null) {
                if (aVar3.a) {
                    this.g.k.i(aVar3.c);
                    gVar = this.g.m;
                    aVar2 = m0.a.a.b.c.a.g;
                } else {
                    this.g.q.i(aVar3.b);
                    gVar = this.g.m;
                    aVar2 = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar2);
                return t.a;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class h extends n0.z.c.j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(3);
            this.g = editProfileTalentViewModel;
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
                n0.z.c.i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.m.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        n0.z.c.i.b(string, "jsonObject.getString(\"error\")");
                        this.g.q.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                n0.z.c.i.f("http");
                throw null;
            }
        }
    }

    public static final class i extends n0.z.c.j implements n0.z.b.l<m0.a.a.e.h.e, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(1);
            this.g = editProfileTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.e eVar) {
            m0.a.a.e.g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar;
            m0.a.a.e.h.e eVar2 = eVar;
            if (eVar2 != null) {
                if (eVar2.a) {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.m;
                    aVar = m0.a.a.b.c.a.g;
                } else {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.m;
                    aVar = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar);
                return t.a;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class j extends n0.z.c.j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(3);
            this.g = editProfileTalentViewModel;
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
                n0.z.c.i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.m.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        n0.z.c.i.b(string, "jsonObject.getString(\"error\")");
                        this.g.q.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                n0.z.c.i.f("http");
                throw null;
            }
        }
    }

    public static final class k extends n0.z.c.j implements n0.z.b.l<m0.a.a.e.h.e, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public k(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(1);
            this.g = editProfileTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.e eVar) {
            m0.a.a.e.g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar;
            m0.a.a.e.h.e eVar2 = eVar;
            if (eVar2 != null) {
                if (eVar2.a) {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.m;
                    aVar = m0.a.a.b.c.a.g;
                } else {
                    this.g.q.i(eVar2.b);
                    gVar = this.g.m;
                    aVar = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar);
                return t.a;
            }
            n0.z.c.i.f("it");
            throw null;
        }
    }

    public static final class l extends n0.z.c.j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ EditProfileTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public l(EditProfileTalentViewModel editProfileTalentViewModel) {
            super(3);
            this.g = editProfileTalentViewModel;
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
                n0.z.c.i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.m.i(m0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        n0.z.c.i.b(string, "jsonObject.getString(\"error\")");
                        this.g.q.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                n0.z.c.i.f("http");
                throw null;
            }
        }
    }

    public EditProfileTalentViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.t = aVar;
            this.d = new o<>();
            new m0.a.a.e.g();
            this.e = new m0.a.a.e.g<>();
            this.f = new o<>();
            this.g = new o<>();
            this.h = new o<>();
            this.i = new o<>();
            this.j = new o<>();
            new o();
            this.k = new o<>();
            this.l = new m0.a.a.e.g<>();
            this.m = new m0.a.a.e.g<>();
            this.n = new m0.a.a.e.g<>();
            this.o = new m0.a.a.e.g<>();
            this.p = new m0.a.a.e.g<>();
            this.q = new m0.a.a.e.g<>();
            this.r = new m0.a.a.e.g<>();
            this.s = m0.b.a.a.a.J(aVar, m0.b.a.a.a.s("Bearer "));
            return;
        }
        n0.z.c.i.f("repository");
        throw null;
    }

    public final void j(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            n0.z.c.i.f("idProgramStudiRef");
            throw null;
        } else if (str2 == null) {
            n0.z.c.i.f("namaInstitusi");
            throw null;
        } else if (str3 == null) {
            n0.z.c.i.f("jenjangPendidikan");
            throw null;
        } else if (str4 == null) {
            n0.z.c.i.f("tahunKelulusan");
            throw null;
        } else if (str5 != null) {
            this.m.i(m0.a.a.b.c.a.f);
            v0.a.j.a i2 = i();
            m0.a.a.b.d.a aVar = this.t;
            String str6 = this.s;
            if (str6 != null) {
                m0.a.a.e.f.e(i2, aVar.a.a.g0(str6, str, str2, str3, str4, str5), new a(this), null, new b(this), 4);
            } else {
                n0.z.c.i.f("token");
                throw null;
            }
        } else {
            n0.z.c.i.f("ipkDiperoleh");
            throw null;
        }
    }

    public final void k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        if (str == null) {
            n0.z.c.i.f("idPerusahaan");
            throw null;
        } else if (str2 == null) {
            n0.z.c.i.f("namaPerusahaan");
            throw null;
        } else if (str3 == null) {
            n0.z.c.i.f("idPosisi");
            throw null;
        } else if (str4 == null) {
            n0.z.c.i.f("idStruktural");
            throw null;
        } else if (str5 == null) {
            n0.z.c.i.f("customJabatan");
            throw null;
        } else if (str6 == null) {
            n0.z.c.i.f("nominal");
            throw null;
        } else if (str7 == null) {
            n0.z.c.i.f("deskripsi");
            throw null;
        } else if (str8 == null) {
            n0.z.c.i.f("mulaiKekerja");
            throw null;
        } else if (str9 != null) {
            this.o.i(m0.a.a.b.c.a.f);
            v0.a.j.a i2 = i();
            m0.a.a.b.d.a aVar = this.t;
            String str11 = this.s;
            if (str11 != null) {
                m0.a.a.e.f.e(i2, aVar.a.a.d(str11, str, str2, str3, str4, str5, str6, str7, str8, str9, str10), new c(this), null, new d(this), 4);
            } else {
                n0.z.c.i.f("token");
                throw null;
            }
        } else {
            n0.z.c.i.f("berhentiBekerja");
            throw null;
        }
    }

    public final void l() {
        this.n.i(m0.a.a.b.c.a.f);
        v0.a.j.a i2 = i();
        m0.a.a.b.d.a aVar = this.t;
        String str = this.s;
        if (str != null) {
            m0.a.a.e.f.e(i2, aVar.a.a.L(str), new e(this), null, new f(this), 4);
        } else {
            n0.z.c.i.f("token");
            throw null;
        }
    }

    public final void m() {
        this.m.i(m0.a.a.b.c.a.f);
        v0.a.j.a i2 = i();
        m0.a.a.b.d.a aVar = this.t;
        String str = this.s;
        if (str != null) {
            m0.a.a.e.f.e(i2, aVar.a.a.b0(str), new g(this), null, new h(this), 4);
        } else {
            n0.z.c.i.f("token");
            throw null;
        }
    }

    public final void n(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null) {
            n0.z.c.i.f("idUserPendidikan");
            throw null;
        } else if (str2 == null) {
            n0.z.c.i.f("idProgramStudiRef");
            throw null;
        } else if (str3 == null) {
            n0.z.c.i.f("namaInstitusi");
            throw null;
        } else if (str4 == null) {
            n0.z.c.i.f("jenjangPendidikan");
            throw null;
        } else if (str5 == null) {
            n0.z.c.i.f("tahunKelulusan");
            throw null;
        } else if (str6 != null) {
            this.m.i(m0.a.a.b.c.a.f);
            v0.a.j.a i2 = i();
            m0.a.a.b.d.a aVar = this.t;
            String str7 = this.s;
            if (str7 != null) {
                m0.a.a.e.f.e(i2, aVar.a.a.d0(str7, str, str2, str3, str4, str5, str6), new i(this), null, new j(this), 4);
            } else {
                n0.z.c.i.f("token");
                throw null;
            }
        } else {
            n0.z.c.i.f("ipkDiperoleh");
            throw null;
        }
    }

    public final void o(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (str == null) {
            n0.z.c.i.f("idUserPengalaman");
            throw null;
        } else if (str2 == null) {
            n0.z.c.i.f("idPerusahaan");
            throw null;
        } else if (str3 == null) {
            n0.z.c.i.f("idPosisi");
            throw null;
        } else if (str4 == null) {
            n0.z.c.i.f("idStruktural");
            throw null;
        } else if (str5 == null) {
            n0.z.c.i.f("customJabatan");
            throw null;
        } else if (str6 == null) {
            n0.z.c.i.f("nominal");
            throw null;
        } else if (str7 == null) {
            n0.z.c.i.f("deskripsi");
            throw null;
        } else if (str8 == null) {
            n0.z.c.i.f("mulaiBekerja");
            throw null;
        } else if (str9 == null) {
            n0.z.c.i.f("berhentiBekerja");
            throw null;
        } else if (str11 != null) {
            this.m.i(m0.a.a.b.c.a.f);
            v0.a.j.a i2 = i();
            m0.a.a.b.d.a aVar = this.t;
            String str12 = this.s;
            if (str12 != null) {
                m0.a.a.e.f.e(i2, aVar.a.a.A(str12, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11), new k(this), null, new l(this), 4);
            } else {
                n0.z.c.i.f("token");
                throw null;
            }
        } else {
            n0.z.c.i.f("namaPerusahaan");
            throw null;
        }
    }
}
