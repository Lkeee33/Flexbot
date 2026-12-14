package com.amazon.rabbit.chat.bric;

import a.C0742g$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageBusModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/chat/bric/SDSHandoverWidgetData;", "", "reason", "", "topic", "yesButtonText", "noButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getTopic", "getYesButtonText", "getNoButtonText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SDSHandoverWidgetData {

    @SerializedName("no_button_text")
    private final String noButtonText;

    @SerializedName("reason")
    private final String reason;

    @SerializedName("topic")
    private final String topic;

    @SerializedName("yes_button_text")
    private final String yesButtonText;

    public SDSHandoverWidgetData() {
        this(null, null, null, null, 15, null);
    }

    public SDSHandoverWidgetData(String str, String str2, String str3, String str4) {
        this.reason = str;
        this.topic = str2;
        this.yesButtonText = str3;
        this.noButtonText = str4;
    }

    public /* synthetic */ SDSHandoverWidgetData(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ SDSHandoverWidgetData copy$default(SDSHandoverWidgetData sDSHandoverWidgetData, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sDSHandoverWidgetData.reason;
        }
        if ((i2 & 2) != 0) {
            str2 = sDSHandoverWidgetData.topic;
        }
        if ((i2 & 4) != 0) {
            str3 = sDSHandoverWidgetData.yesButtonText;
        }
        if ((i2 & 8) != 0) {
            str4 = sDSHandoverWidgetData.noButtonText;
        }
        return sDSHandoverWidgetData.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getYesButtonText() {
        return this.yesButtonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNoButtonText() {
        return this.noButtonText;
    }

    public final SDSHandoverWidgetData copy(String reason, String topic, String yesButtonText, String noButtonText) {
        return new SDSHandoverWidgetData(reason, topic, yesButtonText, noButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDSHandoverWidgetData)) {
            return false;
        }
        SDSHandoverWidgetData sDSHandoverWidgetData = (SDSHandoverWidgetData) other;
        return Intrinsics.areEqual(this.reason, sDSHandoverWidgetData.reason) && Intrinsics.areEqual(this.topic, sDSHandoverWidgetData.topic) && Intrinsics.areEqual(this.yesButtonText, sDSHandoverWidgetData.yesButtonText) && Intrinsics.areEqual(this.noButtonText, sDSHandoverWidgetData.noButtonText);
    }

    public final String getNoButtonText() {
        return this.noButtonText;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final String getYesButtonText() {
        return this.yesButtonText;
    }

    public int hashCode() {
        String str = this.reason;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.topic;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.yesButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noButtonText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.reason;
        String str2 = this.topic;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("SDSHandoverWidgetData(reason=", str, ", topic=", str2, ", yesButtonText="), this.yesButtonText, ", noButtonText=", this.noButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
