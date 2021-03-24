package p0.b0;

public final class c extends a {
    public static final c i = new c(1, 0);
    public static final c j = null;

    public c(int i2, int i3) {
        super(i2, i3, 1);
    }

    @Override // p0.b0.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (!(this.f == cVar.f && this.g == cVar.g)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p0.b0.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f * 31) + this.g;
    }

    @Override // p0.b0.a
    public boolean isEmpty() {
        return this.f > this.g;
    }

    @Override // p0.b0.a
    public String toString() {
        return this.f + ".." + this.g;
    }
}
