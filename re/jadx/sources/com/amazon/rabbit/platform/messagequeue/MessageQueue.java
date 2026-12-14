package com.amazon.rabbit.platform.messagequeue;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.geospatial.offline.OfflineService;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.google.gson.JsonObject;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageQueue.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\f\bf\u0018\u00002\u00020\u0001:\u0002\u001e\u001fJ\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0016\u001a\u00020\n2\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011H¦@¢\u0006\u0004\b\u0016\u0010\u0017J@\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011H¦@¢\u0006\u0004\b\u0019\u0010\u001aJT\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00132\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011H¦@¢\u0006\u0004\b\u0019\u0010\u001d¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/MessageQueue;", "Ljava/io/Closeable;", "", MessageBusConstant.MESSAGE_ID, "Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$MessageState;", "getStateOrNull", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pendingCountOrNull", "()Ljava/lang/Integer;", "", "closeForClear", "()V", "Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$Message;", "message", "enqueue", "(Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "processor", "dequeueAll", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "topic", "dequeue", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "count", "nonBlocking", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", MadsConstants.JSON_MESSAGE, "MessageState", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageQueue extends Closeable {

    /* JADX INFO: compiled from: MessageQueue.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void closeForClear(MessageQueue messageQueue) throws IOException {
            MessageQueue.super.closeForClear();
        }

        @Deprecated
        public static Integer pendingCountOrNull(MessageQueue messageQueue) {
            return MessageQueue.super.pendingCountOrNull();
        }
    }

    /* JADX INFO: compiled from: MessageQueue.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010+\u001a\u00020\u0011J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010(J\u0096\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u00109J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010>\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010)\u001a\u0004\b*\u0010(¨\u0006?"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$Message;", "", "payload", "", "topic", "", ExtendedNewsfeedRow.PRIORITY, "", "expiration", "Ljava/util/Date;", "maxAttempts", "created", OfflineService.RESULT_ACTION_REGION_UPDATED, MessageBusConstant.ATTRIBUTES, "Lcom/google/gson/JsonObject;", MessageBusConstant.MESSAGE_ID, MessageBusConstant.PUBLISH_TIMESTAMP, "", "attemptCount", "queueSize", "<init>", "([BLjava/lang/String;ILjava/util/Date;ILjava/util/Date;Ljava/util/Date;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPayload", "()[B", "getTopic", "()Ljava/lang/String;", "getPriority", "()I", "getExpiration", "()Ljava/util/Date;", "getMaxAttempts", "getCreated", "getUpdated", "getAttributes", "()Lcom/google/gson/JsonObject;", "getMessageId", "getPublishTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAttemptCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQueueSize", "duration", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "([BLjava/lang/String;ILjava/util/Date;ILjava/util/Date;Ljava/util/Date;Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$Message;", "equals", "", "other", "hashCode", "toString", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Message {
        private final Integer attemptCount;
        private final JsonObject attributes;
        private final Date created;
        private final Date expiration;
        private final int maxAttempts;
        private final String messageId;
        private final byte[] payload;
        private final int priority;
        private final Long publishTimestamp;
        private final Integer queueSize;
        private final String topic;
        private final Date updated;

        public Message(byte[] payload, String topic, int i2, Date date, int i3, Date date2, Date date3, JsonObject jsonObject, String str, Long l2, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.payload = payload;
            this.topic = topic;
            this.priority = i2;
            this.expiration = date;
            this.maxAttempts = i3;
            this.created = date2;
            this.updated = date3;
            this.attributes = jsonObject;
            this.messageId = str;
            this.publishTimestamp = l2;
            this.attemptCount = num;
            this.queueSize = num2;
        }

        public /* synthetic */ Message(byte[] bArr, String str, int i2, Date date, int i3, Date date2, Date date3, JsonObject jsonObject, String str2, Long l2, Integer num, Integer num2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, str, i2, (i4 & 8) != 0 ? null : date, (i4 & 16) != 0 ? 3 : i3, (i4 & 32) != 0 ? null : date2, (i4 & 64) != 0 ? null : date3, (i4 & 128) != 0 ? null : jsonObject, (i4 & 256) != 0 ? null : str2, (i4 & 512) != 0 ? null : l2, (i4 & 1024) != 0 ? null : num, (i4 & 2048) != 0 ? null : num2);
        }

        public static /* synthetic */ Message copy$default(Message message, byte[] bArr, String str, int i2, Date date, int i3, Date date2, Date date3, JsonObject jsonObject, String str2, Long l2, Integer num, Integer num2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                bArr = message.payload;
            }
            if ((i4 & 2) != 0) {
                str = message.topic;
            }
            if ((i4 & 4) != 0) {
                i2 = message.priority;
            }
            if ((i4 & 8) != 0) {
                date = message.expiration;
            }
            if ((i4 & 16) != 0) {
                i3 = message.maxAttempts;
            }
            if ((i4 & 32) != 0) {
                date2 = message.created;
            }
            if ((i4 & 64) != 0) {
                date3 = message.updated;
            }
            if ((i4 & 128) != 0) {
                jsonObject = message.attributes;
            }
            if ((i4 & 256) != 0) {
                str2 = message.messageId;
            }
            if ((i4 & 512) != 0) {
                l2 = message.publishTimestamp;
            }
            if ((i4 & 1024) != 0) {
                num = message.attemptCount;
            }
            if ((i4 & 2048) != 0) {
                num2 = message.queueSize;
            }
            Integer num3 = num;
            Integer num4 = num2;
            String str3 = str2;
            Long l3 = l2;
            Date date4 = date3;
            JsonObject jsonObject2 = jsonObject;
            int i5 = i3;
            Date date5 = date2;
            return message.copy(bArr, str, i2, date, i5, date5, date4, jsonObject2, str3, l3, num3, num4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getPayload() {
            return this.payload;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final Long getPublishTimestamp() {
            return this.publishTimestamp;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getAttemptCount() {
            return this.attemptCount;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getQueueSize() {
            return this.queueSize;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTopic() {
            return this.topic;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPriority() {
            return this.priority;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Date getExpiration() {
            return this.expiration;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Date getCreated() {
            return this.created;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Date getUpdated() {
            return this.updated;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final JsonObject getAttributes() {
            return this.attributes;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        public final Message copy(byte[] payload, String topic, int priority, Date expiration, int maxAttempts, Date created, Date updated, JsonObject attributes, String messageId, Long publishTimestamp, Integer attemptCount, Integer queueSize) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new Message(payload, topic, priority, expiration, maxAttempts, created, updated, attributes, messageId, publishTimestamp, attemptCount, queueSize);
        }

        public final long duration() {
            Date date = this.updated;
            long time = date != null ? date.getTime() : 0L;
            Date date2 = this.created;
            return time - (date2 != null ? date2.getTime() : 0L);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.areEqual(this.payload, message.payload) && Intrinsics.areEqual(this.topic, message.topic) && this.priority == message.priority && Intrinsics.areEqual(this.expiration, message.expiration) && this.maxAttempts == message.maxAttempts && Intrinsics.areEqual(this.created, message.created) && Intrinsics.areEqual(this.updated, message.updated) && Intrinsics.areEqual(this.attributes, message.attributes) && Intrinsics.areEqual(this.messageId, message.messageId) && Intrinsics.areEqual(this.publishTimestamp, message.publishTimestamp) && Intrinsics.areEqual(this.attemptCount, message.attemptCount) && Intrinsics.areEqual(this.queueSize, message.queueSize);
        }

        public final Integer getAttemptCount() {
            return this.attemptCount;
        }

        public final JsonObject getAttributes() {
            return this.attributes;
        }

        public final Date getCreated() {
            return this.created;
        }

        public final Date getExpiration() {
            return this.expiration;
        }

        public final int getMaxAttempts() {
            return this.maxAttempts;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final byte[] getPayload() {
            return this.payload;
        }

        public final int getPriority() {
            return this.priority;
        }

        public final Long getPublishTimestamp() {
            return this.publishTimestamp;
        }

        public final Integer getQueueSize() {
            return this.queueSize;
        }

        public final String getTopic() {
            return this.topic;
        }

        public final Date getUpdated() {
            return this.updated;
        }

        public int hashCode() {
            int iM = F$$ExternalSyntheticOutline0.m(this.priority, c$$ExternalSyntheticOutline0.m(Arrays.hashCode(this.payload) * 31, 31, this.topic), 31);
            Date date = this.expiration;
            int iM2 = F$$ExternalSyntheticOutline0.m(this.maxAttempts, (iM + (date == null ? 0 : date.hashCode())) * 31, 31);
            Date date2 = this.created;
            int iHashCode = (iM2 + (date2 == null ? 0 : date2.hashCode())) * 31;
            Date date3 = this.updated;
            int iHashCode2 = (iHashCode + (date3 == null ? 0 : date3.hashCode())) * 31;
            JsonObject jsonObject = this.attributes;
            int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            String str = this.messageId;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Long l2 = this.publishTimestamp;
            int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Integer num = this.attemptCount;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.queueSize;
            return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            String string = Arrays.toString(this.payload);
            String str = this.topic;
            int i2 = this.priority;
            Date date = this.expiration;
            int i3 = this.maxAttempts;
            Date date2 = this.created;
            Date date3 = this.updated;
            JsonObject jsonObject = this.attributes;
            String str2 = this.messageId;
            Long l2 = this.publishTimestamp;
            Integer num = this.attemptCount;
            Integer num2 = this.queueSize;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Message(payload=", string, ", topic=", str, ", priority=");
            sbM.append(i2);
            sbM.append(", expiration=");
            sbM.append(date);
            sbM.append(", maxAttempts=");
            sbM.append(i3);
            sbM.append(", created=");
            sbM.append(date2);
            sbM.append(", updated=");
            sbM.append(date3);
            sbM.append(", attributes=");
            sbM.append(jsonObject);
            sbM.append(", messageId=");
            sbM.append(str2);
            sbM.append(", publishTimestamp=");
            sbM.append(l2);
            sbM.append(", attemptCount=");
            sbM.append(num);
            sbM.append(", queueSize=");
            sbM.append(num2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: MessageQueue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/MessageQueue$MessageState;", "", "<init>", "(Ljava/lang/String;I)V", "ENQUEUED", "DEQUEUED", "CONSUMED", "FAILED", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum MessageState {
        ENQUEUED,
        DEQUEUED,
        CONSUMED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MessageState> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ Object dequeue$default(MessageQueue messageQueue, String str, Integer num, Boolean bool, Function2 function2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dequeue");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return messageQueue.dequeue(str, num, bool, function2, continuation);
    }

    static /* synthetic */ Object dequeue$default(MessageQueue messageQueue, String str, Function2 function2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dequeue");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return messageQueue.dequeue(str, function2, continuation);
    }

    default void closeForClear() throws IOException {
        close();
    }

    Object dequeue(String str, Integer num, Boolean bool, Function2<? super Message, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Unit> continuation);

    Object dequeue(String str, Function2<? super Message, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Unit> continuation);

    Object dequeueAll(Function2<? super Message, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Unit> continuation);

    Object enqueue(Message message, Continuation<? super String> continuation);

    Object getStateOrNull(String str, Continuation<? super MessageState> continuation);

    default Integer pendingCountOrNull() {
        return null;
    }
}
