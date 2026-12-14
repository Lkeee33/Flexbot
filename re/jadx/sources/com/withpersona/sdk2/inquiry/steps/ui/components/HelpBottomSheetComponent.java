package com.withpersona.sdk2.inquiry.steps.ui.components;

import com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet.HelpBottomSheetViewModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: UiComponentAttributes.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/HelpBottomSheetComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HelpBottomSheetComponent extends UiComponent {
    static /* synthetic */ HelpBottomSheetViewModel getViewModel$default(HelpBottomSheetComponent helpBottomSheetComponent, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getViewModel");
        }
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return helpBottomSheetComponent.getViewModel(i2);
    }

    HelpBottomSheetViewModel getViewModel(int i2);

    boolean isEnabled();
}
