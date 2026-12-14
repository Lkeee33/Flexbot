package com.amazon.flextelephonyauditing.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.beans.ConstructorProperties;

/* JADX INFO: loaded from: classes24.dex */
public class CallHistoryRecord {
    private final int callDurationInSeconds;
    private final long callStartTimestamp;
    private final CallStatus callStatus;
    private final CallerCalleeType callerType;
    private final int ringDurationInSeconds;
    private final CallerCalleeType terminatingParty;

    public static class CallHistoryRecordBuilder {
        private int callDurationInSeconds;
        private long callStartTimestamp;
        private CallStatus callStatus;
        private CallerCalleeType callerType;
        private int ringDurationInSeconds;
        private CallerCalleeType terminatingParty;

        public CallHistoryRecord build() {
            return new CallHistoryRecord(this.callStatus, this.callStartTimestamp, this.ringDurationInSeconds, this.callDurationInSeconds, this.callerType, this.terminatingParty);
        }

        public CallHistoryRecordBuilder callDurationInSeconds(int i2) {
            this.callDurationInSeconds = i2;
            return this;
        }

        public CallHistoryRecordBuilder callStartTimestamp(long j2) {
            this.callStartTimestamp = j2;
            return this;
        }

        public CallHistoryRecordBuilder callStatus(CallStatus callStatus) {
            this.callStatus = callStatus;
            return this;
        }

        public CallHistoryRecordBuilder callerType(CallerCalleeType callerCalleeType) {
            this.callerType = callerCalleeType;
            return this;
        }

        public CallHistoryRecordBuilder ringDurationInSeconds(int i2) {
            this.ringDurationInSeconds = i2;
            return this;
        }

        public CallHistoryRecordBuilder terminatingParty(CallerCalleeType callerCalleeType) {
            this.terminatingParty = callerCalleeType;
            return this;
        }

        public String toString() {
            return "CallHistoryRecord.CallHistoryRecordBuilder(callStatus=" + this.callStatus + ", callStartTimestamp=" + this.callStartTimestamp + ", ringDurationInSeconds=" + this.ringDurationInSeconds + ", callDurationInSeconds=" + this.callDurationInSeconds + ", callerType=" + this.callerType + ", terminatingParty=" + this.terminatingParty + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @ConstructorProperties({"callStatus", "callStartTimestamp", "ringDurationInSeconds", "callDurationInSeconds", "callerType", "terminatingParty"})
    public CallHistoryRecord(CallStatus callStatus, long j2, int i2, int i3, CallerCalleeType callerCalleeType, CallerCalleeType callerCalleeType2) {
        this.callStatus = callStatus;
        this.callStartTimestamp = j2;
        this.ringDurationInSeconds = i2;
        this.callDurationInSeconds = i3;
        this.callerType = callerCalleeType;
        this.terminatingParty = callerCalleeType2;
    }

    public static CallHistoryRecordBuilder builder() {
        return new CallHistoryRecordBuilder();
    }

    public int getCallDurationInSeconds() {
        return this.callDurationInSeconds;
    }

    public long getCallStartTimestamp() {
        return this.callStartTimestamp;
    }

    public CallStatus getCallStatus() {
        return this.callStatus;
    }

    public CallerCalleeType getCallerType() {
        return this.callerType;
    }

    public int getRingDurationInSeconds() {
        return this.ringDurationInSeconds;
    }

    public CallerCalleeType getTerminatingParty() {
        return this.terminatingParty;
    }
}
