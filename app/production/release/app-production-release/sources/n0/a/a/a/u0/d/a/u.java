package n0.a.a.a.u0.d.a;

import java.util.LinkedHashSet;
import java.util.List;
import n0.a.a.a.u0.f.b;
import n0.v.f;

public final class u {
    public static final List<b> a;
    public static final b b;
    public static final b c = new b("javax.annotation.CheckForNull");
    public static final List<b> d;
    public static final b e;
    public static final b f;
    public static final b g;
    public static final b h;
    public static final List<b> i = f.B(t.f, t.g);
    public static final List<b> j = f.B(t.e, t.h);

    static {
        List<b> B = f.B(t.d, new b("androidx.annotation.Nullable"), new b("androidx.annotation.Nullable"), new b("android.annotation.Nullable"), new b("com.android.annotations.Nullable"), new b("org.eclipse.jdt.annotation.Nullable"), new b("org.checkerframework.checker.nullness.qual.Nullable"), new b("javax.annotation.Nullable"), new b("javax.annotation.CheckForNull"), new b("edu.umd.cs.findbugs.annotations.CheckForNull"), new b("edu.umd.cs.findbugs.annotations.Nullable"), new b("edu.umd.cs.findbugs.annotations.PossiblyNull"), new b("io.reactivex.annotations.Nullable"));
        a = B;
        b bVar = new b("javax.annotation.Nonnull");
        b = bVar;
        List<b> B2 = f.B(t.c, new b("edu.umd.cs.findbugs.annotations.NonNull"), new b("androidx.annotation.NonNull"), new b("androidx.annotation.NonNull"), new b("android.annotation.NonNull"), new b("com.android.annotations.NonNull"), new b("org.eclipse.jdt.annotation.NonNull"), new b("org.checkerframework.checker.nullness.qual.NonNull"), new b("lombok.NonNull"), new b("io.reactivex.annotations.NonNull"));
        d = B2;
        b bVar2 = new b("org.checkerframework.checker.nullness.compatqual.NullableDecl");
        e = bVar2;
        b bVar3 = new b("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
        f = bVar3;
        b bVar4 = new b("androidx.annotation.RecentlyNullable");
        g = bVar4;
        b bVar5 = new b("androidx.annotation.RecentlyNonNull");
        h = bVar5;
        f.L(f.L(f.L(f.L(f.K(f.L(f.K(new LinkedHashSet(), B), bVar), B2), bVar2), bVar3), bVar4), bVar5);
    }
}
