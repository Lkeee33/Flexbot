package com.amazon.rabbit.android.presentation.widget;

import android.text.TextWatcher;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.window.reflection.WindowExtensionsConstants;
import com.amazon.rabbit.android.shared.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditTextRadioListItem.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/EditTextRadioListItem;", "Lcom/amazon/rabbit/android/presentation/widget/RabbitRadioListItem;", "textHint", "", "textWatcher", "Landroid/text/TextWatcher;", "characterLimit", "", "<init>", "(Ljava/lang/String;Landroid/text/TextWatcher;I)V", "getTextHint", "()Ljava/lang/String;", "getTextWatcher", "()Landroid/text/TextWatcher;", "getCharacterLimit", "()I", "isLocked", "", "()Z", "isDisabled", "isVisible", WindowExtensionsConstants.LAYOUT_PACKAGE, "getLayout", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditTextRadioListItem implements RabbitRadioListItem {
    public static final int $stable = 8;
    private final int characterLimit;
    private final String textHint;
    private final TextWatcher textWatcher;

    public EditTextRadioListItem(String textHint, TextWatcher textWatcher, int i2) {
        Intrinsics.checkNotNullParameter(textHint, "textHint");
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        this.textHint = textHint;
        this.textWatcher = textWatcher;
        this.characterLimit = i2;
    }

    public final int getCharacterLimit() {
        return this.characterLimit;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.RabbitRadioListItem
    public int getLayout() {
        return R.layout.edit_text_radio_list_item;
    }

    public final String getTextHint() {
        return this.textHint;
    }

    public final TextWatcher getTextWatcher() {
        return this.textWatcher;
    }

    public final boolean isDisabled() {
        return false;
    }

    public final boolean isLocked() {
        return false;
    }

    public final boolean isVisible() {
        return true;
    }
}
