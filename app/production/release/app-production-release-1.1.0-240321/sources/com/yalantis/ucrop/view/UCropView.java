package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.k.a.b;
import o0.k.a.m.d;
import o0.k.a.m.e;

public class UCropView extends FrameLayout {
    public GestureCropImageView f = ((GestureCropImageView) findViewById(R.id.image_view_crop));
    public final OverlayView g;

    public UCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(R.layout.ucrop_view, (ViewGroup) this, true);
        OverlayView overlayView = (OverlayView) findViewById(R.id.view_overlay);
        this.g = overlayView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b);
        Objects.requireNonNull(overlayView);
        overlayView.q = obtainStyledAttributes.getBoolean(2, false);
        int color = obtainStyledAttributes.getColor(3, overlayView.getResources().getColor(R.color.ucrop_color_default_dimmed));
        overlayView.r = color;
        overlayView.t.setColor(color);
        overlayView.t.setStyle(Paint.Style.STROKE);
        overlayView.t.setStrokeWidth(1.0f);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(5, overlayView.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width));
        int color2 = obtainStyledAttributes.getColor(4, overlayView.getResources().getColor(R.color.ucrop_color_default_crop_frame));
        overlayView.v.setStrokeWidth((float) dimensionPixelSize);
        overlayView.v.setColor(color2);
        overlayView.v.setStyle(Paint.Style.STROKE);
        overlayView.w.setStrokeWidth((float) (dimensionPixelSize * 3));
        overlayView.w.setColor(color2);
        overlayView.w.setStyle(Paint.Style.STROKE);
        overlayView.o = obtainStyledAttributes.getBoolean(10, true);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(9, overlayView.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width));
        int color3 = obtainStyledAttributes.getColor(6, overlayView.getResources().getColor(R.color.ucrop_color_default_crop_grid));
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
