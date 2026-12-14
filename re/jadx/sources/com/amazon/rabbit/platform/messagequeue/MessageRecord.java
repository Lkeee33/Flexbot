package com.amazon.rabbit.platform.messagequeue;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003Jm\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\bHÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010 \"\u0004\b#\u0010$R\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010$¨\u00067"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/MessageRecord;", "", "topic", "", "state", "data", "", ExtendedNewsfeedRow.PRIORITY, "", "attemptCount", "maxAttemptCount", "expirationTimestamp", "", "createdTimestamp", "updatedTimestamp", "eligibilityTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;[BIIIJJJJ)V", "getTopic", "()Ljava/lang/String;", "getState", "setState", "(Ljava/lang/String;)V", "getData", "()[B", "getPriority", "()I", "getAttemptCount", "setAttemptCount", "(I)V", "getMaxAttemptCount", "getExpirationTimestamp", "()J", "getCreatedTimestamp", "getUpdatedTimestamp", "setUpdatedTimestamp", "(J)V", "getEligibilityTimestamp", "setEligibilityTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageRecord {
    private int attemptCount;
    private final long createdTimestamp;
    private final byte[] data;
    private long eligibilityTimestamp;
    private final long expirationTimestamp;
    private final int maxAttemptCount;
    private final int priority;
    private String state;
    private final String topic;
    private long updatedTimestamp;

    public MessageRecord(String topic, String state, byte[] data, int i2, int i3, int i4, long j2, long j3, long j4, long j5) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        this.topic = topic;
        this.state = state;
        this.data = data;
        this.priority = i2;
        this.attemptCount = i3;
        this.maxAttemptCount = i4;
        this.expirationTimestamp = j2;
        this.createdTimestamp = j3;
        this.updatedTimestamp = j4;
        this.eligibilityTimestamp = j5;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getEligibilityTimestamp() {
        return this.eligibilityTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAttemptCount() {
        return this.attemptCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxAttemptCount() {
        return this.maxAttemptCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public final MessageRecord copy(String topic, String state, byte[] data, int priority, int attemptCount, int maxAttemptCount, long expirationTimestamp, long createdTimestamp, long updatedTimestamp, long eligibilityTimestamp) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        return new MessageRecord(topic, state, data, priority, attemptCount, maxAttemptCount, expirationTimestamp, createdTimestamp, updatedTimestamp, eligibilityTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageRecord)) {
            return false;
        }
        MessageRecord messageRecord = (MessageRecord) other;
        return Intrinsics.areEqual(this.topic, messageRecord.topic) && Intrinsics.areEqual(this.state, messageRecord.state) && Intrinsics.areEqual(this.data, messageRecord.data) && this.priority == messageRecord.priority && this.attemptCount == messageRecord.attemptCount && this.maxAttemptCount == messageRecord.maxAttemptCount && this.expirationTimestamp == messageRecord.expirationTimestamp && this.createdTimestamp == messageRecord.createdTimestamp && this.updatedTimestamp == messageRecord.updatedTimestamp && this.eligibilityTimestamp == messageRecord.eligibilityTimestamp;
    }

    public final int getAttemptCount() {
        return this.attemptCount;
    }

    public final long getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final long getEligibilityTimestamp() {
        return this.eligibilityTimestamp;
    }

    public final long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    public final int getMaxAttemptCount() {
        return this.maxAttemptCount;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getState() {
        return this.state;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final long getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.eligibilityTimestamp) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.maxAttemptCount, F$$ExternalSyntheticOutline0.m(this.attemptCount, F$$ExternalSyntheticOutline0.m(this.priority, FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m(c$$ExternalSyntheticOutline0.m(this.topic.hashCode() * 31, 31, this.state), 31, this.data), 31), 31), 31), 31, this.expirationTimestamp), 31, this.createdTimestamp), 31, this.updatedTimestamp);
    }

    public final void setAttemptCount(int i2) {
        this.attemptCount = i2;
    }

    public final void setEligibilityTimestamp(long j2) {
        this.eligibilityTimestamp = j2;
    }

    public final void setState(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }

    public final void setUpdatedTimestamp(long j2) {
        this.updatedTimestamp = j2;
    }

    public String toString() {
        String str = this.topic;
        String str2 = this.state;
        String string = Arrays.toString(this.data);
        int i2 = this.priority;
        int i3 = this.attemptCount;
        int i4 = this.maxAttemptCount;
        long j2 = this.expirationTimestamp;
        long j3 = this.createdTimestamp;
        long j4 = this.updatedTimestamp;
        long j5 = this.eligibilityTimestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MessageRecord(topic=", str, ", state=", str2, ", data=");
        F$$ExternalSyntheticOutline3.m(i2, string, ", priority=", ", attemptCount=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", maxAttemptCount=", ", expirationTimestamp=", sbM);
        sbM.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", createdTimestamp=", ", updatedTimestamp=", sbM);
        sbM.append(j4);
        return F$$ExternalSyntheticOutline2.m(j5, ", eligibilityTimestamp=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
