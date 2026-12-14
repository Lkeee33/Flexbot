package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.android.components.CheckListAdapter$$ExternalSyntheticLambda0;
import com.google.android.material.textfield.TextInputLayout;
import com.squareup.workflow1.ui.TextControllerControlEditTextKt;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow$$ExternalSyntheticLambda54;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.InputMaskedText;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.resources.R$string;
import com.withpersona.sdk2.inquiry.shared.ui.TextInputLayoutUtilsKt;
import com.withpersona.sdk2.inquiry.steps.ui.R$drawable;
import com.withpersona.sdk2.inquiry.steps.ui.R$id;
import com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSecureTextBinding;
import com.withpersona.sdk2.inquiry.steps.ui.styling.TextInputLayoutStylingKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: InputMaskedTextComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class InputMaskedTextComponentKt {
    public static final void bindMaskTextInputState(TextInputLayout textInputLayout, MaskTextInputState newState) {
        EditText editText;
        EditText editText2;
        EditText editText3;
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Object tag = textInputLayout.getTag(R$id.pi2_current_state);
        if (Intrinsics.areEqual(tag instanceof MaskTextInputState ? (MaskTextInputState) tag : null, newState)) {
            return;
        }
        textInputLayout.setTag(R$id.pi2_current_state, newState);
        String str = newState.prefill;
        String str2 = newState.mask;
        if (str != null && (editText3 = textInputLayout.editText) != null) {
            editText3.setText(str);
        }
        CharSequence charSequence = newState.label;
        if (charSequence != null) {
            textInputLayout.setHint(charSequence);
        }
        CharSequence charSequence2 = newState.placeholder;
        if (charSequence2 != null) {
            textInputLayout.setPlaceholderText(charSequence2);
            TextInputLayoutUtilsKt.applyPlaceholderFix(textInputLayout);
        }
        if (isAllDigitsMask(str2) && (editText2 = textInputLayout.editText) != null) {
            editText2.setRawInputType(2);
        }
        if (Intrinsics.areEqual(newState.secure, Boolean.TRUE) && str2 != null) {
            textInputLayout.setEndIconMode(-1);
            textInputLayout.setEndIconDrawable(ContextCompat.getDrawable(textInputLayout.getContext(), R$drawable.pi2_material_ic_visibility_on));
            textInputLayout.setEndIconContentDescription(textInputLayout.getContext().getString(R$string.pi2_toggle_secure_button));
            EditText editText4 = textInputLayout.editText;
            if (editText4 != null) {
                editText4.setTransformationMethod(new SecureTransformationMethod(str2));
            }
            textInputLayout.setEndIconOnClickListener(new CheckListAdapter$$ExternalSyntheticLambda0(4, textInputLayout, str2));
        }
        Object tag2 = textInputLayout.getTag(R$id.pi2_mask_text_watcher);
        MaskTextWatcher maskTextWatcher = tag2 instanceof MaskTextWatcher ? (MaskTextWatcher) tag2 : null;
        if (maskTextWatcher != null && (editText = textInputLayout.editText) != null) {
            editText.removeTextChangedListener(maskTextWatcher);
        }
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            return;
        }
        MaskTextWatcher maskTextWatcher2 = new MaskTextWatcher(str2);
        EditText editText5 = textInputLayout.editText;
        if (editText5 != null) {
            editText5.addTextChangedListener(maskTextWatcher2);
        }
        textInputLayout.setTag(R$id.pi2_mask_text_watcher, maskTextWatcher2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindMaskTextInputState$lambda$8$lambda$7(TextInputLayout textInputLayout, String str, View view) {
        EditText editText = textInputLayout.editText;
        boolean z2 = (editText != null ? editText.getTransformationMethod() : null) != null;
        EditText editText2 = textInputLayout.editText;
        if (editText2 != null) {
            editText2.setTransformationMethod(z2 ? null : new SecureTransformationMethod(str));
        }
        textInputLayout.setEndIconDrawable(ContextCompat.getDrawable(textInputLayout.getContext(), z2 ? R$drawable.pi2_material_ic_visibility_off : R$drawable.pi2_material_ic_visibility_on));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    public static final void format(Editable editable, String str) {
        boolean zIsLetter;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            MaskChar.INSTANCE.getClass();
            MaskChar maskCharFromChar = MaskChar.Companion.fromChar(cCharAt);
            while (i2 < editable.length()) {
                char cCharAt2 = editable.charAt(i2);
                maskCharFromChar.getClass();
                if (maskCharFromChar instanceof MaskChar.AnyNumber) {
                    zIsLetter = Character.isDigit(cCharAt2);
                } else if (maskCharFromChar instanceof MaskChar.AnyLetter) {
                    zIsLetter = Character.isLetter(cCharAt2);
                } else if (!(maskCharFromChar instanceof MaskChar.AnyNumberOrLetter)) {
                    if (!(maskCharFromChar instanceof MaskChar.Literal)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (cCharAt2 == ((MaskChar.Literal) maskCharFromChar).f158char) {
                        zIsLetter = true;
                    } else {
                        zIsLetter = false;
                    }
                } else if (Character.isDigit(cCharAt2) || Character.isLetter(cCharAt2)) {
                    zIsLetter = true;
                } else {
                    zIsLetter = false;
                }
                if (zIsLetter) {
                    sb.append(cCharAt2);
                    i2++;
                    break;
                } else {
                    if (maskCharFromChar instanceof MaskChar.Literal) {
                        sb.append(cCharAt);
                        break;
                    }
                    i2++;
                }
            }
        }
        editable.replace(0, editable.length(), sb);
    }

    private static final boolean isAllDigitsMask(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                MaskChar.INSTANCE.getClass();
                MaskChar maskCharFromChar = MaskChar.Companion.fromChar(cCharAt);
                if ((maskCharFromChar instanceof MaskChar.AnyNumber) || (maskCharFromChar instanceof MaskChar.Literal)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final TextInputLayout makeView(InputMaskedTextComponent inputMaskedTextComponent, UiComponentHelper uiComponentHelper, InputMaskedText config) {
        Intrinsics.checkNotNullParameter(inputMaskedTextComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        Pi2UiSecureTextBinding pi2UiSecureTextBindingInflate = Pi2UiSecureTextBinding.inflate(uiComponentHelper.layoutInflater);
        TextInputLayout textInputLayout = pi2UiSecureTextBindingInflate.rootView;
        Intrinsics.checkNotNullExpressionValue(textInputLayout, "getRoot(...)");
        InputMaskedText.Attributes attributes = config.attributes;
        String str = attributes != null ? attributes.prefill : null;
        String str2 = attributes != null ? attributes.mask : null;
        bindMaskTextInputState(textInputLayout, new MaskTextInputState(str, attributes != null ? attributes.secure : null, str2, attributes != null ? attributes.label : null, attributes != null ? attributes.placeholder : null));
        EditText editText = textInputLayout.editText;
        if (editText != null) {
            TextControllerControlEditTextKt.control(inputMaskedTextComponent.textController, editText);
        }
        uiComponentHelper.registerOnLayoutListener(new DocumentWorkflow$$ExternalSyntheticLambda54(1, config, pi2UiSecureTextBindingInflate));
        Intrinsics.checkNotNullExpressionValue(textInputLayout, "getRoot(...)");
        return textInputLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit makeView$lambda$3$lambda$2(InputMaskedText inputMaskedText, Pi2UiSecureTextBinding pi2UiSecureTextBinding) {
        InputTextBasedComponentStyle inputTextBasedComponentStyle = inputMaskedText.styles;
        if (inputTextBasedComponentStyle != null) {
            TextInputLayout textInputLayout = pi2UiSecureTextBinding.rootView;
            Intrinsics.checkNotNullExpressionValue(textInputLayout, "getRoot(...)");
            TextInputLayoutStylingKt.style(textInputLayout, inputTextBasedComponentStyle);
        }
        return Unit.INSTANCE;
    }
}
