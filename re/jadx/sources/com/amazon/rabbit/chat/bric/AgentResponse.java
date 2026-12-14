package com.amazon.rabbit.chat.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageBusModels.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/chat/bric/AgentResponse;", "", "result", "Lcom/amazon/rabbit/chat/bric/AgentResult;", "<init>", "(Lcom/amazon/rabbit/chat/bric/AgentResult;)V", "getResult", "()Lcom/amazon/rabbit/chat/bric/AgentResult;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AgentResponse {

    @SerializedName("result")
    private final AgentResult result;

    public AgentResponse(AgentResult agentResult) {
        this.result = agentResult;
    }

    public static /* synthetic */ AgentResponse copy$default(AgentResponse agentResponse, AgentResult agentResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            agentResult = agentResponse.result;
        }
        return agentResponse.copy(agentResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AgentResult getResult() {
        return this.result;
    }

    public final AgentResponse copy(AgentResult result) {
        return new AgentResponse(result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AgentResponse) && Intrinsics.areEqual(this.result, ((AgentResponse) other).result);
    }

    public final AgentResult getResult() {
        return this.result;
    }

    public int hashCode() {
        AgentResult agentResult = this.result;
        if (agentResult == null) {
            return 0;
        }
        return agentResult.hashCode();
    }

    public String toString() {
        return "AgentResponse(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
