package com.amazon.rabbit.chat.bric;

import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/chat/bric/ChatMessage;", "", "message", "", "isUser", "", "isSystem", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "feedbackState", "Lcom/amazon/rabbit/chat/bric/FeedbackState;", "<init>", "(Ljava/lang/String;ZZJLcom/amazon/rabbit/chat/bric/FeedbackState;)V", "getMessage", "()Ljava/lang/String;", "()Z", "getTimestamp", "()J", "getFeedbackState", "()Lcom/amazon/rabbit/chat/bric/FeedbackState;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "RouteExplainability-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChatMessage {
    private final FeedbackState feedbackState;
    private final boolean isSystem;
    private final boolean isUser;
    private final String message;
    private final long timestamp;

    public ChatMessage(String message, boolean z2, boolean z3, long j2, FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        this.message = message;
        this.isUser = z2;
        this.isSystem = z3;
        this.timestamp = j2;
        this.feedbackState = feedbackState;
    }

    public /* synthetic */ ChatMessage(String str, boolean z2, boolean z3, long j2, FeedbackState feedbackState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? System.currentTimeMillis() : j2, (i2 & 16) != 0 ? FeedbackState.NONE : feedbackState);
    }

    public static /* synthetic */ ChatMessage copy$default(ChatMessage chatMessage, String str, boolean z2, boolean z3, long j2, FeedbackState feedbackState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = chatMessage.message;
        }
        if ((i2 & 2) != 0) {
            z2 = chatMessage.isUser;
        }
        if ((i2 & 4) != 0) {
            z3 = chatMessage.isSystem;
        }
        if ((i2 & 8) != 0) {
            j2 = chatMessage.timestamp;
        }
        if ((i2 & 16) != 0) {
            feedbackState = chatMessage.feedbackState;
        }
        FeedbackState feedbackState2 = feedbackState;
        boolean z4 = z3;
        return chatMessage.copy(str, z2, z4, j2, feedbackState2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsUser() {
        return this.isUser;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSystem() {
        return this.isSystem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FeedbackState getFeedbackState() {
        return this.feedbackState;
    }

    public final ChatMessage copy(String message, boolean isUser, boolean isSystem, long timestamp, FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        return new ChatMessage(message, isUser, isSystem, timestamp, feedbackState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) other;
        return Intrinsics.areEqual(this.message, chatMessage.message) && this.isUser == chatMessage.isUser && this.isSystem == chatMessage.isSystem && this.timestamp == chatMessage.timestamp && this.feedbackState == chatMessage.feedbackState;
    }

    public final FeedbackState getFeedbackState() {
        return this.feedbackState;
    }

    public final String getMessage() {
        return this.message;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.feedbackState.hashCode() + F$$ExternalSyntheticOutline1.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.message.hashCode() * 31, 31, this.isUser), 31, this.isSystem), 31, this.timestamp);
    }

    public final boolean isSystem() {
        return this.isSystem;
    }

    public final boolean isUser() {
        return this.isUser;
    }

    public String toString() {
        String str = this.message;
        boolean z2 = this.isUser;
        boolean z3 = this.isSystem;
        long j2 = this.timestamp;
        FeedbackState feedbackState = this.feedbackState;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("ChatMessage(message=", str, ", isUser=", ", isSystem=", z2);
        sbM.append(z3);
        sbM.append(", timestamp=");
        sbM.append(j2);
        sbM.append(", feedbackState=");
        sbM.append(feedbackState);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
