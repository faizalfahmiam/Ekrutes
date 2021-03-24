package o0.h.a.c.m;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import u0.h.i.b;

public interface d<S> extends Parcelable {
    String f(Context context);

    int j(Context context);

    Collection<b<Long, Long>> l();

    boolean n();

    Collection<Long> p();

    S t();

    void u(long j);

    View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, w<S> wVar);
}
