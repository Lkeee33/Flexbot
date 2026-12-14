package com.amazon.rabbit.android.presentation.widget;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditTextBoxRadioListItemView.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0012\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016H\u0016J*\u0010\u0017\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u001a\u0010\u0002\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"com/amazon/rabbit/android/presentation/widget/EditTextBoxRadioListItemView$combinedWatcher$1", "Landroid/text/TextWatcher;", "radioListItemWatcher", "getRadioListItemWatcher", "()Landroid/text/TextWatcher;", "setRadioListItemWatcher", "(Landroid/text/TextWatcher;)V", "countCharacters", "", "getCountCharacters", "()Z", "setCountCharacters", "(Z)V", "beforeTextChanged", "", "s", "", "start", "", "count", "after", "afterTextChanged", "Landroid/text/Editable;", "onTextChanged", "before", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditTextBoxRadioListItemView$combinedWatcher$1 implements TextWatcher {
    private boolean countCharacters;
    public TextWatcher radioListItemWatcher;
    final /* synthetic */ EditTextBoxRadioListItemView this$0;

    public EditTextBoxRadioListItemView$combinedWatcher$1(EditTextBoxRadioListItemView editTextBoxRadioListItemView) {
        this.this$0 = editTextBoxRadioListItemView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s2) {
        getRadioListItemWatcher().afterTextChanged(s2);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s2, int start, int count, int after) {
        getRadioListItemWatcher().beforeTextChanged(s2, start, count, after);
    }

    public final boolean getCountCharacters() {
        return this.countCharacters;
    }

    public final TextWatcher getRadioListItemWatcher() {
        TextWatcher textWatcher = this.radioListItemWatcher;
        if (textWatcher != null) {
            return textWatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("radioListItemWatcher");
        return null;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s2, int start, int before, int count) {
        if (this.countCharacters) {
            this.this$0.updateTextCount();
        }
        getRadioListItemWatcher().onTextChanged(s2, start, before, count);
    }

    public final void setCountCharacters(boolean z2) {
        this.countCharacters = z2;
    }

    public final void setRadioListItemWatcher(TextWatcher textWatcher) {
        Intrinsics.checkNotNullParameter(textWatcher, "<set-?>");
        this.radioListItemWatcher = textWatcher;
    }
}
