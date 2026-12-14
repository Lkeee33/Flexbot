package com.amazon.rabbit.android.data.device.model;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001+B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u007f\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/android/data/device/model/PushMessage;", "", "messageType", "", "category", "configValues", "notificationReqTimeStamp", "notificationHandoffTimeStamp", "notificationId", "notification", "vibratePatterns", "callbackUrl", "messageSpecificContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageType", "()Ljava/lang/String;", "getCategory", "getConfigValues", "getNotificationReqTimeStamp", "getNotificationHandoffTimeStamp", "getNotificationId", "getNotification", "getVibratePatterns", "getCallbackUrl", "getMessageSpecificContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "PushMessageBuilder", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PushMessage {
    public static final int $stable = 0;
    private final String callbackUrl;
    private final String category;
    private final String configValues;
    private final String messageSpecificContent;
    private final String messageType;
    private final String notification;
    private final String notificationHandoffTimeStamp;
    private final String notificationId;
    private final String notificationReqTimeStamp;
    private final String vibratePatterns;

    /* JADX INFO: compiled from: PushMessage.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0003J\u0006\u0010#\u001a\u00020$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\u0005R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\u0005R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0005R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\u0005R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\u0005R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u0005R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\u0005R\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\u0005¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/data/device/model/PushMessage$PushMessageBuilder;", "", "messageType", "", "<init>", "(Ljava/lang/String;)V", "getMessageType", "()Ljava/lang/String;", "category", "getCategory", "setCategory", "configValues", "getConfigValues", "setConfigValues", "notificationReqTimeStamp", "getNotificationReqTimeStamp", "setNotificationReqTimeStamp", "notificationHandoffTimeStamp", "getNotificationHandoffTimeStamp", "setNotificationHandoffTimeStamp", "notificationId", "getNotificationId", "setNotificationId", "notification", "getNotification", "setNotification", "vibratePatterns", "getVibratePatterns", "setVibratePatterns", "callbackUrl", "getCallbackUrl", "setCallbackUrl", "messageSpecificContent", "getMessageSpecificContent", "setMessageSpecificContent", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/data/device/model/PushMessage;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PushMessageBuilder {
        public static final int $stable = 8;
        private String callbackUrl;
        private String category;
        private String configValues;
        private String messageSpecificContent;
        private final String messageType;
        private String notification;
        private String notificationHandoffTimeStamp;
        private String notificationId;
        private String notificationReqTimeStamp;
        private String vibratePatterns;

        public PushMessageBuilder(String messageType) {
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            this.messageType = messageType;
        }

        public final PushMessage build() {
            return new PushMessage(this.messageType, this.category, this.configValues, this.notificationReqTimeStamp, this.notificationHandoffTimeStamp, this.notificationId, this.notification, this.vibratePatterns, this.callbackUrl, this.messageSpecificContent);
        }

        public final PushMessageBuilder callbackUrl(String callbackUrl) {
            this.callbackUrl = callbackUrl;
            return this;
        }

        public final PushMessageBuilder category(String category) {
            this.category = category;
            return this;
        }

        public final PushMessageBuilder configValues(String configValues) {
            this.configValues = configValues;
            return this;
        }

        public final String getCallbackUrl() {
            return this.callbackUrl;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getConfigValues() {
            return this.configValues;
        }

        public final String getMessageSpecificContent() {
            return this.messageSpecificContent;
        }

        public final String getMessageType() {
            return this.messageType;
        }

        public final String getNotification() {
            return this.notification;
        }

        public final String getNotificationHandoffTimeStamp() {
            return this.notificationHandoffTimeStamp;
        }

        public final String getNotificationId() {
            return this.notificationId;
        }

        public final String getNotificationReqTimeStamp() {
            return this.notificationReqTimeStamp;
        }

        public final String getVibratePatterns() {
            return this.vibratePatterns;
        }

        public final PushMessageBuilder messageSpecificContent(String messageSpecificContent) {
            this.messageSpecificContent = messageSpecificContent;
            return this;
        }

        public final PushMessageBuilder notification(String notification) {
            this.notification = notification;
            return this;
        }

        public final PushMessageBuilder notificationHandoffTimeStamp(String notificationHandoffTimeStamp) {
            this.notificationHandoffTimeStamp = notificationHandoffTimeStamp;
            return this;
        }

        public final PushMessageBuilder notificationId(String notificationId) {
            this.notificationId = notificationId;
            return this;
        }

        public final PushMessageBuilder notificationReqTimeStamp(String notificationReqTimeStamp) {
            this.notificationReqTimeStamp = notificationReqTimeStamp;
            return this;
        }

        public final void setCallbackUrl(String str) {
            this.callbackUrl = str;
        }

        public final void setCategory(String str) {
            this.category = str;
        }

        public final void setConfigValues(String str) {
            this.configValues = str;
        }

        public final void setMessageSpecificContent(String str) {
            this.messageSpecificContent = str;
        }

        public final void setNotification(String str) {
            this.notification = str;
        }

        public final void setNotificationHandoffTimeStamp(String str) {
            this.notificationHandoffTimeStamp = str;
        }

        public final void setNotificationId(String str) {
            this.notificationId = str;
        }

        public final void setNotificationReqTimeStamp(String str) {
            this.notificationReqTimeStamp = str;
        }

        public final void setVibratePatterns(String str) {
            this.vibratePatterns = str;
        }

        public final PushMessageBuilder vibratePatterns(String vibratePatterns) {
            this.vibratePatterns = vibratePatterns;
            return this;
        }
    }

    public PushMessage(String messageType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        this.messageType = messageType;
        this.category = str;
        this.configValues = str2;
        this.notificationReqTimeStamp = str3;
        this.notificationHandoffTimeStamp = str4;
        this.notificationId = str5;
        this.notification = str6;
        this.vibratePatterns = str7;
        this.callbackUrl = str8;
        this.messageSpecificContent = str9;
    }

    public /* synthetic */ PushMessage(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : str10);
    }

    public static /* synthetic */ PushMessage copy$default(PushMessage pushMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pushMessage.messageType;
        }
        if ((i2 & 2) != 0) {
            str2 = pushMessage.category;
        }
        if ((i2 & 4) != 0) {
            str3 = pushMessage.configValues;
        }
        if ((i2 & 8) != 0) {
            str4 = pushMessage.notificationReqTimeStamp;
        }
        if ((i2 & 16) != 0) {
            str5 = pushMessage.notificationHandoffTimeStamp;
        }
        if ((i2 & 32) != 0) {
            str6 = pushMessage.notificationId;
        }
        if ((i2 & 64) != 0) {
            str7 = pushMessage.notification;
        }
        if ((i2 & 128) != 0) {
            str8 = pushMessage.vibratePatterns;
        }
        if ((i2 & 256) != 0) {
            str9 = pushMessage.callbackUrl;
        }
        if ((i2 & 512) != 0) {
            str10 = pushMessage.messageSpecificContent;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return pushMessage.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMessageSpecificContent() {
        return this.messageSpecificContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfigValues() {
        return this.configValues;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNotificationReqTimeStamp() {
        return this.notificationReqTimeStamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNotificationHandoffTimeStamp() {
        return this.notificationHandoffTimeStamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNotificationId() {
        return this.notificationId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNotification() {
        return this.notification;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVibratePatterns() {
        return this.vibratePatterns;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final PushMessage copy(String messageType, String category, String configValues, String notificationReqTimeStamp, String notificationHandoffTimeStamp, String notificationId, String notification, String vibratePatterns, String callbackUrl, String messageSpecificContent) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        return new PushMessage(messageType, category, configValues, notificationReqTimeStamp, notificationHandoffTimeStamp, notificationId, notification, vibratePatterns, callbackUrl, messageSpecificContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushMessage)) {
            return false;
        }
        PushMessage pushMessage = (PushMessage) other;
        return Intrinsics.areEqual(this.messageType, pushMessage.messageType) && Intrinsics.areEqual(this.category, pushMessage.category) && Intrinsics.areEqual(this.configValues, pushMessage.configValues) && Intrinsics.areEqual(this.notificationReqTimeStamp, pushMessage.notificationReqTimeStamp) && Intrinsics.areEqual(this.notificationHandoffTimeStamp, pushMessage.notificationHandoffTimeStamp) && Intrinsics.areEqual(this.notificationId, pushMessage.notificationId) && Intrinsics.areEqual(this.notification, pushMessage.notification) && Intrinsics.areEqual(this.vibratePatterns, pushMessage.vibratePatterns) && Intrinsics.areEqual(this.callbackUrl, pushMessage.callbackUrl) && Intrinsics.areEqual(this.messageSpecificContent, pushMessage.messageSpecificContent);
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getConfigValues() {
        return this.configValues;
    }

    public final String getMessageSpecificContent() {
        return this.messageSpecificContent;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final String getNotification() {
        return this.notification;
    }

    public final String getNotificationHandoffTimeStamp() {
        return this.notificationHandoffTimeStamp;
    }

    public final String getNotificationId() {
        return this.notificationId;
    }

    public final String getNotificationReqTimeStamp() {
        return this.notificationReqTimeStamp;
    }

    public final String getVibratePatterns() {
        return this.vibratePatterns;
    }

    public int hashCode() {
        int iHashCode = this.messageType.hashCode() * 31;
        String str = this.category;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.configValues;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.notificationReqTimeStamp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.notificationHandoffTimeStamp;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.notificationId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.notification;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.vibratePatterns;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.callbackUrl;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.messageSpecificContent;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        String str = this.messageType;
        String str2 = this.category;
        String str3 = this.configValues;
        String str4 = this.notificationReqTimeStamp;
        String str5 = this.notificationHandoffTimeStamp;
        String str6 = this.notificationId;
        String str7 = this.notification;
        String str8 = this.vibratePatterns;
        String str9 = this.callbackUrl;
        String str10 = this.messageSpecificContent;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PushMessage(messageType=", str, ", category=", str2, ", configValues=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", notificationReqTimeStamp=", str4, ", notificationHandoffTimeStamp=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", notificationId=", str6, ", notification=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", vibratePatterns=", str8, ", callbackUrl=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str9, ", messageSpecificContent=", str10, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
