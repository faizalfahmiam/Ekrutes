package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class Pagination {
    @b("current")
    private Integer current;
    @b("last")
    private Integer last;
    @b("next")
    private Object next;
    @b("offset")
    private Integer offset;
    @b("prev")
    private Object prev;
    @b("total")
    private Integer total;

    public Pagination() {
        this(null, null, null, null, null, null, 63, null);
    }

    public Pagination(Integer num, Integer num2, Integer num3, Integer num4, Object obj, Object obj2) {
        this.total = num;
        this.offset = num2;
        this.current = num3;
        this.last = num4;
        this.next = obj;
        this.prev = obj2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Pagination(Integer num, Integer num2, Integer num3, Integer num4, Object obj, Object obj2, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4, (i & 16) != 0 ? null : obj, (i & 32) != 0 ? null : obj2);
    }

    public static /* synthetic */ Pagination copy$default(Pagination pagination, Integer num, Integer num2, Integer num3, Integer num4, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            num = pagination.total;
        }
        if ((i & 2) != 0) {
            num2 = pagination.offset;
        }
        if ((i & 4) != 0) {
            num3 = pagination.current;
        }
        if ((i & 8) != 0) {
            num4 = pagination.last;
        }
        if ((i & 16) != 0) {
            obj = pagination.next;
        }
        if ((i & 32) != 0) {
            obj2 = pagination.prev;
        }
        return pagination.copy(num, num2, num3, num4, obj, obj2);
    }

    public final Integer component1() {
        return this.total;
    }

    public final Integer component2() {
        return this.offset;
    }

    public final Integer component3() {
        return this.current;
    }

    public final Integer component4() {
        return this.last;
    }

    public final Object component5() {
        return this.next;
    }

    public final Object component6() {
        return this.prev;
    }

    public final Pagination copy(Integer num, Integer num2, Integer num3, Integer num4, Object obj, Object obj2) {
        return new Pagination(num, num2, num3, num4, obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pagination)) {
            return false;
        }
        Pagination pagination = (Pagination) obj;
        return i.a(this.total, pagination.total) && i.a(this.offset, pagination.offset) && i.a(this.current, pagination.current) && i.a(this.last, pagination.last) && i.a(this.next, pagination.next) && i.a(this.prev, pagination.prev);
    }

    public final Integer getCurrent() {
        return this.current;
    }

    public final Integer getLast() {
        return this.last;
    }

    public final Object getNext() {
        return this.next;
    }

    public final Integer getOffset() {
        return this.offset;
    }

    public final Object getPrev() {
        return this.prev;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        Integer num = this.total;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        Integer num2 = this.offset;
        int hashCode2 = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.current;
        int hashCode3 = (hashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.last;
        int hashCode4 = (hashCode3 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Object obj = this.next;
        int hashCode5 = (hashCode4 + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.prev;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode5 + i;
    }

    public final void setCurrent(Integer num) {
        this.current = num;
    }

    public final void setLast(Integer num) {
        this.last = num;
    }

    public final void setNext(Object obj) {
        this.next = obj;
    }

    public final void setOffset(Integer num) {
        this.offset = num;
    }

    public final void setPrev(Object obj) {
        this.prev = obj;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        StringBuilder s = a.s("Pagination(total=");
        s.append(this.total);
        s.append(", offset=");
        s.append(this.offset);
        s.append(", current=");
        s.append(this.current);
        s.append(", last=");
        s.append(this.last);
        s.append(", next=");
        s.append(this.next);
        s.append(", prev=");
        s.append(this.prev);
        s.append(")");
        return s.toString();
    }
}
