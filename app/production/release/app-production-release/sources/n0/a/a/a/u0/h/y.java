package n0.a.a.a.u0.h;

/* JADX WARN: Init of enum j can be incorrect */
/* JADX WARN: Init of enum k can be incorrect */
/* JADX WARN: Init of enum l can be incorrect */
/* JADX WARN: Init of enum m can be incorrect */
/* JADX WARN: Init of enum n can be incorrect */
/* JADX WARN: Init of enum q can be incorrect */
/* JADX WARN: Init of enum r can be incorrect */
/* JADX WARN: Init of enum t can be incorrect */
/* JADX WARN: Init of enum v can be incorrect */
/* JADX WARN: Init of enum w can be incorrect */
/* JADX WARN: Init of enum x can be incorrect */
/* JADX WARN: Init of enum y can be incorrect */
public enum y {
    DOUBLE(z.DOUBLE, 1),
    FLOAT(z.FLOAT, 5),
    INT64(r5, 0),
    UINT64(r5, 0),
    INT32(r11, 0),
    FIXED64(r5, 1),
    FIXED32(r11, 5),
    BOOL(z.BOOLEAN, 0),
    STRING(z.STRING, 2) {
        @Override // n0.a.a.a.u0.h.y
        public boolean f() {
            return false;
        }
    },
    GROUP(r13, 3) {
        @Override // n0.a.a.a.u0.h.y
        public boolean f() {
            return false;
        }
    },
    MESSAGE(r13, 2) {
        @Override // n0.a.a.a.u0.h.y
        public boolean f() {
            return false;
        }
    },
    BYTES(z.BYTE_STRING, 2) {
        @Override // n0.a.a.a.u0.h.y
        public boolean f() {
            return false;
        }
    },
    UINT32(r11, 0),
    ENUM(z.ENUM, 0),
    SFIXED32(r11, 5),
    SFIXED64(r5, 1),
    SINT32(r11, 0),
    SINT64(r5, 0);
    
    public final z f;
    public final int g;

    /* access modifiers changed from: public */
    static {
        z zVar = z.LONG;
        z zVar2 = z.INT;
        z zVar3 = z.MESSAGE;
    }

    /* access modifiers changed from: public */
    y(z zVar, int i) {
        this.f = zVar;
        this.g = i;
    }

    /* access modifiers changed from: public */
    y(z zVar, int i, x xVar) {
        this.f = zVar;
        this.g = i;
    }

    public boolean f() {
        return true;
    }
}
