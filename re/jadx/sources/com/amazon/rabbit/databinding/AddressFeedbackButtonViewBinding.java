package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.onroad.core.databinding.AddressFeedbackButtonsViewBinding;
import com.amazon.rabbit.android.shared.databinding.DividerBinding;

/* JADX INFO: loaded from: classes26.dex */
public final class AddressFeedbackButtonViewBinding implements ViewBinding {

    @NonNull
    public final AddressFeedbackButtonsViewBinding addressFeedbackButtonsBorderlessView;

    @NonNull
    public final AddressFeedbackPrimaryViewBinding addressFeedbackButtonsPrimaryView;

    @NonNull
    public final DividerBinding addressFeedbackDividerAlternate;

    @NonNull
    public final LinearLayout addressFeedbackLayout;

    @NonNull
    private final LinearLayout rootView;

    private AddressFeedbackButtonViewBinding(@NonNull LinearLayout linearLayout, @NonNull AddressFeedbackButtonsViewBinding addressFeedbackButtonsViewBinding, @NonNull AddressFeedbackPrimaryViewBinding addressFeedbackPrimaryViewBinding, @NonNull DividerBinding dividerBinding, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.addressFeedbackButtonsBorderlessView = addressFeedbackButtonsViewBinding;
        this.addressFeedbackButtonsPrimaryView = addressFeedbackPrimaryViewBinding;
        this.addressFeedbackDividerAlternate = dividerBinding;
        this.addressFeedbackLayout = linearLayout2;
    }

    @NonNull
    public static AddressFeedbackButtonViewBinding bind(@NonNull View view) {
        int i2 = R.id.address_feedback_buttons_borderless_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            AddressFeedbackButtonsViewBinding addressFeedbackButtonsViewBindingBind = AddressFeedbackButtonsViewBinding.bind(viewFindChildViewById);
            i2 = R.id.address_feedback_buttons_primary_view;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById2 != null) {
                AddressFeedbackPrimaryViewBinding addressFeedbackPrimaryViewBindingBind = AddressFeedbackPrimaryViewBinding.bind(viewFindChildViewById2);
                i2 = R.id.address_feedback_divider_alternate;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById3 != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    return new AddressFeedbackButtonViewBinding(linearLayout, addressFeedbackButtonsViewBindingBind, addressFeedbackPrimaryViewBindingBind, DividerBinding.bind(viewFindChildViewById3), linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AddressFeedbackButtonViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AddressFeedbackButtonViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.address_feedback_button_view, viewGroup, false);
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
