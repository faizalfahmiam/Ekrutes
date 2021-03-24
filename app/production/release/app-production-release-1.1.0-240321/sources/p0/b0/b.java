package p0.b0;

import java.util.NoSuchElementException;
import p0.v.r;

public final class b extends r {
    public final int f;
    public boolean g;
    public int h;
    public final int i;

    public b(int i2, int i3, int i4) {
        this.i = i4;
        this.f = i3;
        boolean z = true;
        if (i4 <= 0 ? i2 < i3 : i2 > i3) {
            z = false;
        }
        this.g = z;
        this.h = !z ? i3 : i2;
    }

    @Override // p0.v.r
    public int b() {
        int i2 = this.h;
        if (i2 != this.f) {
            this.h = this.i + i2;
        } else if (this.g) {
            this.g = false;
        } else {
            throw new NoSuchElementException();
        }
        return i2;
    }

    public boolean hasNext() {
        return this.g;
    }
}
