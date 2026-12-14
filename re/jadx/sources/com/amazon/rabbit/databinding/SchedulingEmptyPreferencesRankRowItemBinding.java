package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class SchedulingEmptyPreferencesRankRowItemBinding implements ViewBinding {

    @NonNull
    public final MeridianText offerPreferenceRankNumber;

    @NonNull
    public final MeridianText offerPreferencesEmptyTextView;

    @NonNull
    private final LinearLayout rootView;

    private SchedulingEmptyPreferencesRankRowItemBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = linearLayout;
        this.offerPreferenceRankNumber = meridianText;
        this.offerPreferencesEmptyTextView = meridianText2;
    }

    @NonNull
    public static SchedulingEmptyPreferencesRankRowItemBinding bind(@NonNull View view) {
        int i2 = R.id.offer_preference_rank_number;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.offer_preferences_empty_text_view;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new SchedulingEmptyPreferencesRankRowItemBinding((LinearLayout) view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static SchedulingEmptyPreferencesRankRowItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SchedulingEmptyPreferencesRankRowItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scheduling_empty_preferences_rank_row_item, viewGroup, false);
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
