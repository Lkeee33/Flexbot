package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.core.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewConfirmationHeaderBinding implements ViewBinding {

    @NonNull
    public final AddressFeedbackButtonsViewBinding addressFeedbackButtonsView;

    @NonNull
    public final MeridianText reasonCodeTextView;

    @NonNull
    public final MeridianText reasonCodeTitleTextView;

    @NonNull
    private final View rootView;

    private ViewConfirmationHeaderBinding(@NonNull View view, @NonNull AddressFeedbackButtonsViewBinding addressFeedbackButtonsViewBinding, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.addressFeedbackButtonsView = addressFeedbackButtonsViewBinding;
        this.reasonCodeTextView = meridianText;
        this.reasonCodeTitleTextView = meridianText2;
    }

    @NonNull
    public static ViewConfirmationHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.address_feedback_buttons_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            AddressFeedbackButtonsViewBinding addressFeedbackButtonsViewBindingBind = AddressFeedbackButtonsViewBinding.bind(viewFindChildViewById);
            int i3 = R.id.reason_code_text_view;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i3);
            if (meridianText != null) {
                i3 = R.id.reason_code_title_text_view;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i3);
                if (meridianText2 != null) {
                    return new ViewConfirmationHeaderBinding(view, addressFeedbackButtonsViewBindingBind, meridianText, meridianText2);
                }
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewConfirmationHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_confirmation_header, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
