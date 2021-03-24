package q0.a;

import java.util.concurrent.CancellationException;
import n0.z.c.i;

public final class d0 extends CancellationException implements n<d0> {
    public final c0 f;

    public d0(String str, Throwable th, c0 c0Var) {
        super(str);
        this.f = c0Var;
        if (th != null) {
            initCause(th);
        }
    }

    /* Return type fixed from 'java.lang.Throwable' to match base method */
    @Override // q0.a.n
    public d0 a() {
        if (!r.a) {
            return null;
        }
        String message = getMessage();
        if (message != null) {
            return new d0(message, this, this.f);
        }
        i.e();
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d0) {
                d0 d0Var = (d0) obj;
                if (!i.a(d0Var.getMessage(), getMessage()) || !i.a(d0Var.f, this.f) || !i.a(d0Var.getCause(), getCause())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public Throwable fillInStackTrace() {
        if (r.a) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        if (message != null) {
            int hashCode = (this.f.hashCode() + (message.hashCode() * 31)) * 31;
            Throwable cause = getCause();
            return hashCode + (cause != null ? cause.hashCode() : 0);
        }
        i.e();
        throw null;
    }

    public String toString() {
        return super.toString() + "; job=" + this.f;
    }
}
