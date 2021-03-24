package p0.a.a.a.u0.b.a1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import o0.k.a.a;
import p0.l;
import p0.v.f;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class n extends Enum<n> {
    public static final n g;
    public static final n h;
    public static final n i;
    public static final n j;
    public static final n k;
    public static final n l;
    public static final n m;
    public static final n n;
    public static final n o;
    public static final n p;
    public static final n q;
    public static final n r;
    public static final n s;
    public static final /* synthetic */ n[] t;
    public static final HashMap<String, n> u = new HashMap<>();
    public static final Map<e, n> v;
    public final boolean f;

    static {
        n nVar = new n("CLASS", 0, "class", false, 2);
        g = nVar;
        n nVar2 = new n("ANNOTATION_CLASS", 1, "annotation class", false, 2);
        h = nVar2;
        n nVar3 = new n("TYPE_PARAMETER", 2, "type parameter", false);
        i = nVar3;
        n nVar4 = new n("PROPERTY", 3, "property", false, 2);
        j = nVar4;
        n nVar5 = new n("FIELD", 4, "field", false, 2);
        k = nVar5;
        n nVar6 = new n("LOCAL_VARIABLE", 5, "local variable", false, 2);
        l = nVar6;
        n nVar7 = new n("VALUE_PARAMETER", 6, "value parameter", false, 2);
        m = nVar7;
        n nVar8 = new n("CONSTRUCTOR", 7, "constructor", false, 2);
        n = nVar8;
        n nVar9 = new n("FUNCTION", 8, "function", false, 2);
        o = nVar9;
        n nVar10 = new n("PROPERTY_GETTER", 9, "getter", false, 2);
        p = nVar10;
        n nVar11 = new n("PROPERTY_SETTER", 10, "setter", false, 2);
        q = nVar11;
        n nVar12 = new n("TYPE", 11, "type usage", false);
        r = nVar12;
        n nVar13 = new n("FILE", 13, "file", false);
        s = nVar13;
        t = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9, nVar10, nVar11, nVar12, new n("EXPRESSION", 12, "expression", false), nVar13, new n("TYPEALIAS", 14, "typealias", false), new n("TYPE_PROJECTION", 15, "type projection", false), new n("STAR_PROJECTION", 16, "star projection", false), new n("PROPERTY_PARAMETER", 17, "property constructor parameter", false), new n("CLASS_ONLY", 18, "class", false), new n("OBJECT", 19, "object", false), new n("COMPANION_OBJECT", 20, "companion object", false), new n("INTERFACE", 21, "interface", false), new n("ENUM_CLASS", 22, "enum class", false), new n("ENUM_ENTRY", 23, "enum entry", false), new n("LOCAL_CLASS", 24, "local class", false), new n("LOCAL_FUNCTION", 25, "local function", false), new n("MEMBER_FUNCTION", 26, "member function", false), new n("TOP_LEVEL_FUNCTION", 27, "top level function", false), new n("MEMBER_PROPERTY", 28, "member property", false), new n("MEMBER_PROPERTY_WITH_BACKING_FIELD", 29, "member property with backing field", false), new n("MEMBER_PROPERTY_WITH_DELEGATE", 30, "member property with delegate", false), new n("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 31, "member property without backing field or delegate", false), new n("TOP_LEVEL_PROPERTY", 32, "top level property", false), new n("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 33, "top level property with backing field", false), new n("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 34, "top level property with delegate", false), new n("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 35, "top level property without backing field or delegate", false), new n("INITIALIZER", 36, "initializer", false), new n("DESTRUCTURING_DECLARATION", 37, "destructuring declaration", false), new n("LAMBDA_EXPRESSION", 38, "lambda expression", false), new n("ANONYMOUS_FUNCTION", 39, "anonymous function", false), new n("OBJECT_LITERAL", 40, "object literal", false)};
        n[] values = values();
        for (int i2 = 0; i2 < 41; i2++) {
            n nVar14 = values[i2];
            u.put(nVar14.name(), nVar14);
        }
        n[] values2 = values();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 41; i3++) {
            n nVar15 = values2[i3];
            if (nVar15.f) {
                arrayList.add(nVar15);
            }
        }
        f.b0(arrayList);
        a.a3(values());
        e eVar = e.CONSTRUCTOR_PARAMETER;
        n nVar16 = m;
        e eVar2 = e.FIELD;
        n nVar17 = k;
        v = f.E(new l(eVar, nVar16), new l(eVar2, nVar17), new l(e.PROPERTY, j), new l(e.FILE, s), new l(e.PROPERTY_GETTER, p), new l(e.PROPERTY_SETTER, q), new l(e.RECEIVER, nVar16), new l(e.SETTER_PARAMETER, nVar16), new l(e.PROPERTY_DELEGATE_FIELD, nVar17));
    }

    public n(String str, int i2, String str2, boolean z) {
        this.f = z;
    }

    public n(String str, int i2, String str2, boolean z, int i3) {
        this.f = (i3 & 2) != 0 ? true : z;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) t.clone();
    }
}
