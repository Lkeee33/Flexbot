package com.amazon.rabbit.issuecenter.view.screens;

import com.amazon.rabbit.issuecenter.metric.IssueCenterUiElement;
import com.amazon.rabbit.lapin.metric.UiElement;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ErrorScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/issuecenter/view/screens/IssueCenterErrorType;", "", "uiElement", "Lcom/amazon/rabbit/lapin/metric/UiElement;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/lapin/metric/UiElement;)V", "getUiElement", "()Lcom/amazon/rabbit/lapin/metric/UiElement;", "GENERAL", "SYSTEM", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum IssueCenterErrorType {
    GENERAL(IssueCenterUiElement.RETRY_BUTTON),
    SYSTEM(IssueCenterUiElement.GO_BACK_HOME_BUTTON);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final UiElement uiElement;

    IssueCenterErrorType(UiElement uiElement) {
        this.uiElement = uiElement;
    }

    public static EnumEntries<IssueCenterErrorType> getEntries() {
        return $ENTRIES;
    }

    public final UiElement getUiElement() {
        return this.uiElement;
    }
}
