package com.amazon.rabbit.android.communication.models;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.data.TwoWayConversationDatabase;
import com.amazon.rabbit.android.data.pcs.model.ChatType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\u0089\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0010HÆ\u0001J\u0014\u00106\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u000209HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010#\"\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u001a\u0010\u0013\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010#\"\u0004\b(\u0010%¨\u0006;"}, d2 = {"Lcom/amazon/rabbit/android/communication/models/Conversation;", "", "chatId", "", "title", "type", "Lcom/amazon/rabbit/android/data/pcs/model/ChatType;", TwoWayConversationDatabase.COLUMN_TRANSPORTER_SESSION_ID, "substop", "Lcom/amazon/rabbit/android/communication/models/Substop;", "timing", "Lcom/amazon/rabbit/android/communication/models/Timing;", "lastMessage", "Lcom/amazon/rabbit/android/communication/models/Message;", "sessionId", TwoWayConversationDatabase.COLUMN_IS_PUBLISHED, "", "reasonCode", TwoWayConversationDatabase.COLUMN_MARKETPLACE_LOCALE, TwoWayConversationDatabase.COLUMN_IS_BADGE_ELIGIBLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/pcs/model/ChatType;Ljava/lang/String;Lcom/amazon/rabbit/android/communication/models/Substop;Lcom/amazon/rabbit/android/communication/models/Timing;Lcom/amazon/rabbit/android/communication/models/Message;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "getChatId", "()Ljava/lang/String;", "getTitle", "getType", "()Lcom/amazon/rabbit/android/data/pcs/model/ChatType;", "getTransporterSessionId", "getSubstop", "()Lcom/amazon/rabbit/android/communication/models/Substop;", "getTiming", "()Lcom/amazon/rabbit/android/communication/models/Timing;", "getLastMessage", "()Lcom/amazon/rabbit/android/communication/models/Message;", "getSessionId", "()Z", "setPublished", "(Z)V", "getReasonCode", "getMarketplaceLocale", "setBadgeEligible", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Conversation {
    private final String chatId;
    private boolean isBadgeEligible;
    private boolean isPublished;
    private final Message lastMessage;
    private final String marketplaceLocale;
    private final String reasonCode;
    private final String sessionId;
    private final Substop substop;
    private final Timing timing;
    private final String title;
    private final String transporterSessionId;
    private final ChatType type;

    public Conversation(String chatId, String title, ChatType type, String str, Substop substop, Timing timing, Message lastMessage, String str2, boolean z2, String str3, String marketplaceLocale, boolean z3) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(lastMessage, "lastMessage");
        Intrinsics.checkNotNullParameter(marketplaceLocale, "marketplaceLocale");
        this.chatId = chatId;
        this.title = title;
        this.type = type;
        this.transporterSessionId = str;
        this.substop = substop;
        this.timing = timing;
        this.lastMessage = lastMessage;
        this.sessionId = str2;
        this.isPublished = z2;
        this.reasonCode = str3;
        this.marketplaceLocale = marketplaceLocale;
        this.isBadgeEligible = z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Conversation(String str, String str2, ChatType chatType, String str3, Substop substop, Timing timing, Message message, String str4, boolean z2, String str5, String str6, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, chatType, str3, (i2 & 16) != 0 ? new Substop(null, 1, 0 == true ? 1 : 0) : substop, (i2 & 32) != 0 ? new Timing(0L, 0L, 0L, 7, null) : timing, (i2 & 64) != 0 ? new Message(null, 0L, 3, null) : message, (i2 & 128) != 0 ? new String() : str4, (i2 & 256) != 0 ? true : z2, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? "" : str6, (i2 & 2048) != 0 ? true : z3);
    }

    public static /* synthetic */ Conversation copy$default(Conversation conversation, String str, String str2, ChatType chatType, String str3, Substop substop, Timing timing, Message message, String str4, boolean z2, String str5, String str6, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = conversation.chatId;
        }
        if ((i2 & 2) != 0) {
            str2 = conversation.title;
        }
        if ((i2 & 4) != 0) {
            chatType = conversation.type;
        }
        if ((i2 & 8) != 0) {
            str3 = conversation.transporterSessionId;
        }
        if ((i2 & 16) != 0) {
            substop = conversation.substop;
        }
        if ((i2 & 32) != 0) {
            timing = conversation.timing;
        }
        if ((i2 & 64) != 0) {
            message = conversation.lastMessage;
        }
        if ((i2 & 128) != 0) {
            str4 = conversation.sessionId;
        }
        if ((i2 & 256) != 0) {
            z2 = conversation.isPublished;
        }
        if ((i2 & 512) != 0) {
            str5 = conversation.reasonCode;
        }
        if ((i2 & 1024) != 0) {
            str6 = conversation.marketplaceLocale;
        }
        if ((i2 & 2048) != 0) {
            z3 = conversation.isBadgeEligible;
        }
        String str7 = str6;
        boolean z4 = z3;
        boolean z5 = z2;
        String str8 = str5;
        Message message2 = message;
        String str9 = str4;
        Substop substop2 = substop;
        Timing timing2 = timing;
        return conversation.copy(str, str2, chatType, str3, substop2, timing2, message2, str9, z5, str8, str7, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMarketplaceLocale() {
        return this.marketplaceLocale;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsBadgeEligible() {
        return this.isBadgeEligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChatType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterSessionId() {
        return this.transporterSessionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Substop getSubstop() {
        return this.substop;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Timing getTiming() {
        return this.timing;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Message getLastMessage() {
        return this.lastMessage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsPublished() {
        return this.isPublished;
    }

    public final Conversation copy(String chatId, String title, ChatType type, String transporterSessionId, Substop substop, Timing timing, Message lastMessage, String sessionId, boolean isPublished, String reasonCode, String marketplaceLocale, boolean isBadgeEligible) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(lastMessage, "lastMessage");
        Intrinsics.checkNotNullParameter(marketplaceLocale, "marketplaceLocale");
        return new Conversation(chatId, title, type, transporterSessionId, substop, timing, lastMessage, sessionId, isPublished, reasonCode, marketplaceLocale, isBadgeEligible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conversation)) {
            return false;
        }
        Conversation conversation = (Conversation) other;
        return Intrinsics.areEqual(this.chatId, conversation.chatId) && Intrinsics.areEqual(this.title, conversation.title) && this.type == conversation.type && Intrinsics.areEqual(this.transporterSessionId, conversation.transporterSessionId) && Intrinsics.areEqual(this.substop, conversation.substop) && Intrinsics.areEqual(this.timing, conversation.timing) && Intrinsics.areEqual(this.lastMessage, conversation.lastMessage) && Intrinsics.areEqual(this.sessionId, conversation.sessionId) && this.isPublished == conversation.isPublished && Intrinsics.areEqual(this.reasonCode, conversation.reasonCode) && Intrinsics.areEqual(this.marketplaceLocale, conversation.marketplaceLocale) && this.isBadgeEligible == conversation.isBadgeEligible;
    }

    public final String getChatId() {
        return this.chatId;
    }

    public final Message getLastMessage() {
        return this.lastMessage;
    }

    public final String getMarketplaceLocale() {
        return this.marketplaceLocale;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Substop getSubstop() {
        return this.substop;
    }

    public final Timing getTiming() {
        return this.timing;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTransporterSessionId() {
        return this.transporterSessionId;
    }

    public final ChatType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + c$$ExternalSyntheticOutline0.m(this.chatId.hashCode() * 31, 31, this.title)) * 31;
        String str = this.transporterSessionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Substop substop = this.substop;
        int iHashCode3 = (this.lastMessage.hashCode() + ((this.timing.hashCode() + ((iHashCode2 + (substop == null ? 0 : substop.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.sessionId;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isPublished);
        String str3 = this.reasonCode;
        return Boolean.hashCode(this.isBadgeEligible) + c$$ExternalSyntheticOutline0.m((iM + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.marketplaceLocale);
    }

    public final boolean isBadgeEligible() {
        return this.isBadgeEligible;
    }

    public final boolean isPublished() {
        return this.isPublished;
    }

    public final void setBadgeEligible(boolean z2) {
        this.isBadgeEligible = z2;
    }

    public final void setPublished(boolean z2) {
        this.isPublished = z2;
    }

    public String toString() {
        String str = this.chatId;
        String str2 = this.title;
        ChatType chatType = this.type;
        String str3 = this.transporterSessionId;
        Substop substop = this.substop;
        Timing timing = this.timing;
        Message message = this.lastMessage;
        String str4 = this.sessionId;
        boolean z2 = this.isPublished;
        String str5 = this.reasonCode;
        String str6 = this.marketplaceLocale;
        boolean z3 = this.isBadgeEligible;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Conversation(chatId=", str, ", title=", str2, ", type=");
        sbM.append(chatType);
        sbM.append(", transporterSessionId=");
        sbM.append(str3);
        sbM.append(", substop=");
        sbM.append(substop);
        sbM.append(", timing=");
        sbM.append(timing);
        sbM.append(", lastMessage=");
        sbM.append(message);
        sbM.append(", sessionId=");
        sbM.append(str4);
        sbM.append(", isPublished=");
        CanvasKt$$ExternalSyntheticOutline0.m(", reasonCode=", str5, ", marketplaceLocale=", sbM, z2);
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str6, ", isBadgeEligible=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, z3);
    }
}
