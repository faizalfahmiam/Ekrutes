package s0.a;

import o0.b.a.a.a;

public final class w implements y {
    public final boolean f;

    public w(boolean z) {
        this.f = z;
    }

    @Override // s0.a.y
    public boolean a() {
        return this.f;
    }

    @Override // s0.a.y
    public i0 c() {
        return null;
    }

    public String toString() {
        StringBuilder s = a.s("Empty{");
        s.append(this.f ? "Active" : "New");
        s.append('}');
        return s.toString();
    }
}
