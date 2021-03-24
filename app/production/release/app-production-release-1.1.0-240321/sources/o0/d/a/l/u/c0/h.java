package o0.d.a.l.u.c0;

public final class h implements a<int[]> {
    @Override // o0.d.a.l.u.c0.a
    public String a() {
        return "IntegerArrayPool";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.l.u.c0.a
    public int b(int[] iArr) {
        return iArr.length;
    }

    @Override // o0.d.a.l.u.c0.a
    public int c() {
        return 4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // o0.d.a.l.u.c0.a
    public int[] newArray(int i) {
        return new int[i];
    }
}
