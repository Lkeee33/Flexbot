package com.amazon.rabbit.android.lasthundredyards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.feedback.brics.DeliveryInstructionFeedbackIngressView;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.rabbit.android.lasthundredyards.R;

/* JADX INFO: loaded from: classes7.dex */
public final class DeliveryInstructionFeedbackIngressContainerBinding implements ViewBinding {

    @NonNull
    public final MeridianDivider deliveryInstructionFeedbackDivider;

    @NonNull
    public final DeliveryInstructionFeedbackIngressView deliveryInstructionFeedbackIngressView;

    @NonNull
    private final View rootView;

    private DeliveryInstructionFeedbackIngressContainerBinding(@NonNull View view, @NonNull MeridianDivider meridianDivider, @NonNull DeliveryInstructionFeedbackIngressView deliveryInstructionFeedbackIngressView) {
        this.rootView = view;
        this.deliveryInstructionFeedbackDivider = meridianDivider;
        this.deliveryInstructionFeedbackIngressView = deliveryInstructionFeedbackIngressView;
    }

    @NonNull
    public static DeliveryInstructionFeedbackIngressContainerBinding bind(@NonNull View view) {
        int i2 = R.id.delivery_instruction_feedback_divider;
        MeridianDivider meridianDivider = (MeridianDivider) ViewBindings.findChildViewById(view, i2);
        if (meridianDivider != null) {
            i2 = R.id.delivery_instruction_feedback_ingress_view;
            DeliveryInstructionFeedbackIngressView deliveryInstructionFeedbackIngressView = (DeliveryInstructionFeedbackIngressView) ViewBindings.findChildViewById(view, i2);
            if (deliveryInstructionFeedbackIngressView != null) {
                return new DeliveryInstructionFeedbackIngressContainerBinding(view, meridianDivider, deliveryInstructionFeedbackIngressView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DeliveryInstructionFeedbackIngressContainerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.delivery_instruction_feedback_ingress_container, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
