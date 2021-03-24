package o0.g.b.a.d;

import o0.g.b.a.f.b;
import o0.g.b.a.g.a.f;

public class d extends b<f> {
    /* Return type fixed from 'o0.g.b.a.g.a.d' to match base method */
    @Override // o0.g.b.a.d.b
    public f a(int i) {
        if (i == 0) {
            return f();
        }
        return null;
    }

    @Override // o0.g.b.a.d.b
    public c d(b bVar) {
        return f().X((int) bVar.a);
    }

    public f f() {
        return (f) this.a.get(0);
    }

    public float g() {
        float f = 0.0f;
        for (int i = 0; i < f().R(); i++) {
            f += ((f) f().X(i)).f;
        }
        return f;
    }
}
