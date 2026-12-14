package com.amazon.rabbit.activityhub.faq.gateway;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.resources.StringKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FAQDefinitionsGateway.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/activityhub/faq/gateway/HyperlinkDefinition;", "", "hyperlinkText", "Lcom/amazon/rabbit/activityhub/resources/StringKey;", "hyperlinkUrl", "", "<init>", "(Lcom/amazon/rabbit/activityhub/resources/StringKey;Ljava/lang/String;)V", "getHyperlinkText", "()Lcom/amazon/rabbit/activityhub/resources/StringKey;", "getHyperlinkUrl", "()Ljava/lang/String;", "setHyperlinkUrl", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HyperlinkDefinition {
    public static final int $stable = 8;
    private final StringKey hyperlinkText;
    private String hyperlinkUrl;

    public HyperlinkDefinition(StringKey hyperlinkText, String str) {
        Intrinsics.checkNotNullParameter(hyperlinkText, "hyperlinkText");
        this.hyperlinkText = hyperlinkText;
        this.hyperlinkUrl = str;
    }

    public static /* synthetic */ HyperlinkDefinition copy$default(HyperlinkDefinition hyperlinkDefinition, StringKey stringKey, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stringKey = hyperlinkDefinition.hyperlinkText;
        }
        if ((i2 & 2) != 0) {
            str = hyperlinkDefinition.hyperlinkUrl;
        }
        return hyperlinkDefinition.copy(stringKey, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringKey getHyperlinkText() {
        return this.hyperlinkText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHyperlinkUrl() {
        return this.hyperlinkUrl;
    }

    public final HyperlinkDefinition copy(StringKey hyperlinkText, String hyperlinkUrl) {
        Intrinsics.checkNotNullParameter(hyperlinkText, "hyperlinkText");
        return new HyperlinkDefinition(hyperlinkText, hyperlinkUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HyperlinkDefinition)) {
            return false;
        }
        HyperlinkDefinition hyperlinkDefinition = (HyperlinkDefinition) other;
        return this.hyperlinkText == hyperlinkDefinition.hyperlinkText && Intrinsics.areEqual(this.hyperlinkUrl, hyperlinkDefinition.hyperlinkUrl);
    }

    public final StringKey getHyperlinkText() {
        return this.hyperlinkText;
    }

    public final String getHyperlinkUrl() {
        return this.hyperlinkUrl;
    }

    public int hashCode() {
        int iHashCode = this.hyperlinkText.hashCode() * 31;
        String str = this.hyperlinkUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setHyperlinkUrl(String str) {
        this.hyperlinkUrl = str;
    }

    public String toString() {
        return "HyperlinkDefinition(hyperlinkText=" + this.hyperlinkText + ", hyperlinkUrl=" + this.hyperlinkUrl + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
