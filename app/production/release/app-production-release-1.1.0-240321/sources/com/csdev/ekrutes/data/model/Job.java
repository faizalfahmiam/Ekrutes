package com.csdev.ekrutes.data.model;

import java.util.List;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class Job {
    @b("pagination")
    private Pagination pagination;
    @b("result")
    private List<Lowongan> result;

    public Job() {
        this(null, null, 3, null);
    }

    public Job(List<Lowongan> list, Pagination pagination2) {
        this.result = list;
        this.pagination = pagination2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Job(List list, Pagination pagination2, int i, f fVar) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : pagination2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.csdev.ekrutes.data.model.Job */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Job copy$default(Job job, List list, Pagination pagination2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = job.result;
        }
        if ((i & 2) != 0) {
            pagination2 = job.pagination;
        }
        return job.copy(list, pagination2);
    }

    public final List<Lowongan> component1() {
        return this.result;
    }

    public final Pagination component2() {
        return this.pagination;
    }

    public final Job copy(List<Lowongan> list, Pagination pagination2) {
        return new Job(list, pagination2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Job)) {
            return false;
        }
        Job job = (Job) obj;
        return i.a(this.result, job.result) && i.a(this.pagination, job.pagination);
    }

    public final Pagination getPagination() {
        return this.pagination;
    }

    public final List<Lowongan> getResult() {
        return this.result;
    }

    public int hashCode() {
        List<Lowongan> list = this.result;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        Pagination pagination2 = this.pagination;
        if (pagination2 != null) {
            i = pagination2.hashCode();
        }
        return hashCode + i;
    }

    public final void setPagination(Pagination pagination2) {
        this.pagination = pagination2;
    }

    public final void setResult(List<Lowongan> list) {
        this.result = list;
    }

    public String toString() {
        StringBuilder s = a.s("Job(result=");
        s.append(this.result);
        s.append(", pagination=");
        s.append(this.pagination);
        s.append(")");
        return s.toString();
    }
}
