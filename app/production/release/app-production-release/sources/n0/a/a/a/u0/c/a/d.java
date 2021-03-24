package n0.a.a.a.u0.c.a;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class d extends Enum<d> implements b {
    public static final d f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;
    public static final d k;
    public static final d l;
    public static final d m;
    public static final d n;
    public static final /* synthetic */ d[] o;

    static {
        d dVar = new d("FROM_BACKEND", 1);
        f = dVar;
        d dVar2 = new d("FROM_BUILTINS", 3);
        g = dVar2;
        d dVar3 = new d("FROM_REFLECTION", 7);
        h = dVar3;
        d dVar4 = new d("FOR_ALREADY_TRACKED", 11);
        i = dVar4;
        d dVar5 = new d("WHEN_GET_ALL_DESCRIPTORS", 12);
        j = dVar5;
        d dVar6 = new d("WHEN_GET_SUPER_MEMBERS", 14);
        k = dVar6;
        d dVar7 = new d("FOR_NON_TRACKED_SCOPE", 15);
        l = dVar7;
        d dVar8 = new d("FROM_DESERIALIZATION", 17);
        m = dVar8;
        d dVar9 = new d("FROM_JAVA_LOADER", 18);
        n = dVar9;
        o = new d[]{new d("FROM_IDE", 0), dVar, new d("FROM_TEST", 2), dVar2, new d("WHEN_CHECK_DECLARATION_CONFLICTS", 4), new d("WHEN_CHECK_OVERRIDES", 5), new d("FOR_SCRIPT", 6), dVar3, new d("WHEN_RESOLVE_DECLARATION", 8), new d("WHEN_GET_DECLARATION_SCOPE", 9), new d("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10), dVar4, dVar5, new d("WHEN_TYPING", 13), dVar6, dVar7, new d("FROM_SYNTHETIC_SCOPE", 16), dVar8, dVar9, new d("WHEN_GET_LOCAL_VARIABLE", 19), new d("WHEN_FIND_BY_FQNAME", 20), new d("WHEN_GET_COMPANION_OBJECT", 21), new d("FOR_DEFAULT_IMPORTS", 22)};
    }

    public d(String str, int i2) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) o.clone();
    }

    @Override // n0.a.a.a.u0.c.a.b
    public a f() {
        return null;
    }
}
