package m0.h.d;

public abstract class m extends Exception {
    public static final boolean f = (System.getProperty("surefire.test.class.path") != null);
    public static final StackTraceElement[] g = new StackTraceElement[0];

    public m() {
    }

    public m(Throwable th) {
        super(th);
    }

    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
