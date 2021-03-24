package p0.z.c;

import java.io.Serializable;

public abstract class j<R> implements g<R>, Serializable {
    public final int f;

    public j(int i) {
        this.f = i;
    }

    @Override // p0.z.c.g
    public int b() {
        return this.f;
    }

    public String toString() {
        String g = u.a.g(this);
        i.b(g, "Reflection.renderLambdaToString(this)");
        return g;
    }
}
