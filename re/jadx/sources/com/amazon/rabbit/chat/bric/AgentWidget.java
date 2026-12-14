package com.amazon.rabbit.chat.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageBusModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/chat/bric/AgentWidget;", "", "type", "", "data", "Lcom/amazon/rabbit/chat/bric/SDSHandoverWidgetData;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/chat/bric/SDSHandoverWidgetData;)V", "getType", "()Ljava/lang/String;", "getData", "()Lcom/amazon/rabbit/chat/bric/SDSHandoverWidgetData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AgentWidget {

    @SerializedName("data")
    private final SDSHandoverWidgetData data;

    @SerializedName("type")
    private final String type;

    public AgentWidget(String str, SDSHandoverWidgetData sDSHandoverWidgetData) {
        this.type = str;
        this.data = sDSHandoverWidgetData;
    }

    public /* synthetic */ AgentWidget(String str, SDSHandoverWidgetData sDSHandoverWidgetData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : sDSHandoverWidgetData);
    }

    public static /* synthetic */ AgentWidget copy$default(AgentWidget agentWidget, String str, SDSHandoverWidgetData sDSHandoverWidgetData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = agentWidget.type;
        }
        if ((i2 & 2) != 0) {
            sDSHandoverWidgetData = agentWidget.data;
        }
        return agentWidget.copy(str, sDSHandoverWidgetData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SDSHandoverWidgetData getData() {
        return this.data;
    }

    public final AgentWidget copy(String type, SDSHandoverWidgetData data) {
        return new AgentWidget(type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentWidget)) {
            return false;
        }
        AgentWidget agentWidget = (AgentWidget) other;
        return Intrinsics.areEqual(this.type, agentWidget.type) && Intrinsics.areEqual(this.data, agentWidget.data);
    }

    public final SDSHandoverWidgetData getData() {
        return this.data;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SDSHandoverWidgetData sDSHandoverWidgetData = this.data;
        return iHashCode + (sDSHandoverWidgetData != null ? sDSHandoverWidgetData.hashCode() : 0);
    }

    public String toString() {
        return "AgentWidget(type=" + this.type + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
