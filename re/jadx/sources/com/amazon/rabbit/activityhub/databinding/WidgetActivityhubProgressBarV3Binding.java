package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class WidgetActivityhubProgressBarV3Binding implements ViewBinding {

    @NonNull
    public final SeekBar activityHubSeekBar1of4View;

    @NonNull
    public final SeekBar activityHubSeekBar2of4View;

    @NonNull
    public final SeekBar activityHubSeekBar3of4View;

    @NonNull
    public final SeekBar activityHubSeekBar4of4View;

    @NonNull
    private final LinearLayout rootView;

    private WidgetActivityhubProgressBarV3Binding(@NonNull LinearLayout linearLayout, @NonNull SeekBar seekBar, @NonNull SeekBar seekBar2, @NonNull SeekBar seekBar3, @NonNull SeekBar seekBar4) {
        this.rootView = linearLayout;
        this.activityHubSeekBar1of4View = seekBar;
        this.activityHubSeekBar2of4View = seekBar2;
        this.activityHubSeekBar3of4View = seekBar3;
        this.activityHubSeekBar4of4View = seekBar4;
    }

    @NonNull
    public static WidgetActivityhubProgressBarV3Binding bind(@NonNull View view) {
        int i2 = R.id.activityHubSeekBar1of4View;
        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i2);
        if (seekBar != null) {
            i2 = R.id.activityHubSeekBar2of4View;
            SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i2);
            if (seekBar2 != null) {
                i2 = R.id.activityHubSeekBar3of4View;
                SeekBar seekBar3 = (SeekBar) ViewBindings.findChildViewById(view, i2);
                if (seekBar3 != null) {
                    i2 = R.id.activityHubSeekBar4of4View;
                    SeekBar seekBar4 = (SeekBar) ViewBindings.findChildViewById(view, i2);
                    if (seekBar4 != null) {
                        return new WidgetActivityhubProgressBarV3Binding((LinearLayout) view, seekBar, seekBar2, seekBar3, seekBar4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static WidgetActivityhubProgressBarV3Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetActivityhubProgressBarV3Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.widget_activityhub_progress_bar_v3, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
