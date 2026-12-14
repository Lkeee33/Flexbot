package com.amazon.rabbit.android.communication.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.communication.data.TwoWayConversationDatabase;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/communication/model/PreChatInfo;", "", "substopKey", "", EzeAPIConstants.KEY_CUSTOMER_NAME, "customerAddress", "previewMessageText", TwoWayConversationDatabase.COLUMN_MESSAGE_TIMESTAMP, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getSubstopKey", "()Ljava/lang/String;", "getCustomerName", "getCustomerAddress", "getPreviewMessageText", "getMessageTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreChatInfo {
    private final String customerAddress;
    private final String customerName;
    private final long messageTimestamp;
    private final String previewMessageText;
    private final String substopKey;

    public PreChatInfo(String substopKey, String customerName, String customerAddress, String previewMessageText, long j2) {
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(customerName, "customerName");
        Intrinsics.checkNotNullParameter(customerAddress, "customerAddress");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        this.substopKey = substopKey;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.previewMessageText = previewMessageText;
        this.messageTimestamp = j2;
    }

    public static /* synthetic */ PreChatInfo copy$default(PreChatInfo preChatInfo, String str, String str2, String str3, String str4, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preChatInfo.substopKey;
        }
        if ((i2 & 2) != 0) {
            str2 = preChatInfo.customerName;
        }
        if ((i2 & 4) != 0) {
            str3 = preChatInfo.customerAddress;
        }
        if ((i2 & 8) != 0) {
            str4 = preChatInfo.previewMessageText;
        }
        if ((i2 & 16) != 0) {
            j2 = preChatInfo.messageTimestamp;
        }
        long j3 = j2;
        return preChatInfo.copy(str, str2, str3, str4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerName() {
        return this.customerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomerAddress() {
        return this.customerAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPreviewMessageText() {
        return this.previewMessageText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMessageTimestamp() {
        return this.messageTimestamp;
    }

    public final PreChatInfo copy(String substopKey, String customerName, String customerAddress, String previewMessageText, long messageTimestamp) {
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(customerName, "customerName");
        Intrinsics.checkNotNullParameter(customerAddress, "customerAddress");
        Intrinsics.checkNotNullParameter(previewMessageText, "previewMessageText");
        return new PreChatInfo(substopKey, customerName, customerAddress, previewMessageText, messageTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreChatInfo)) {
            return false;
        }
        PreChatInfo preChatInfo = (PreChatInfo) other;
        return Intrinsics.areEqual(this.substopKey, preChatInfo.substopKey) && Intrinsics.areEqual(this.customerName, preChatInfo.customerName) && Intrinsics.areEqual(this.customerAddress, preChatInfo.customerAddress) && Intrinsics.areEqual(this.previewMessageText, preChatInfo.previewMessageText) && this.messageTimestamp == preChatInfo.messageTimestamp;
    }

    public final String getCustomerAddress() {
        return this.customerAddress;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final long getMessageTimestamp() {
        return this.messageTimestamp;
    }

    public final String getPreviewMessageText() {
        return this.previewMessageText;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public int hashCode() {
        return Long.hashCode(this.messageTimestamp) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.substopKey.hashCode() * 31, 31, this.customerName), 31, this.customerAddress), 31, this.previewMessageText);
    }

    public String toString() {
        String str = this.substopKey;
        String str2 = this.customerName;
        String str3 = this.customerAddress;
        String str4 = this.previewMessageText;
        long j2 = this.messageTimestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PreChatInfo(substopKey=", str, ", customerName=", str2, ", customerAddress=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", previewMessageText=", str4, ", messageTimestamp=");
        return PendingValue$$ExternalSyntheticOutline0.m(j2, CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
