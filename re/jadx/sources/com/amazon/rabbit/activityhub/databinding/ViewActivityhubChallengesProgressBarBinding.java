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
public final class ViewActivityhubChallengesProgressBarBinding implements ViewBinding {

    @NonNull
    public final SeekBar activityHubSeekBar1of5View;

    @NonNull
    public final SeekBar activityHubSeekBar2of5View;

    @NonNull
    public final SeekBar activityHubSeekBar3of5View;

    @NonNull
    public final SeekBar activityHubSeekBar4of5View;

    @NonNull
    public final SeekBar activityHubSeekBar5of5View;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubChallengesProgressBarBinding(@NonNull LinearLayout linearLayout, @NonNull SeekBar seekBar, @NonNull SeekBar seekBar2, @NonNull SeekBar seekBar3, @NonNull SeekBar seekBar4, @NonNull SeekBar seekBar5) {
        this.rootView = linearLayout;
        this.activityHubSeekBar1of5View = seekBar;
        this.activityHubSeekBar2of5View = seekBar2;
        this.activityHubSeekBar3of5View = seekBar3;
        this.activityHubSeekBar4of5View = seekBar4;
        this.activityHubSeekBar5of5View = seekBar5;
    }

    @NonNull
    public static ViewActivityhubChallengesProgressBarBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubSeekBar1of5View;
        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i2);
        if (seekBar != null) {
            i2 = R.id.activityHubSeekBar2of5View;
            SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i2);
            if (seekBar2 != null) {
                i2 = R.id.activityHubSeekBar3of5View;
                SeekBar seekBar3 = (SeekBar) ViewBindings.findChildViewById(view, i2);
                if (seekBar3 != null) {
                    i2 = R.id.activityHubSeekBar4of5View;
                    SeekBar seekBar4 = (SeekBar) ViewBindings.findChildViewById(view, i2);
                    if (seekBar4 != null) {
                        i2 = R.id.activityHubSeekBar5of5View;
                        SeekBar seekBar5 = (SeekBar) ViewBindings.findChildViewById(view, i2);
                        if (seekBar5 != null) {
                            return new ViewActivityhubChallengesProgressBarBinding((LinearLayout) view, seekBar, seekBar2, seekBar3, seekBar4, seekBar5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubChallengesProgressBarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubChallengesProgressBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_challenges_progress_bar, viewGroup, false);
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
