package com.withpersona.sdk2.inquiry.permissions;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.ButtonCancelComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.ButtonSubmitComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.network.dto.ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.permissions.databinding.Pi2RequestPermissionRationaleBinding;
import com.withpersona.sdk2.inquiry.shared.ui.PersonaMaterialButton;
import com.withpersona.sdk2.inquiry.steps.ui.styling.BottomSheetStylingKt;
import com.withpersona.sdk2.inquiry.steps.ui.styling.ButtonStylingKt;
import com.withpersona.sdk2.inquiry.steps.ui.styling.TextStylingKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetDialogView.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class BottomSheetDialogView {
    public final String messageText;
    public final String negativeButtonText;
    public final Function0<Unit> onNegativeButtonClick;
    public final Function0<Unit> onPositiveButtonClick;
    public final String positiveButtonText;
    public final StepStyle styles;
    public final String titleText;

    public BottomSheetDialogView(String titleText, String messageText, String positiveButtonText, StepStyle stepStyle, Function0<Unit> onPositiveButtonClick, String negativeButtonText, Function0<Unit> onNegativeButtonClick) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        Intrinsics.checkNotNullParameter(onPositiveButtonClick, "onPositiveButtonClick");
        Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
        Intrinsics.checkNotNullParameter(onNegativeButtonClick, "onNegativeButtonClick");
        this.titleText = titleText;
        this.messageText = messageText;
        this.positiveButtonText = positiveButtonText;
        this.styles = stepStyle;
        this.onPositiveButtonClick = onPositiveButtonClick;
        this.negativeButtonText = negativeButtonText;
        this.onNegativeButtonClick = onNegativeButtonClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initialize$lambda$4$lambda$0(BottomSheetDialogView bottomSheetDialogView) {
        bottomSheetDialogView.onNegativeButtonClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$4$lambda$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRendering$lambda$10$lambda$5(BottomSheetDialogView bottomSheetDialogView, View view) {
        bottomSheetDialogView.onPositiveButtonClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRendering$lambda$10$lambda$6(BottomSheetDialogView bottomSheetDialogView, View view) {
        bottomSheetDialogView.onNegativeButtonClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRendering$lambda$10$lambda$9(Pi2RequestPermissionRationaleBinding pi2RequestPermissionRationaleBinding, BottomSheetDialogView bottomSheetDialogView) {
        boolean z2;
        ButtonCancelComponentStyle buttonSecondaryStyleValue;
        ButtonSubmitComponentStyle buttonPrimaryStyleValue;
        TextBasedComponentStyle textStyleValue;
        TextBasedComponentStyle titleStyleValue;
        PersonaMaterialButton negativeButton = pi2RequestPermissionRationaleBinding.negativeButton;
        Flow flow = pi2RequestPermissionRationaleBinding.flowLayout;
        PersonaMaterialButton positiveButton = pi2RequestPermissionRationaleBinding.positiveButton;
        if (negativeButton.getLineCount() > 1 || positiveButton.getLineCount() > 1) {
            Intrinsics.checkNotNullExpressionValue(negativeButton, "negativeButton");
            ViewGroup.LayoutParams layoutParams = negativeButton.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = flow.getWidth();
            negativeButton.setLayoutParams(layoutParams);
            Intrinsics.checkNotNullExpressionValue(positiveButton, "positiveButton");
            ViewGroup.LayoutParams layoutParams2 = positiveButton.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.width = flow.getWidth();
            positiveButton.setLayoutParams(layoutParams2);
            flow.setReferencedIds(new int[]{positiveButton.getId(), negativeButton.getId()});
            z2 = true;
        } else {
            z2 = false;
        }
        StepStyle stepStyle = bottomSheetDialogView.styles;
        FrameLayout bottomSheet = pi2RequestPermissionRationaleBinding.bottomSheet;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        ConstraintLayout bottomSheetContent = pi2RequestPermissionRationaleBinding.bottomSheetContent;
        Intrinsics.checkNotNullExpressionValue(bottomSheetContent, "bottomSheetContent");
        BottomSheetStylingKt.applyBottomSheetStyles$default(bottomSheet, stepStyle, bottomSheetContent, null, false, 12, null);
        if (stepStyle != null && (titleStyleValue = stepStyle.getTitleStyleValue()) != null) {
            TextView title = pi2RequestPermissionRationaleBinding.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            TextStylingKt.style$default(title, titleStyleValue, null, 2, null);
        }
        if (stepStyle != null && (textStyleValue = stepStyle.getTextStyleValue()) != null) {
            TextView message = pi2RequestPermissionRationaleBinding.message;
            Intrinsics.checkNotNullExpressionValue(message, "message");
            TextStylingKt.style$default(message, textStyleValue, null, 2, null);
        }
        if (stepStyle != null && (buttonPrimaryStyleValue = stepStyle.getButtonPrimaryStyleValue()) != null) {
            Intrinsics.checkNotNullExpressionValue(positiveButton, "positiveButton");
            ButtonStylingKt.style$default(positiveButton, buttonPrimaryStyleValue, false, !z2, false, 10, null);
        }
        if (stepStyle != null && (buttonSecondaryStyleValue = stepStyle.getButtonSecondaryStyleValue()) != null) {
            PersonaMaterialButton negativeButton2 = pi2RequestPermissionRationaleBinding.negativeButton;
            Intrinsics.checkNotNullExpressionValue(negativeButton2, "negativeButton");
            ButtonStylingKt.style$default(negativeButton2, buttonSecondaryStyleValue, false, !z2, false, 10, null);
        }
        return Unit.INSTANCE;
    }
}
