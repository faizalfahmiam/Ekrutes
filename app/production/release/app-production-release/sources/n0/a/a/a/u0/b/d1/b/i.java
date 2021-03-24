package n0.a.a.a.u0.b.d1.b;

import java.lang.reflect.Member;
import n0.a.e;
import n0.z.b.l;
import n0.z.c.h;
import n0.z.c.u;

public final /* synthetic */ class i extends h implements l<Member, Boolean> {
    public static final i j = new i();

    public i() {
        super(1);
    }

    @Override // n0.a.b, n0.z.c.b
    public final String d() {
        return "isSynthetic";
    }

    @Override // n0.z.c.b
    public final e f() {
        return u.a(Member.class);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public Boolean i(Member member) {
        Member member2 = member;
        if (member2 != null) {
            return Boolean.valueOf(member2.isSynthetic());
        }
        n0.z.c.i.f("p1");
        throw null;
    }

    @Override // n0.z.c.b
    public final String j() {
        return "isSynthetic()Z";
    }
}
