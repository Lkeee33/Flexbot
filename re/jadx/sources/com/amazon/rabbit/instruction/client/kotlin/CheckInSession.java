package com.amazon.rabbit.instruction.client.kotlin;

import a.J$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckInSession.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003#$%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$Builder;)V", "sessionStatus", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$SessionStatus;", "getSessionStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$SessionStatus;", "hasSucceededCheckIn", "", "getHasSucceededCheckIn", "()Z", "hasFailedCheckIn", "getHasFailedCheckIn", "isTooEarlyToCheckIn", "errorCode", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$ErrorCode;", "getErrorCode", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$ErrorCode;", "attemptReservationId", "", "getAttemptReservationId", "()Ljava/lang/String;", "checkList", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderCheck;", "getCheckList", "()Ljava/util/List;", "equals", "other", "", "hashCode", "", "SessionStatus", "ErrorCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInSession extends Content {
    private final String attemptReservationId;
    private final List<ProviderCheck> checkList;
    private final ErrorCode errorCode;
    private final boolean hasFailedCheckIn;
    private final boolean hasSucceededCheckIn;
    private final boolean isTooEarlyToCheckIn;
    private final SessionStatus sessionStatus;

    /* JADX INFO: compiled from: CheckInSession.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0011J\u0016\u0010-\u001a\u00020\u00002\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\u0015\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010/J\u0015\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010/J\u0015\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010/J\u0006\u00102\u001a\u000203R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010$\u001a\u0004\u0018\u00010\u001eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001e\u0010'\u001a\u0004\u0018\u00010\u001eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b(\u0010 \"\u0004\b)\u0010\"¨\u00064"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$Builder;", "", "<init>", "()V", "internalsessionStatus", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$SessionStatus;", "getInternalsessionStatus$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$SessionStatus;", "setInternalsessionStatus$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$SessionStatus;)V", "internalerrorCode", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$ErrorCode;", "getInternalerrorCode$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$ErrorCode;", "setInternalerrorCode$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$ErrorCode;)V", "internalattemptReservationId", "", "getInternalattemptReservationId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalattemptReservationId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalcheckList", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ProviderCheck;", "getInternalcheckList$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalcheckList$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalhasSucceededCheckIn", "", "getInternalhasSucceededCheckIn$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalhasSucceededCheckIn$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalhasFailedCheckIn", "getInternalhasFailedCheckIn$RabbitInstructionServiceClient_Kotlin_release", "setInternalhasFailedCheckIn$RabbitInstructionServiceClient_Kotlin_release", "internalisTooEarlyToCheckIn", "getInternalisTooEarlyToCheckIn$RabbitInstructionServiceClient_Kotlin_release", "setInternalisTooEarlyToCheckIn$RabbitInstructionServiceClient_Kotlin_release", "sessionStatus", "errorCode", "attemptReservationId", "checkList", "hasSucceededCheckIn", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$Builder;", "hasFailedCheckIn", "isTooEarlyToCheckIn", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalattemptReservationId;
        private List<? extends ProviderCheck> internalcheckList;
        private ErrorCode internalerrorCode;
        private Boolean internalhasFailedCheckIn;
        private Boolean internalhasSucceededCheckIn;
        private Boolean internalisTooEarlyToCheckIn;
        private SessionStatus internalsessionStatus;

        public final Builder attemptReservationId(String attemptReservationId) {
            this.internalattemptReservationId = attemptReservationId;
            return this;
        }

        public final CheckInSession build() {
            return new CheckInSession(this, null);
        }

        public final Builder checkList(List<? extends ProviderCheck> checkList) {
            this.internalcheckList = checkList;
            return this;
        }

        public final Builder errorCode(ErrorCode errorCode) {
            this.internalerrorCode = errorCode;
            return this;
        }

        /* JADX INFO: renamed from: getInternalattemptReservationId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalattemptReservationId() {
            return this.internalattemptReservationId;
        }

        public final List<ProviderCheck> getInternalcheckList$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalcheckList;
        }

        /* JADX INFO: renamed from: getInternalerrorCode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ErrorCode getInternalerrorCode() {
            return this.internalerrorCode;
        }

        /* JADX INFO: renamed from: getInternalhasFailedCheckIn$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalhasFailedCheckIn() {
            return this.internalhasFailedCheckIn;
        }

        /* JADX INFO: renamed from: getInternalhasSucceededCheckIn$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalhasSucceededCheckIn() {
            return this.internalhasSucceededCheckIn;
        }

        /* JADX INFO: renamed from: getInternalisTooEarlyToCheckIn$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisTooEarlyToCheckIn() {
            return this.internalisTooEarlyToCheckIn;
        }

        /* JADX INFO: renamed from: getInternalsessionStatus$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final SessionStatus getInternalsessionStatus() {
            return this.internalsessionStatus;
        }

        public final Builder hasFailedCheckIn(Boolean hasFailedCheckIn) {
            this.internalhasFailedCheckIn = hasFailedCheckIn;
            return this;
        }

        public final Builder hasSucceededCheckIn(Boolean hasSucceededCheckIn) {
            this.internalhasSucceededCheckIn = hasSucceededCheckIn;
            return this;
        }

        public final Builder isTooEarlyToCheckIn(Boolean isTooEarlyToCheckIn) {
            this.internalisTooEarlyToCheckIn = isTooEarlyToCheckIn;
            return this;
        }

        public final Builder sessionStatus(SessionStatus sessionStatus) {
            this.internalsessionStatus = sessionStatus;
            return this;
        }

        public final void setInternalattemptReservationId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalattemptReservationId = str;
        }

        public final void setInternalcheckList$RabbitInstructionServiceClient_Kotlin_release(List<? extends ProviderCheck> list) {
            this.internalcheckList = list;
        }

        public final void setInternalerrorCode$RabbitInstructionServiceClient_Kotlin_release(ErrorCode errorCode) {
            this.internalerrorCode = errorCode;
        }

        public final void setInternalhasFailedCheckIn$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalhasFailedCheckIn = bool;
        }

        public final void setInternalhasSucceededCheckIn$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalhasSucceededCheckIn = bool;
        }

        public final void setInternalisTooEarlyToCheckIn$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisTooEarlyToCheckIn = bool;
        }

        public final void setInternalsessionStatus$RabbitInstructionServiceClient_Kotlin_release(SessionStatus sessionStatus) {
            this.internalsessionStatus = sessionStatus;
        }
    }

    /* JADX INFO: compiled from: CheckInSession.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$ErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NO_SCHEDULE_FOUND", "DISCHARGED", "UNAUTHORIZED", "UNSUPPORTED_APP_VERSION", "UNKNOWN", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ErrorCode {
        NO_SCHEDULE_FOUND("NO_SCHEDULE_FOUND"),
        DISCHARGED("DISCHARGED"),
        UNAUTHORIZED("UNAUTHORIZED"),
        UNSUPPORTED_APP_VERSION("UNSUPPORTED_APP_VERSION"),
        UNKNOWN("UNKNOWN");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        ErrorCode(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<ErrorCode> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: CheckInSession.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInSession$SessionStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NOT_AVAILABLE", "TOO_EARLY", "SUCCESS", "ERROR", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SessionStatus {
        NOT_AVAILABLE("NOT_AVAILABLE"),
        TOO_EARLY("TOO_EARLY"),
        SUCCESS("SUCCESS"),
        ERROR("ERROR");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        SessionStatus(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<SessionStatus> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private CheckInSession(Builder builder) {
        SessionStatus internalsessionStatus = builder.getInternalsessionStatus();
        Intrinsics.checkNotNull(internalsessionStatus);
        this.sessionStatus = internalsessionStatus;
        Boolean internalhasSucceededCheckIn = builder.getInternalhasSucceededCheckIn();
        Intrinsics.checkNotNull(internalhasSucceededCheckIn);
        this.hasSucceededCheckIn = internalhasSucceededCheckIn.booleanValue();
        Boolean internalhasFailedCheckIn = builder.getInternalhasFailedCheckIn();
        Intrinsics.checkNotNull(internalhasFailedCheckIn);
        this.hasFailedCheckIn = internalhasFailedCheckIn.booleanValue();
        Boolean internalisTooEarlyToCheckIn = builder.getInternalisTooEarlyToCheckIn();
        Intrinsics.checkNotNull(internalisTooEarlyToCheckIn);
        this.isTooEarlyToCheckIn = internalisTooEarlyToCheckIn.booleanValue();
        this.errorCode = builder.getInternalerrorCode();
        this.attemptReservationId = builder.getInternalattemptReservationId();
        this.checkList = builder.getInternalcheckList$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ CheckInSession(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CheckInSession.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CheckInSession");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CheckInSession) other).hashCode()));
    }

    public final String getAttemptReservationId() {
        return this.attemptReservationId;
    }

    public final List<ProviderCheck> getCheckList() {
        return this.checkList;
    }

    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public final boolean getHasFailedCheckIn() {
        return this.hasFailedCheckIn;
    }

    public final boolean getHasSucceededCheckIn() {
        return this.hasSucceededCheckIn;
    }

    public final SessionStatus getSessionStatus() {
        return this.sessionStatus;
    }

    public int hashCode() {
        int iHashCode = this.sessionStatus.hashCode() * 31;
        ErrorCode errorCode = this.errorCode;
        int iHashCode2 = (iHashCode + (errorCode != null ? errorCode.hashCode() : 0)) * 31;
        String str = this.attemptReservationId;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        List<ProviderCheck> list = this.checkList;
        String string = list != null ? list.toString() : null;
        return Boolean.hashCode(this.isTooEarlyToCheckIn) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((iHashCode3 + (string != null ? string.hashCode() : 0)) * 31, 31, this.hasSucceededCheckIn), 31, this.hasFailedCheckIn);
    }

    /* JADX INFO: renamed from: isTooEarlyToCheckIn, reason: from getter */
    public final boolean getIsTooEarlyToCheckIn() {
        return this.isTooEarlyToCheckIn;
    }
}
