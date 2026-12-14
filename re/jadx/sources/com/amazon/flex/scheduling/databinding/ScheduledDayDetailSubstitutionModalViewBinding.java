package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.button.MeridianButton;

/* JADX INFO: loaded from: classes23.dex */
public final class ScheduledDayDetailSubstitutionModalViewBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final MeridianButton substitutionFaq;

    private ScheduledDayDetailSubstitutionModalViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton) {
        this.rootView = linearLayout;
        this.substitutionFaq = meridianButton;
    }

    @NonNull
    public static ScheduledDayDetailSubstitutionModalViewBinding bind(@NonNull View view) {
        int i2 = R.id.substitution_faq;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            return new ScheduledDayDetailSubstitutionModalViewBinding((LinearLayout) view, meridianButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ScheduledDayDetailSubstitutionModalViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScheduledDayDetailSubstitutionModalViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.scheduled_day_detail_substitution_modal_view, viewGroup, false);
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
