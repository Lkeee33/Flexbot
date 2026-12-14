package com.amazon.rabbit.android.routingFeedback.brics.feedbackIngress;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackIngressCardContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/FeedbackIngressButtonConfig;", "", "buttonId", "", "button", "Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/RDSToggleIconButtonConfig;", "uiElementName", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/RDSToggleIconButtonConfig;Ljava/lang/String;)V", "getButtonId", "()Ljava/lang/String;", "getButton", "()Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/RDSToggleIconButtonConfig;", "getUiElementName", "setUiElementName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackIngressButtonConfig {
    private final RDSToggleIconButtonConfig button;
    private final String buttonId;
    private String uiElementName;

    public FeedbackIngressButtonConfig(String buttonId, RDSToggleIconButtonConfig button, String uiElementName) {
        Intrinsics.checkNotNullParameter(buttonId, "buttonId");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(uiElementName, "uiElementName");
        this.buttonId = buttonId;
        this.button = button;
        this.uiElementName = uiElementName;
    }

    public /* synthetic */ FeedbackIngressButtonConfig(String str, RDSToggleIconButtonConfig rDSToggleIconButtonConfig, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, rDSToggleIconButtonConfig, (i2 & 4) != 0 ? str : str2);
    }

    public static /* synthetic */ FeedbackIngressButtonConfig copy$default(FeedbackIngressButtonConfig feedbackIngressButtonConfig, String str, RDSToggleIconButtonConfig rDSToggleIconButtonConfig, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = feedbackIngressButtonConfig.buttonId;
        }
        if ((i2 & 2) != 0) {
            rDSToggleIconButtonConfig = feedbackIngressButtonConfig.button;
        }
        if ((i2 & 4) != 0) {
            str2 = feedbackIngressButtonConfig.uiElementName;
        }
        return feedbackIngressButtonConfig.copy(str, rDSToggleIconButtonConfig, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getButtonId() {
        return this.buttonId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RDSToggleIconButtonConfig getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUiElementName() {
        return this.uiElementName;
    }

    public final FeedbackIngressButtonConfig copy(String buttonId, RDSToggleIconButtonConfig button, String uiElementName) {
        Intrinsics.checkNotNullParameter(buttonId, "buttonId");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(uiElementName, "uiElementName");
        return new FeedbackIngressButtonConfig(buttonId, button, uiElementName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackIngressButtonConfig)) {
            return false;
        }
        FeedbackIngressButtonConfig feedbackIngressButtonConfig = (FeedbackIngressButtonConfig) other;
        return Intrinsics.areEqual(this.buttonId, feedbackIngressButtonConfig.buttonId) && Intrinsics.areEqual(this.button, feedbackIngressButtonConfig.button) && Intrinsics.areEqual(this.uiElementName, feedbackIngressButtonConfig.uiElementName);
    }

    public final RDSToggleIconButtonConfig getButton() {
        return this.button;
    }

    public final String getButtonId() {
        return this.buttonId;
    }

    public final String getUiElementName() {
        return this.uiElementName;
    }

    public int hashCode() {
        return this.uiElementName.hashCode() + ((this.button.hashCode() + (this.buttonId.hashCode() * 31)) * 31);
    }

    public final void setUiElementName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uiElementName = str;
    }

    public String toString() {
        String str = this.buttonId;
        RDSToggleIconButtonConfig rDSToggleIconButtonConfig = this.button;
        String str2 = this.uiElementName;
        StringBuilder sb = new StringBuilder("FeedbackIngressButtonConfig(buttonId=");
        sb.append(str);
        sb.append(", button=");
        sb.append(rDSToggleIconButtonConfig);
        sb.append(", uiElementName=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
