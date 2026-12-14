package com.withpersona.sdk2.inquiry.ui;

import android.view.View;
import android.view.ViewGroup;
import com.withpersona.sdk2.inquiry.steps.ui.UiStepBottomSheet;
import com.withpersona.sdk2.inquiry.steps.ui.components.SheetComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: NestedUiBottomSheetController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class NestedUiBottomSheetController {
    public final ViewGroup contentView;
    public UiStepBottomSheet currentBottomSheet;
    public SheetComponent currentSheetComponent;

    public NestedUiBottomSheetController(ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$1(Ref$ObjectRef ref$ObjectRef) {
        ((Function0) ref$ObjectRef.element).invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$3(SheetComponent sheetComponent, NestedUiBottomSheetController nestedUiBottomSheetController, View view) {
        sheetComponent.setShown();
        sheetComponent.setShowing(false);
        nestedUiBottomSheetController.contentView.removeView(view);
        nestedUiBottomSheetController.currentSheetComponent = null;
        nestedUiBottomSheetController.currentBottomSheet = null;
        return Unit.INSTANCE;
    }
}
