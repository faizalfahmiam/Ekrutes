package com.csdev.ekrutes.industriui.jobtalent;

import a1.h0;
import com.csdev.ekrutes.data.model.Job;
import com.csdev.ekrutes.data.model.ListEvent;
import com.csdev.ekrutes.utils.base.BaseViewModel;
import d1.a0;
import java.util.List;
import o0.a.a.e.g;
import org.json.JSONObject;
import p0.t;
import p0.z.b.l;
import p0.z.b.q;
import p0.z.c.i;
import p0.z.c.j;

public final class JobTalentViewModel extends BaseViewModel {
    public g<Job> d;
    public g<List<ListEvent>> e;
    public g<o0.a.a.b.c.a> f;
    public g<o0.a.a.b.c.a> g;
    public g<String> h;
    public g<Boolean> i;
    public final o0.a.a.b.d.a j;

    public static final class a extends j implements l<o0.a.a.e.h.a<Job>, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(JobTalentViewModel jobTalentViewModel) {
            super(1);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public t i(o0.a.a.e.h.a<Job> aVar) {
            g<o0.a.a.b.c.a> gVar;
            o0.a.a.b.c.a aVar2;
            o0.a.a.e.h.a<Job> aVar3 = aVar;
            if (aVar3 != null) {
                if (aVar3.a) {
                    this.g.d.i(aVar3.c);
                    gVar = this.g.f;
                    aVar2 = o0.a.a.b.c.a.g;
                } else {
                    this.g.h.i(aVar3.b);
                    gVar = this.g.f;
                    aVar2 = o0.a.a.b.c.a.h;
                }
                gVar.i(aVar2);
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public static final class b extends j implements q<Throwable, Integer, d1.l, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(JobTalentViewModel jobTalentViewModel) {
            super(3);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // p0.z.b.q
        public t g(Throwable th, Integer num, d1.l lVar) {
            h0 h0Var;
            Throwable th2 = th;
            int intValue = num.intValue();
            d1.l lVar2 = lVar;
            String str = null;
            if (th2 == null) {
                i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.f.i(o0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        i.b(string, "jsonObject.getString(\"error\")");
                        this.g.h.i(string);
                    } else {
                        throw new p0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                if (intValue == 401) {
                    this.g.i.i(Boolean.TRUE);
                }
                return t.a;
            } else {
                i.f("http");
                throw null;
            }
        }
    }

    public static final class c extends j implements l<o0.a.a.e.h.b<ListEvent>, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(JobTalentViewModel jobTalentViewModel) {
            super(1);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public t i(o0.a.a.e.h.b<ListEvent> bVar) {
            g<o0.a.a.b.c.a> gVar;
            o0.a.a.b.c.a aVar;
            o0.a.a.e.h.b<ListEvent> bVar2 = bVar;
            if (bVar2 != null) {
                if (bVar2.a) {
                    this.g.e.i(bVar2.d);
                    gVar = this.g.g;
                    aVar = o0.a.a.b.c.a.g;
                } else {
                    this.g.h.i(bVar2.c);
                    gVar = this.g.g;
                    aVar = o0.a.a.b.c.a.h;
                }
                gVar.i(aVar);
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public static final class d extends j implements q<Throwable, Integer, d1.l, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(JobTalentViewModel jobTalentViewModel) {
            super(3);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // p0.z.b.q
        public t g(Throwable th, Integer num, d1.l lVar) {
            h0 h0Var;
            Throwable th2 = th;
            int intValue = num.intValue();
            d1.l lVar2 = lVar;
            String str = null;
            if (th2 == null) {
                i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.g.i(o0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        i.b(string, "jsonObject.getString(\"error\")");
                        this.g.h.i(string);
                    } else {
                        throw new p0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                i.f("http");
                throw null;
            }
        }
    }

    public static final class e extends j implements l<o0.a.a.e.h.a<Job>, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(JobTalentViewModel jobTalentViewModel) {
            super(1);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // p0.z.b.l
        public t i(o0.a.a.e.h.a<Job> aVar) {
            g<o0.a.a.b.c.a> gVar;
            o0.a.a.b.c.a aVar2;
            o0.a.a.e.h.a<Job> aVar3 = aVar;
            if (aVar3 != null) {
                if (aVar3.a) {
                    this.g.d.i(aVar3.c);
                    gVar = this.g.f;
                    aVar2 = o0.a.a.b.c.a.g;
                } else {
                    this.g.h.i(aVar3.b);
                    gVar = this.g.f;
                    aVar2 = o0.a.a.b.c.a.h;
                }
                gVar.i(aVar2);
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    public static final class f extends j implements q<Throwable, Integer, d1.l, t> {
        public final /* synthetic */ JobTalentViewModel g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(JobTalentViewModel jobTalentViewModel) {
            super(3);
            this.g = jobTalentViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // p0.z.b.q
        public t g(Throwable th, Integer num, d1.l lVar) {
            h0 h0Var;
            Throwable th2 = th;
            int intValue = num.intValue();
            d1.l lVar2 = lVar;
            String str = null;
            if (th2 == null) {
                i.f("<anonymous parameter 0>");
                throw null;
            } else if (lVar2 != null) {
                this.g.f.i(o0.a.a.b.c.a.i);
                if (intValue == 400) {
                    a0<?> a0Var = lVar2.g;
                    if (!(a0Var == null || (h0Var = a0Var.c) == null)) {
                        str = h0Var.h();
                    }
                    if (str != null) {
                        String string = new JSONObject(str).getString("error");
                        i.b(string, "jsonObject.getString(\"error\")");
                        this.g.h.i(string);
                    } else {
                        throw new p0.q("null cannot be cast to non-null type kotlin.String");
                    }
                }
                return t.a;
            } else {
                i.f("http");
                throw null;
            }
        }
    }

    public JobTalentViewModel(o0.a.a.b.d.a aVar) {
        if (aVar != null) {
            this.j = aVar;
            this.d = new g<>();
            this.e = new g<>();
            this.f = new g<>();
            this.g = new g<>();
            this.h = new g<>();
            this.i = new g<>();
            return;
        }
        i.f("repository");
        throw null;
    }

    public final void j(int i2, int i3) {
        String J = o0.b.a.a.a.J(this.j, o0.b.a.a.a.s("Bearer "));
        this.f.i(o0.a.a.b.c.a.f);
        x0.a.j.a i4 = i();
        o0.a.a.b.d.a aVar = this.j;
        if (J != null) {
            o0.a.a.e.f.e(i4, aVar.a.a.M(J, i2, i3), new a(this), null, new b(this), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    public final void k() {
        String J = o0.b.a.a.a.J(this.j, o0.b.a.a.a.s("Bearer "));
        this.g.i(o0.a.a.b.c.a.f);
        x0.a.j.a i2 = i();
        o0.a.a.b.d.a aVar = this.j;
        if (J != null) {
            o0.a.a.e.f.e(i2, aVar.a.a.D(J), new c(this), null, new d(this), 4);
        } else {
            i.f("token");
            throw null;
        }
    }

    public final void l(String str, String str2, String str3, String str4) {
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
            String J = o0.b.a.a.a.J(this.j, o0.b.a.a.a.s("Bearer "));
            this.f.i(o0.a.a.b.c.a.f);
            x0.a.j.a i2 = i();
            o0.a.a.b.d.a aVar = this.j;
            if (J != null) {
                o0.a.a.e.f.e(i2, aVar.a.a.i0(J, str, str2, str3, str4), new e(this), null, new f(this), 4);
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
