package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class Token {
    @b("token_user")
    private final String token;

    public Token(String str) {
        if (str != null) {
            this.token = str;
        } else {
            i.f("token");
            throw null;
        }
    }

    public static /* synthetic */ Token copy$default(Token token2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = token2.token;
        }
        return token2.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final Token copy(String str) {
        if (str != null) {
            return new Token(str);
        }
        i.f("token");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Token) && i.a(this.token, ((Token) obj).token);
        }
        return true;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return a.l(a.s("Token(token="), this.token, ")");
    }
}
