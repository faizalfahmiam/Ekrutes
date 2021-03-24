package s0.a.a;

import o0.k.a.a;
import p0.d0.g;
import p0.m;

public final class k {
    public static final String a;

    static {
        Object obj;
        Object obj2;
        try {
            obj = Class.forName("p0.x.i.a.a").getCanonicalName();
        } catch (Throwable th) {
            obj = a.V(th);
        }
        if (m.a(obj) != null) {
            obj = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        a = (String) obj;
        try {
            obj2 = Class.forName("s0.a.a.k").getCanonicalName();
        } catch (Throwable th2) {
            obj2 = a.V(th2);
        }
        if (m.a(obj2) != null) {
            obj2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str = (String) obj2;
    }

    /*  JADX ERROR: StackOverflowError in pass: MarkFinallyVisitor
        java.lang.StackOverflowError
        	at jadx.core.dex.nodes.InsnNode.isSame(InsnNode.java:303)
        	at jadx.core.dex.instructions.IfNode.isSame(IfNode.java:122)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.sameInsns(MarkFinallyVisitor.java:451)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.compareBlocks(MarkFinallyVisitor.java:436)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:408)
        	at jadx.core.dex.visitors.MarkFinallyVisitor.checkBlocksTree(MarkFinallyVisitor.java:411)
        */
    public static final java.lang.Throwable a(java.lang.Throwable r12, p0.x.i.a.c r13) {
        /*
        // Method dump skipped, instructions count: 685
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.a.a.k.a(java.lang.Throwable, p0.x.i.a.c):java.lang.Throwable");
    }

    public static final boolean b(StackTraceElement stackTraceElement) {
        return g.C(stackTraceElement.getClassName(), "\b\b\b", false);
    }
}
