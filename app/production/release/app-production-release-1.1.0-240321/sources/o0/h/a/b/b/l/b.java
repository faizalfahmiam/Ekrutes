package o0.h.a.b.b.l;

import o0.h.a.b.b.d;

public final class b extends UnsupportedOperationException {
    public final d f;

    public b(d dVar) {
        this.f = dVar;
    }

    public final String getMessage() {
        String valueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 8);
        sb.append("Missing ");
        sb.append(valueOf);
        return sb.toString();
    }
}
