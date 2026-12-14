package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes11.dex */
public final class NumberedInstructionWithHangingIndentBinding implements ViewBinding {

    @NonNull
    public final MeridianText instructionNumberView;

    @NonNull
    public final MeridianText instructionTextView;

    @NonNull
    private final View rootView;

    private NumberedInstructionWithHangingIndentBinding(@NonNull View view, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.instructionNumberView = meridianText;
        this.instructionTextView = meridianText2;
    }

    @NonNull
    public static NumberedInstructionWithHangingIndentBinding bind(@NonNull View view) {
        int i2 = R.id.instruction_number_view;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.instruction_text_view;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                return new NumberedInstructionWithHangingIndentBinding(view, meridianText, meridianText2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static NumberedInstructionWithHangingIndentBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.numbered_instruction_with_hanging_indent, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
