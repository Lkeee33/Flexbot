package com.amazon.rabbit.android.securedelivery.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.securedelivery.R;

/* JADX INFO: loaded from: classes11.dex */
public final class CustomviewGarageInstructionStepsBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsGarageLocationInstruction;

    @NonNull
    public final LinearLayout secureDeliveryGarageInstructionStepsGarageLocationInstructionLayout;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsStepBody;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsStepConnectBody;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsStepConnectTitle;

    @NonNull
    public final LinearLayout secureDeliveryGarageInstructionStepsStepList;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsStepOneNumber;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsStepTwoNumber;

    @NonNull
    public final MeridianText secureDeliveryGarageInstructionStepsStepUnlockTitle;

    private CustomviewGarageInstructionStepsBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText5, @NonNull MeridianText meridianText6, @NonNull MeridianText meridianText7) {
        this.rootView = view;
        this.secureDeliveryGarageInstructionStepsGarageLocationInstruction = meridianText;
        this.secureDeliveryGarageInstructionStepsGarageLocationInstructionLayout = linearLayout;
        this.secureDeliveryGarageInstructionStepsStepBody = meridianText2;
        this.secureDeliveryGarageInstructionStepsStepConnectBody = meridianText3;
        this.secureDeliveryGarageInstructionStepsStepConnectTitle = meridianText4;
        this.secureDeliveryGarageInstructionStepsStepList = linearLayout2;
        this.secureDeliveryGarageInstructionStepsStepOneNumber = meridianText5;
        this.secureDeliveryGarageInstructionStepsStepTwoNumber = meridianText6;
        this.secureDeliveryGarageInstructionStepsStepUnlockTitle = meridianText7;
    }

    @NonNull
    public static CustomviewGarageInstructionStepsBinding bind(@NonNull View view) {
        int i2 = R.id.secure_delivery_garage_instruction_steps_garage_location_instruction;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.secure_delivery_garage_instruction_steps_garage_location_instruction_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.secure_delivery_garage_instruction_steps_step_body;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.secure_delivery_garage_instruction_steps_step_connect_body;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        i2 = R.id.secure_delivery_garage_instruction_steps_step_connect_title;
                        MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText4 != null) {
                            i2 = R.id.secure_delivery_garage_instruction_steps_step_list;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                            if (linearLayout2 != null) {
                                i2 = R.id.secure_delivery_garage_instruction_steps_step_one_number;
                                MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText5 != null) {
                                    i2 = R.id.secure_delivery_garage_instruction_steps_step_two_number;
                                    MeridianText meridianText6 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText6 != null) {
                                        i2 = R.id.secure_delivery_garage_instruction_steps_step_unlock_title;
                                        MeridianText meridianText7 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                        if (meridianText7 != null) {
                                            return new CustomviewGarageInstructionStepsBinding(view, meridianText, linearLayout, meridianText2, meridianText3, meridianText4, linearLayout2, meridianText5, meridianText6, meridianText7);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static CustomviewGarageInstructionStepsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.customview_garage_instruction_steps, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
