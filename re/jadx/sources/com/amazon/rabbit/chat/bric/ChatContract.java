package com.amazon.rabbit.chat.bric;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatContract;", "", "messages", "", "Lcom/amazon/rabbit/chat/bric/ChatMessage;", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "", "transporterId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getMessages", "()Ljava/util/List;", "getTransporterType", "()Ljava/lang/String;", "getTransporterId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChatContract {
    private final List<ChatMessage> messages;
    private final String transporterId;
    private final String transporterType;

    public ChatContract(List<ChatMessage> messages, String transporterType, String transporterId) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.messages = messages;
        this.transporterType = transporterType;
        this.transporterId = transporterId;
    }

    public /* synthetic */ ChatContract(List list, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? "unknown" : str, (i2 & 4) != 0 ? "default_transporter_chat_contract" : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatContract copy$default(ChatContract chatContract, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = chatContract.messages;
        }
        if ((i2 & 2) != 0) {
            str = chatContract.transporterType;
        }
        if ((i2 & 4) != 0) {
            str2 = chatContract.transporterId;
        }
        return chatContract.copy(list, str, str2);
    }

    public final List<ChatMessage> component1() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    public final ChatContract copy(List<ChatMessage> messages, String transporterType, String transporterId) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        return new ChatContract(messages, transporterType, transporterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatContract)) {
            return false;
        }
        ChatContract chatContract = (ChatContract) other;
        return Intrinsics.areEqual(this.messages, chatContract.messages) && Intrinsics.areEqual(this.transporterType, chatContract.transporterType) && Intrinsics.areEqual(this.transporterId, chatContract.transporterId);
    }

    public final List<ChatMessage> getMessages() {
        return this.messages;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public int hashCode() {
        return this.transporterId.hashCode() + c$$ExternalSyntheticOutline0.m(this.messages.hashCode() * 31, 31, this.transporterType);
    }

    public String toString() {
        List<ChatMessage> list = this.messages;
        String str = this.transporterType;
        return G$$ExternalSyntheticOutline0.m(DeviceSetting$Builder$$ExternalSyntheticOutline0.m("ChatContract(messages=", ", transporterType=", str, ", transporterId=", list), this.transporterId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
