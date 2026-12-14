package com.withpersona.sdk2.inquiry.steps.ui.components;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: UiComponentGroup.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponentGroup;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/UiComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/ClickableStackComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/FooterComponent;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/HorizontalStackComponent;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UiComponentGroup extends UiComponent {
    List<UiComponent> getChildren();

    UiComponentGroup updateChildren(List<? extends UiComponent> list);
}
