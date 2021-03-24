package n0.a.a.a.u0.b;

public enum f {
    CLASS,
    INTERFACE,
    ENUM_CLASS,
    ENUM_ENTRY,
    ANNOTATION_CLASS,
    OBJECT;

    public boolean f() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
