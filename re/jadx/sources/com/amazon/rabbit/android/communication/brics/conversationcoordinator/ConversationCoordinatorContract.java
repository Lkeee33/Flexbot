package com.amazon.rabbit.android.communication.brics.conversationcoordinator;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.communication.EntrypointType;
import com.amazon.transcommunication.ConversationTopic;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationCoordinatorContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/conversationcoordinator/ConversationCoordinatorContract;", "", "entrypointType", "Lcom/amazon/rabbit/android/presentation/communication/EntrypointType;", "chatID", "", "substopKey", "conversationTopic", "Lcom/amazon/transcommunication/ConversationTopic;", "showHelpMenuOption", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/communication/EntrypointType;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/transcommunication/ConversationTopic;Z)V", "getEntrypointType", "()Lcom/amazon/rabbit/android/presentation/communication/EntrypointType;", "getChatID", "()Ljava/lang/String;", "getSubstopKey", "getConversationTopic", "()Lcom/amazon/transcommunication/ConversationTopic;", "getShowHelpMenuOption", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ConversationCoordinatorContract {
    private final String chatID;
    private final ConversationTopic conversationTopic;
    private final EntrypointType entrypointType;
    private final boolean showHelpMenuOption;
    private final String substopKey;

    public ConversationCoordinatorContract(EntrypointType entrypointType, String str, String str2, ConversationTopic conversationTopic, boolean z2) {
        Intrinsics.checkNotNullParameter(entrypointType, "entrypointType");
        this.entrypointType = entrypointType;
        this.chatID = str;
        this.substopKey = str2;
        this.conversationTopic = conversationTopic;
        this.showHelpMenuOption = z2;
    }

    public /* synthetic */ ConversationCoordinatorContract(EntrypointType entrypointType, String str, String str2, ConversationTopic conversationTopic, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(entrypointType, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : conversationTopic, (i2 & 16) != 0 ? true : z2);
    }

    public static /* synthetic */ ConversationCoordinatorContract copy$default(ConversationCoordinatorContract conversationCoordinatorContract, EntrypointType entrypointType, String str, String str2, ConversationTopic conversationTopic, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            entrypointType = conversationCoordinatorContract.entrypointType;
        }
        if ((i2 & 2) != 0) {
            str = conversationCoordinatorContract.chatID;
        }
        if ((i2 & 4) != 0) {
            str2 = conversationCoordinatorContract.substopKey;
        }
        if ((i2 & 8) != 0) {
            conversationTopic = conversationCoordinatorContract.conversationTopic;
        }
        if ((i2 & 16) != 0) {
            z2 = conversationCoordinatorContract.showHelpMenuOption;
        }
        boolean z3 = z2;
        String str3 = str2;
        return conversationCoordinatorContract.copy(entrypointType, str, str3, conversationTopic, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EntrypointType getEntrypointType() {
        return this.entrypointType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChatID() {
        return this.chatID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ConversationTopic getConversationTopic() {
        return this.conversationTopic;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowHelpMenuOption() {
        return this.showHelpMenuOption;
    }

    public final ConversationCoordinatorContract copy(EntrypointType entrypointType, String chatID, String substopKey, ConversationTopic conversationTopic, boolean showHelpMenuOption) {
        Intrinsics.checkNotNullParameter(entrypointType, "entrypointType");
        return new ConversationCoordinatorContract(entrypointType, chatID, substopKey, conversationTopic, showHelpMenuOption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationCoordinatorContract)) {
            return false;
        }
        ConversationCoordinatorContract conversationCoordinatorContract = (ConversationCoordinatorContract) other;
        return this.entrypointType == conversationCoordinatorContract.entrypointType && Intrinsics.areEqual(this.chatID, conversationCoordinatorContract.chatID) && Intrinsics.areEqual(this.substopKey, conversationCoordinatorContract.substopKey) && this.conversationTopic == conversationCoordinatorContract.conversationTopic && this.showHelpMenuOption == conversationCoordinatorContract.showHelpMenuOption;
    }

    public final String getChatID() {
        return this.chatID;
    }

    public final ConversationTopic getConversationTopic() {
        return this.conversationTopic;
    }

    public final EntrypointType getEntrypointType() {
        return this.entrypointType;
    }

    public final boolean getShowHelpMenuOption() {
        return this.showHelpMenuOption;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public int hashCode() {
        int iHashCode = this.entrypointType.hashCode() * 31;
        String str = this.chatID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.substopKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ConversationTopic conversationTopic = this.conversationTopic;
        return Boolean.hashCode(this.showHelpMenuOption) + ((iHashCode3 + (conversationTopic != null ? conversationTopic.hashCode() : 0)) * 31);
    }

    public String toString() {
        EntrypointType entrypointType = this.entrypointType;
        String str = this.chatID;
        String str2 = this.substopKey;
        ConversationTopic conversationTopic = this.conversationTopic;
        boolean z2 = this.showHelpMenuOption;
        StringBuilder sb = new StringBuilder("ConversationCoordinatorContract(entrypointType=");
        sb.append(entrypointType);
        sb.append(", chatID=");
        sb.append(str);
        sb.append(", substopKey=");
        sb.append(str2);
        sb.append(", conversationTopic=");
        sb.append(conversationTopic);
        sb.append(", showHelpMenuOption=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
