package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.i;

public final class ProgramStudi {
    @b("id_program_studi_ref")
    private final String idProgramStudi;
    @b("nama_program_studi")
    private final String namaProgramStudi;

    public ProgramStudi(String str, String str2) {
        if (str == null) {
            i.f("idProgramStudi");
            throw null;
        } else if (str2 != null) {
            this.idProgramStudi = str;
            this.namaProgramStudi = str2;
        } else {
            i.f("namaProgramStudi");
            throw null;
        }
    }

    public static /* synthetic */ ProgramStudi copy$default(ProgramStudi programStudi, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = programStudi.idProgramStudi;
        }
        if ((i & 2) != 0) {
            str2 = programStudi.namaProgramStudi;
        }
        return programStudi.copy(str, str2);
    }

    public final String component1() {
        return this.idProgramStudi;
    }

    public final String component2() {
        return this.namaProgramStudi;
    }

    public final ProgramStudi copy(String str, String str2) {
        if (str == null) {
            i.f("idProgramStudi");
            throw null;
        } else if (str2 != null) {
            return new ProgramStudi(str, str2);
        } else {
            i.f("namaProgramStudi");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramStudi)) {
            return false;
        }
        ProgramStudi programStudi = (ProgramStudi) obj;
        return i.a(this.idProgramStudi, programStudi.idProgramStudi) && i.a(this.namaProgramStudi, programStudi.namaProgramStudi);
    }

    public final String getIdProgramStudi() {
        return this.idProgramStudi;
    }

    public final String getNamaProgramStudi() {
        return this.namaProgramStudi;
    }

    public int hashCode() {
        String str = this.idProgramStudi;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaProgramStudi;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        StringBuilder s = a.s("ProgramStudi(idProgramStudi=");
        s.append(this.idProgramStudi);
        s.append(", namaProgramStudi=");
        return a.l(s, this.namaProgramStudi, ")");
    }
}
