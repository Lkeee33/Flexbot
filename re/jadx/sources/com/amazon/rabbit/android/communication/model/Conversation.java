package com.amazon.rabbit.android.communication.model;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.communication.data.TwoWayConversationDatabase;
import com.amazon.rabbit.android.data.pcs.model.ChatType;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.data.tcs.ChatSession;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0000\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u001bB+\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0000\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u001cB\u008d\u0001\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u001fB\u0095\u0001\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010 B#\b\u0016\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010%J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\t\u0010E\u001a\u00020\rHÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\t\u0010G\u001a\u00020\u0011HÆ\u0003J\t\u0010H\u001a\u00020\rHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0011HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0011HÆ\u0003JÉ\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0011HÆ\u0001J\u0014\u0010O\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Q\u001a\u00020RHÖ\u0081\u0004J\n\u0010S\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00101\"\u0004\b7\u00108R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u00105R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010'R\u0011\u0010\u0017\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00105¨\u0006T"}, d2 = {"Lcom/amazon/rabbit/android/communication/model/Conversation;", "", "chatId", "", "title", "type", "Lcom/amazon/rabbit/android/data/pcs/model/ChatType;", TwoWayConversationDatabase.COLUMN_TRANSPORTER_SESSION_ID, "substopKey", EzeAPIConstants.KEY_CUSTOMER_NAME, "customerAddress", "previewMessageText", TwoWayConversationDatabase.COLUMN_MESSAGE_TIMESTAMP, "", "expiryTime", TwoWayConversationDatabase.COLUMN_EXTEND_TIME, "hasUnreadMessages", "", TwoWayConversationDatabase.COLUMN_LAST_SEEN_TIMESTAMP, "sessionId", TwoWayConversationDatabase.COLUMN_IS_PUBLISHED, "reasonCode", TwoWayConversationDatabase.COLUMN_MARKETPLACE_LOCALE, "isLockedByOtherParticipant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/pcs/model/ChatType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJZJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "conversation", "(Lcom/amazon/rabbit/android/communication/model/Conversation;Z)V", "(Lcom/amazon/rabbit/android/communication/model/Conversation;ZLjava/lang/String;J)V", "substop", "Lcom/amazon/rabbit/android/data/stops/model/Substop;", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/pcs/model/ChatType;Ljava/lang/String;Lcom/amazon/rabbit/android/data/stops/model/Substop;Ljava/lang/String;JJJZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/pcs/model/ChatType;Ljava/lang/String;Lcom/amazon/rabbit/android/data/stops/model/Substop;Ljava/lang/String;JJJZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Z)V", "chatSession", "Lcom/amazon/rabbit/android/data/tcs/ChatSession;", "preChatInfo", "Lcom/amazon/rabbit/android/communication/model/PreChatInfo;", "(Lcom/amazon/rabbit/android/data/tcs/ChatSession;Lcom/amazon/rabbit/android/communication/model/PreChatInfo;Z)V", "getChatId", "()Ljava/lang/String;", "getTitle", "getType", "()Lcom/amazon/rabbit/android/data/pcs/model/ChatType;", "getTransporterSessionId", "getSubstopKey", "getCustomerName", "getCustomerAddress", "getPreviewMessageText", "getMessageTimestamp", "()J", "getExpiryTime", "getExtendTime", "getHasUnreadMessages", "()Z", "getLastSeenTimestamp", "setLastSeenTimestamp", "(J)V", "getSessionId", "getReasonCode", "getMarketplaceLocale", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Conversation {
    private final String chatId;
    private final String customerAddress;
    private final String customerName;
    private final long expiryTime;
    private final long extendTime;
    private final boolean hasUnreadMessages;
    private final boolean isLockedByOtherParticipant;
    private final boolean isPublished;
    private long lastSeenTimestamp;
    private final String marketplaceLocale;
    private final long messageTimestamp;
    private final String previewMessageText;
    private final String reasonCode;
    private final String sessionId;
    private final String substopKey;
    private final String title;
    private final String transporterSessionId;
    private final ChatType type;

    /* JADX WARN: Illegal instructions before constructor call */
    public Conversation(Conversation conversation, boolean z2) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        String str = conversation.chatId;
        String str2 = conversation.title;
        ChatType chatType = conversation.type;
        String str3 = conversation.sessionId;
        long j2 = 0;
        boolean z3 = false;
        String str4 = null;
        this(str, str2, chatType, conversation.transporterSessionId, conversation.substopKey, conversation.customerName, conversation.customerAddress, conversation.previewMessageText, conversation.messageTimestamp, conversation.expiryTime, conversation.extendTime, z2, j2, str3, z3, str4, conversation.marketplaceLocale, conversation.isLockedByOtherParticipant, 53248, null);
    }

    public /* synthetic */ Conversation(Conversation conversation, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversation, (i2 & 2) != 0 ? false : z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Conversation(Conversation conversation, boolean z2, String previewMessageText, long j2) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        String str = conversation.chatId;
        String str2 = conversation.title;
        ChatType chatType = conversation.type;
        String str3 = conversation.sessionId;
        long j3 = 0;
        boolean z3 = false;
        String str4 = null;
        this(str, str2, chatType, conversation.transporterSessionId, conversation.substopKey, conversation.customerName, conversation.customerAddress, previewMessageText, j2, conversation.expiryTime, conversation.extendTime, z2, j3, str3, z3, str4, conversation.marketplaceLocale, conversation.isLockedByOtherParticipant, 53248, null);
    }

    public /* synthetic */ Conversation(Conversation conversation, boolean z2, String str, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversation, (i2 & 2) != 0 ? true : z2, str, j2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Conversation(ChatSession chatSession, PreChatInfo preChatInfo, boolean z2) {
        Intrinsics.checkNotNullParameter(chatSession, "chatSession");
        Intrinsics.checkNotNullParameter(preChatInfo, "preChatInfo");
        String chatId = chatSession.getChatId();
        String customerAddress = preChatInfo.getCustomerAddress();
        ChatType type = chatSession.getType();
        String transporterSessionId = chatSession.getTransporterSessionId();
        String substopKey = preChatInfo.getSubstopKey();
        String customerName = preChatInfo.getCustomerName();
        String customerAddress2 = preChatInfo.getCustomerAddress();
        long messageTimestamp = preChatInfo.getMessageTimestamp();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long chatExpirationTimeEpochSeconds = chatSession.getChatExpirationTimeEpochSeconds();
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        this(chatId, customerAddress, type, transporterSessionId, substopKey, customerName, customerAddress2, "", messageTimestamp, timeUnit.convert(chatExpirationTimeEpochSeconds, timeUnit2), timeUnit.convert(chatSession.getChatWindowOpenTimeAfterDeactivation(), timeUnit2), z2, 0L, null, false, null, chatSession.getMarketplaceLocale(), false, 192512, null);
    }

    public /* synthetic */ Conversation(ChatSession chatSession, PreChatInfo preChatInfo, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatSession, preChatInfo, (i2 & 4) != 0 ? false : z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Conversation(String chatId, ChatType type, String str, Substop substop, String previewMessageText, long j2, long j3, long j4, boolean z2, String str2, boolean z3, String str3, String marketplaceLocale, boolean z4) {
        Address location;
        String strJoinToString$default;
        Address location2;
        Address location3;
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        Intrinsics.checkNotNullParameter(marketplaceLocale, "marketplaceLocale");
        String strJoinToString$default2 = (substop == null || (location3 = substop.getLocation()) == null || (strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{location3.getAddress1(), location3.getAddress2()}), " ", null, null, 0, null, null, 62, null)) == null) ? "" : strJoinToString$default2;
        String name = null;
        String substopKey = substop != null ? substop.getSubstopKey() : null;
        if (substop != null && (location2 = substop.getLocation()) != null) {
            name = location2.getName();
        }
        this(chatId, strJoinToString$default2, type, str, substopKey, name, (substop == null || (location = substop.getLocation()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{location.getAddress1(), location.getAddress2()}), " ", null, null, 0, null, null, 62, null)) == null) ? "" : strJoinToString$default, previewMessageText, j2, j3, j4, z2, 0L, str2, z3, str3, marketplaceLocale, z4, 4096, null);
    }

    public /* synthetic */ Conversation(String str, ChatType chatType, String str2, Substop substop, String str3, long j2, long j3, long j4, boolean z2, String str4, boolean z3, String str5, String str6, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, chatType, str2, substop, str3, (i2 & 32) != 0 ? 0L : j2, j3, j4, z2, (i2 & 512) != 0 ? new String() : str4, (i2 & 1024) != 0 ? true : z3, (i2 & 2048) != 0 ? null : str5, (i2 & 4096) != 0 ? "" : str6, (i2 & 8192) != 0 ? false : z4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Conversation(String chatId, String title, ChatType type, String str, Substop substop, String previewMessageText, long j2, long j3, long j4, boolean z2, String str2, boolean z3, String str3, String marketplaceLocale, boolean z4) {
        Address location;
        String strJoinToString$default;
        Address location2;
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        Intrinsics.checkNotNullParameter(marketplaceLocale, "marketplaceLocale");
        String name = null;
        String substopKey = substop != null ? substop.getSubstopKey() : null;
        if (substop != null && (location2 = substop.getLocation()) != null) {
            name = location2.getName();
        }
        this(chatId, title, type, str, substopKey, name, (substop == null || (location = substop.getLocation()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{location.getAddress1(), location.getAddress2()}), " ", null, null, 0, null, null, 62, null)) == null) ? "" : strJoinToString$default, previewMessageText, j2, j3, j4, z2, 0L, str2, z3, str3, marketplaceLocale, z4, 4096, null);
    }

    public /* synthetic */ Conversation(String str, String str2, ChatType chatType, String str3, Substop substop, String str4, long j2, long j3, long j4, boolean z2, String str5, boolean z3, String str6, String str7, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, chatType, str3, substop, str4, (i2 & 64) != 0 ? 0L : j2, j3, j4, z2, (i2 & 1024) != 0 ? new String() : str5, (i2 & 2048) != 0 ? true : z3, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? "" : str7, (i2 & 16384) != 0 ? false : z4);
    }

    public Conversation(String chatId, String title, ChatType type, String str, String str2, String str3, String str4, String previewMessageText, long j2, long j3, long j4, boolean z2, long j5, String str5, boolean z3, String str6, String marketplaceLocale, boolean z4) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        Intrinsics.checkNotNullParameter(marketplaceLocale, "marketplaceLocale");
        this.chatId = chatId;
        this.title = title;
        this.type = type;
        this.transporterSessionId = str;
        this.substopKey = str2;
        this.customerName = str3;
        this.customerAddress = str4;
        this.previewMessageText = previewMessageText;
        this.messageTimestamp = j2;
        this.expiryTime = j3;
        this.extendTime = j4;
        this.hasUnreadMessages = z2;
        this.lastSeenTimestamp = j5;
        this.sessionId = str5;
        this.isPublished = z3;
        this.reasonCode = str6;
        this.marketplaceLocale = marketplaceLocale;
        this.isLockedByOtherParticipant = z4;
    }

    public /* synthetic */ Conversation(String str, String str2, ChatType chatType, String str3, String str4, String str5, String str6, String str7, long j2, long j3, long j4, boolean z2, long j5, String str8, boolean z3, String str9, String str10, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, chatType, str3, str4, str5, str6, str7, (i2 & 256) != 0 ? 0L : j2, j3, j4, z2, (i2 & 4096) != 0 ? 0L : j5, (i2 & 8192) != 0 ? new String() : str8, (i2 & 16384) != 0 ? true : z3, (32768 & i2) != 0 ? null : str9, (65536 & i2) != 0 ? "" : str10, (i2 & 131072) != 0 ? false : z4);
    }

    public static /* synthetic */ Conversation copy$default(Conversation conversation, String str, String str2, ChatType chatType, String str3, String str4, String str5, String str6, String str7, long j2, long j3, long j4, boolean z2, long j5, String str8, boolean z3, String str9, String str10, boolean z4, int i2, Object obj) {
        boolean z5;
        String str11;
        String str12 = (i2 & 1) != 0 ? conversation.chatId : str;
        String str13 = (i2 & 2) != 0 ? conversation.title : str2;
        ChatType chatType2 = (i2 & 4) != 0 ? conversation.type : chatType;
        String str14 = (i2 & 8) != 0 ? conversation.transporterSessionId : str3;
        String str15 = (i2 & 16) != 0 ? conversation.substopKey : str4;
        String str16 = (i2 & 32) != 0 ? conversation.customerName : str5;
        String str17 = (i2 & 64) != 0 ? conversation.customerAddress : str6;
        String str18 = (i2 & 128) != 0 ? conversation.previewMessageText : str7;
        long j6 = (i2 & 256) != 0 ? conversation.messageTimestamp : j2;
        long j7 = (i2 & 512) != 0 ? conversation.expiryTime : j3;
        long j8 = (i2 & 1024) != 0 ? conversation.extendTime : j4;
        String str19 = str12;
        boolean z6 = (i2 & 2048) != 0 ? conversation.hasUnreadMessages : z2;
        String str20 = str13;
        long j9 = (i2 & 4096) != 0 ? conversation.lastSeenTimestamp : j5;
        String str21 = (i2 & 8192) != 0 ? conversation.sessionId : str8;
        boolean z7 = (i2 & 16384) != 0 ? conversation.isPublished : z3;
        String str22 = (i2 & 32768) != 0 ? conversation.reasonCode : str9;
        String str23 = (i2 & 65536) != 0 ? conversation.marketplaceLocale : str10;
        if ((i2 & 131072) != 0) {
            str11 = str23;
            z5 = conversation.isLockedByOtherParticipant;
        } else {
            z5 = z4;
            str11 = str23;
        }
        return conversation.copy(str19, str20, chatType2, str14, str15, str16, str17, str18, j6, j7, j8, z6, j9, str21, z7, str22, str11, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getExpiryTime() {
        return this.expiryTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getExtendTime() {
        return this.extendTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHasUnreadMessages() {
        return this.hasUnreadMessages;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getLastSeenTimestamp() {
        return this.lastSeenTimestamp;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsPublished() {
        return this.isPublished;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMarketplaceLocale() {
        return this.marketplaceLocale;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsLockedByOtherParticipant() {
        return this.isLockedByOtherParticipant;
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
    public final String getSubstopKey() {
        return this.substopKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomerName() {
        return this.customerName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustomerAddress() {
        return this.customerAddress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPreviewMessageText() {
        return this.previewMessageText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getMessageTimestamp() {
        return this.messageTimestamp;
    }

    public final Conversation copy(String chatId, String title, ChatType type, String transporterSessionId, String substopKey, String customerName, String customerAddress, String previewMessageText, long messageTimestamp, long expiryTime, long extendTime, boolean hasUnreadMessages, long lastSeenTimestamp, String sessionId, boolean isPublished, String reasonCode, String marketplaceLocale, boolean isLockedByOtherParticipant) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        Intrinsics.checkNotNullParameter(marketplaceLocale, "marketplaceLocale");
        return new Conversation(chatId, title, type, transporterSessionId, substopKey, customerName, customerAddress, previewMessageText, messageTimestamp, expiryTime, extendTime, hasUnreadMessages, lastSeenTimestamp, sessionId, isPublished, reasonCode, marketplaceLocale, isLockedByOtherParticipant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conversation)) {
            return false;
        }
        Conversation conversation = (Conversation) other;
        return Intrinsics.areEqual(this.chatId, conversation.chatId) && Intrinsics.areEqual(this.title, conversation.title) && this.type == conversation.type && Intrinsics.areEqual(this.transporterSessionId, conversation.transporterSessionId) && Intrinsics.areEqual(this.substopKey, conversation.substopKey) && Intrinsics.areEqual(this.customerName, conversation.customerName) && Intrinsics.areEqual(this.customerAddress, conversation.customerAddress) && Intrinsics.areEqual(this.previewMessageText, conversation.previewMessageText) && this.messageTimestamp == conversation.messageTimestamp && this.expiryTime == conversation.expiryTime && this.extendTime == conversation.extendTime && this.hasUnreadMessages == conversation.hasUnreadMessages && this.lastSeenTimestamp == conversation.lastSeenTimestamp && Intrinsics.areEqual(this.sessionId, conversation.sessionId) && this.isPublished == conversation.isPublished && Intrinsics.areEqual(this.reasonCode, conversation.reasonCode) && Intrinsics.areEqual(this.marketplaceLocale, conversation.marketplaceLocale) && this.isLockedByOtherParticipant == conversation.isLockedByOtherParticipant;
    }

    public final String getChatId() {
        return this.chatId;
    }

    public final String getCustomerAddress() {
        return this.customerAddress;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final long getExpiryTime() {
        return this.expiryTime;
    }

    public final long getExtendTime() {
        return this.extendTime;
    }

    public final boolean getHasUnreadMessages() {
        return this.hasUnreadMessages;
    }

    public final long getLastSeenTimestamp() {
        return this.lastSeenTimestamp;
    }

    public final String getMarketplaceLocale() {
        return this.marketplaceLocale;
    }

    public final long getMessageTimestamp() {
        return this.messageTimestamp;
    }

    public final String getPreviewMessageText() {
        return this.previewMessageText;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSubstopKey() {
        return this.substopKey;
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
        String str2 = this.substopKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.customerName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customerAddress;
        int iM = F$$ExternalSyntheticOutline1.m(J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.previewMessageText), 31, this.messageTimestamp), 31, this.expiryTime), 31, this.extendTime), 31, this.hasUnreadMessages), 31, this.lastSeenTimestamp);
        String str5 = this.sessionId;
        int iM2 = J$$ExternalSyntheticOutline0.m((iM + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isPublished);
        String str6 = this.reasonCode;
        return Boolean.hashCode(this.isLockedByOtherParticipant) + c$$ExternalSyntheticOutline0.m((iM2 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.marketplaceLocale);
    }

    public final boolean isLockedByOtherParticipant() {
        return this.isLockedByOtherParticipant;
    }

    public final boolean isPublished() {
        return this.isPublished;
    }

    public final void setLastSeenTimestamp(long j2) {
        this.lastSeenTimestamp = j2;
    }

    public String toString() {
        String str = this.chatId;
        String str2 = this.title;
        ChatType chatType = this.type;
        String str3 = this.transporterSessionId;
        String str4 = this.substopKey;
        String str5 = this.customerName;
        String str6 = this.customerAddress;
        String str7 = this.previewMessageText;
        long j2 = this.messageTimestamp;
        long j3 = this.expiryTime;
        long j4 = this.extendTime;
        boolean z2 = this.hasUnreadMessages;
        long j5 = this.lastSeenTimestamp;
        String str8 = this.sessionId;
        boolean z3 = this.isPublished;
        String str9 = this.reasonCode;
        String str10 = this.marketplaceLocale;
        boolean z4 = this.isLockedByOtherParticipant;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Conversation(chatId=", str, ", title=", str2, ", type=");
        sbM.append(chatType);
        sbM.append(", transporterSessionId=");
        sbM.append(str3);
        sbM.append(", substopKey=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", customerName=", str5, ", customerAddress=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str6, ", previewMessageText=", str7, ", messageTimestamp=");
        sbM.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", expiryTime=", ", extendTime=", sbM);
        sbM.append(j4);
        sbM.append(", hasUnreadMessages=");
        sbM.append(z2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j5, ", lastSeenTimestamp=", ", sessionId=", sbM);
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str8, ", isPublished=", ", reasonCode=", sbM, z3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str9, ", marketplaceLocale=", str10, ", isLockedByOtherParticipant=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
