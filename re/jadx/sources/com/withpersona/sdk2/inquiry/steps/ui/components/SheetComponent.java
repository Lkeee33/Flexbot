package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.steps.ui.UiComponentScreen;
import kotlin.Metadata;

/* JADX INFO: compiled from: SheetComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/SheetComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/CreatePersonaSheetComponent;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SheetComponent extends UiComponent {
    static /* synthetic */ boolean access$getHideWhenTappedOutside$jd(SheetComponent sheetComponent) {
        sheetComponent.getClass();
        return true;
    }

    default boolean getHideWhenTappedOutside() {
        return true;
    }

    UiComponentScreen getScreen();

    boolean getShowing();

    boolean getShown();

    void setShowing(boolean z2);

    void setShown();
}
