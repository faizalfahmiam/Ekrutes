package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Objects;
import m0.k.a.b;
import m0.k.a.m.d;
import m0.k.a.m.e;

public class UCropView extends FrameLayout {
    public GestureCropImageView f = ((GestureCropImageView) findViewById(2131362170));
    public final OverlayView g;

    public UCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(2131558585, (ViewGroup) this, true);
        OverlayView overlayView = (OverlayView) findViewById(2131362630);
        this.g = overlayView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b);
        Objects.requireNonNull(overlayView);
        overlayView.q = obtainStyledAttributes.getBoolean(2, false);
        int color = obtainStyledAttributes.getColor(3, overlayView.getResources().getColor(2131100152));
        overlayView.r = color;
        overlayView.t.setColor(color);
        overlayView.t.setStyle(Paint.Style.STROKE);
        overlayView.t.setStrokeWidth(1.0f);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(5, overlayView.getResources().getDimensionPixelSize(2131166305));
        int color2 = obtainStyledAttributes.getColor(4, overlayView.getResources().getColor(2131100150));
        overlayView.v.setStrokeWidth((float) dimensionPixelSize);
        overlayView.v.setColor(color2);
        overlayView.v.setStyle(Paint.Style.STROKE);
        overlayView.w.setStrokeWidth((float) (dimensionPixelSize * 3));
        overlayView.w.setColor(color2);
        overlayView.w.setStyle(Paint.Style.STROKE);
        overlayView.o = obtainStyledAttributes.getBoolean(10, true);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(9, overlayView.getResources().getDimensionPixelSize(2131166306));
        int color3 = obtainStyledAttributes.getColor(6, overlayView.getResources().getColor(2131100151));
        overlayView.u.setStrokeWidth((float) dimensionPixelSize2);
        overlayView.u.setColor(color3);
        overlayView.k = obtainStyledAttributes.getInt(8, 2);
        overlayView.l = obtainStyledAttributes.getInt(7, 2);
        overlayView.p = obtainStyledAttributes.getBoolean(11, true);
        GestureCropImageView gestureCropImageView = this.f;
        Objects.requireNonNull(gestureCropImageView);
        float abs = Math.abs(obtainStyledAttributes.getFloat(0, 0.0f));
        float abs2 = Math.abs(obtainStyledAttributes.getFloat(1, 0.0f));
        if (abs == 0.0f || abs2 == 0.0f) {
            gestureCropImageView.w = 0.0f;
        } else {
            gestureCropImageView.w = abs / abs2;
        }
        obtainStyledAttributes.recycle();
        this.f.setCropBoundsChangeListener(new d(this));
        overlayView.setOverlayViewChangeListener(new e(this));
    }

    public GestureCropImageView getCropImageView() {
        return this.f;
    }

    public OverlayView getOverlayView() {
        return this.g;
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
