package com.amazon.rabbit.chat.bric;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageBusModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/chat/bric/AgentResult;", "", "message", "", "widgets", "", "Lcom/amazon/rabbit/chat/bric/AgentWidget;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getMessage", "()Ljava/lang/String;", "getWidgets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AgentResult {

    @SerializedName("message")
    private final String message;

    @SerializedName("widgets")
    private final List<AgentWidget> widgets;

    public AgentResult(String str, List<AgentWidget> list) {
        this.message = str;
        this.widgets = list;
    }

    public /* synthetic */ AgentResult(String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgentResult copy$default(AgentResult agentResult, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = agentResult.message;
        }
        if ((i2 & 2) != 0) {
            list = agentResult.widgets;
        }
        return agentResult.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<AgentWidget> component2() {
        return this.widgets;
    }

    public final AgentResult copy(String message, List<AgentWidget> widgets) {
        return new AgentResult(message, widgets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentResult)) {
            return false;
        }
        AgentResult agentResult = (AgentResult) other;
        return Intrinsics.areEqual(this.message, agentResult.message) && Intrinsics.areEqual(this.widgets, agentResult.widgets);
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<AgentWidget> getWidgets() {
        return this.widgets;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AgentWidget> list = this.widgets;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("AgentResult(message=", this.message, ", widgets=", CrashDetailKeys.CLOSED_PARENTHESIS, this.widgets);
    }
}
