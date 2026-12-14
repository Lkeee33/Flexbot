package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.onroad.core.R;

/* JADX INFO: loaded from: classes8.dex */
public final class AddressFeedbackButtonsViewBinding implements ViewBinding {

    @NonNull
    public final MeridianButton addressFeedbackAddAccessCodeBorderless;

    @NonNull
    public final MeridianButton addressFeedbackAddHoursBorderless;

    @NonNull
    public final LinearLayout addressFeedbackLayout;

    @NonNull
    private final LinearLayout rootView;

    private AddressFeedbackButtonsViewBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.addressFeedbackAddAccessCodeBorderless = meridianButton;
        this.addressFeedbackAddHoursBorderless = meridianButton2;
        this.addressFeedbackLayout = linearLayout2;
    }

    @NonNull
    public static AddressFeedbackButtonsViewBinding bind(@NonNull View view) {
        int i2 = R.id.address_feedback_add_access_code_borderless;
        MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
        if (meridianButton != null) {
            i2 = R.id.address_feedback_add_hours_borderless;
            MeridianButton meridianButton2 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new AddressFeedbackButtonsViewBinding(linearLayout, meridianButton, meridianButton2, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AddressFeedbackButtonsViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AddressFeedbackButtonsViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.address_feedback_buttons_view, viewGroup, false);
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
