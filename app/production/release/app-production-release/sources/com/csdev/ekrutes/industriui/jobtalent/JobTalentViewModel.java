package com.csdev.ekrutes.industriui.jobtalent;

import b1.a0;
import com.csdev.ekrutes.data.model.Job;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import m0.a.a.e.f;
import m0.a.a.e.g;
import n0.t;
import n0.z.b.l;
import n0.z.b.q;
import n0.z.c.i;
import n0.z.c.j;
import org.json.JSONObject;
import y0.h0;

public final class JobTalentViewModel extends BaseViewModel {
    public g<Job> d;
    public g<m0.a.a.b.c.a> e;
    public g<String> f;
    public g<Boolean> g;
    public final m0.a.a.b.d.a h;

    public static final class a extends j implements l<m0.a.a.e.h.a<Job>, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(JobTalentViewModel jobTalentViewModel) {
            super(1);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.a<Job> aVar) {
            g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar2;
            m0.a.a.e.h.a<Job> aVar3 = aVar;
            if (aVar3 != null) {
                if (aVar3.a) {
                    this.g.d.i(aVar3.c);
                    gVar = this.g.e;
                    aVar2 = m0.a.a.b.c.a.g;
                } else {
                    this.g.f.i(aVar3.b);
                    gVar = this.g.e;
                    aVar2 = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar2);
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(JobTalentViewModel jobTalentViewModel) {
            super(3);
            this.g = jobTalentViewModel;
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
                        this.g.f.i(string);
                    } else {
                        throw new n0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                if (intValue == 401) {
                    this.g.g.i(Boolean.TRUE);
                }
                return t.a;
            } else {
                i.f("http");
                throw null;
            }
        }
    }

    public static final class c extends j implements l<m0.a.a.e.h.a<Job>, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(JobTalentViewModel jobTalentViewModel) {
            super(1);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(m0.a.a.e.h.a<Job> aVar) {
            g<m0.a.a.b.c.a> gVar;
            m0.a.a.b.c.a aVar2;
            m0.a.a.e.h.a<Job> aVar3 = aVar;
            if (aVar3 != null) {
                if (aVar3.a) {
                    this.g.d.i(aVar3.c);
                    gVar = this.g.e;
                    aVar2 = m0.a.a.b.c.a.g;
                } else {
                    this.g.f.i(aVar3.b);
                    gVar = this.g.e;
                    aVar2 = m0.a.a.b.c.a.h;
                }
                gVar.i(aVar2);
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public static final class d extends j implements q<Throwable, Integer, b1.l, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(JobTalentViewModel jobTalentViewModel) {
            super(3);
            this.g = jobTalentViewModel;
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
                        this.g.f.i(string);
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

    public JobTalentViewModel(m0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.h = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            return;
        }
        i.f("repository");
        throw null;
    }

    public final void j(int i, int i2) {
        String J = m0.b.a.a.a.J(this.h, m0.b.a.a.a.s("Bearer "));
        this.e.i(m0.a.a.b.c.a.f);
        v0.a.j.a i3 = i();
        m0.a.a.b.d.a aVar = this.h;
        if (J != null) {
            f.e(i3, aVar.a.a.K(J, i, i2), new a(this), null, new b(this), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    public final void k(String str, String str2, String str3, String str4) {
        if (str == null) {
            i.f("judul");
            throw null;
        } else if (str2 == null) {
            i.f("gajiDari");
            throw null;
        } else if (str3 == null) {
            i.f("gajiSampai");
            throw null;
        } else if (str4 != null) {
            String J = m0.b.a.a.a.J(this.h, m0.b.a.a.a.s("Bearer "));
            this.e.i(m0.a.a.b.c.a.f);
            v0.a.j.a i = i();
            m0.a.a.b.d.a aVar = this.h;
            if (J != null) {
                f.e(i, aVar.a.a.f0(J, str, str2, str3, str4), new c(this), null, new d(this), 4);
            } else {
                i.f("token");
                throw null;
            }
        } else {
            i.f("idKota");
            throw null;
        }
    }
}
