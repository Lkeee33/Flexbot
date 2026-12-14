package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: compiled from: StepStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface StepStyle extends Parcelable {
    Integer getBackgroundColorValue();

    String getBackgroundImageName();

    ButtonSubmitComponentStyle getButtonPrimaryStyleValue();

    ButtonCancelComponentStyle getButtonSecondaryStyleValue();

    ButtonSubmitComponentStyle getCancelDialogCloseStyleValue();

    ButtonCancelComponentStyle getCancelDialogResumeStyleValue();

    Integer getFillColorValue();

    default Integer getModalBackgroundColorValue() {
        return getBackgroundColorValue();
    }

    StyleElements.Size getModalBorderRadiusValue();

    StyleElements.SizeSet getModalPaddingValue();

    default TextBasedComponentStyle getModalTextStyleValue() {
        return getTextStyleValue();
    }

    default TextBasedComponentStyle getModalTitleStyleValue() {
        return getTitleStyleValue();
    }

    StepStyles$StepPaddingStyle getPadding();

    default StyleElements.SizeSet getScreenPaddingValue() {
        StepStyles$StepPaddingStyleContainer stepStyles$StepPaddingStyleContainer;
        StepStyles$StepPaddingStyle padding = getPadding();
        if (padding == null || (stepStyles$StepPaddingStyleContainer = padding.screen) == null) {
            return null;
        }
        return stepStyles$StepPaddingStyleContainer.base;
    }

    Integer getStrokeColorValue();

    TextBasedComponentStyle getTextStyleValue();

    TextBasedComponentStyle getTitleStyleValue();
}
