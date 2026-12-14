package com.amazon.rabbit.instruction.client.kotlin;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Instruction.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002&'B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010%\u001a\u00020\rH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001f¨\u0006("}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Builder;)V", "id", "", "getId", "()Ljava/lang/String;", "type", "getType", "typeVersion", "", "getTypeVersion", "()I", "typeData", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "getTypeData", "()Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "status", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;", "getStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;", "onSuccess", "getOnSuccess", "onFailure", "getOnFailure", "required", "", "getRequired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "synchronous", "getSynchronous", "equals", "other", "hashCode", "Status", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Instruction {
    private final String id;
    private final String onFailure;
    private final String onSuccess;
    private final Boolean required;
    private final Status status;
    private final Boolean synchronous;
    private final String type;
    private final InstructionTypeData typeData;
    private final int typeVersion;

    /* JADX INFO: compiled from: Instruction.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0015\u00102\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0015J\u0010\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\u001bJ\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0005J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0005J\u0015\u00108\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u00010'¢\u0006\u0002\u00109J\u0015\u0010:\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u00010'¢\u0006\u0002\u00109J\u0006\u0010;\u001a\u00020<R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001e\u0010&\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010-\u001a\u0004\u0018\u00010'X\u0080\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+¨\u0006="}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Builder;", "", "<init>", "()V", "internalid", "", "getInternalid$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalid$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaltype", "getInternaltype$RabbitInstructionServiceClient_Kotlin_release", "setInternaltype$RabbitInstructionServiceClient_Kotlin_release", "internaltypeVersion", "", "getInternaltypeVersion$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternaltypeVersion$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internaltypeData", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "getInternaltypeData$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;", "setInternaltypeData$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/InstructionTypeData;)V", "internalstatus", "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;", "getInternalstatus$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;", "setInternalstatus$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;)V", "internalonSuccess", "getInternalonSuccess$RabbitInstructionServiceClient_Kotlin_release", "setInternalonSuccess$RabbitInstructionServiceClient_Kotlin_release", "internalonFailure", "getInternalonFailure$RabbitInstructionServiceClient_Kotlin_release", "setInternalonFailure$RabbitInstructionServiceClient_Kotlin_release", "internalrequired", "", "getInternalrequired$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalrequired$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalsynchronous", "getInternalsynchronous$RabbitInstructionServiceClient_Kotlin_release", "setInternalsynchronous$RabbitInstructionServiceClient_Kotlin_release", "id", "type", "typeVersion", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Builder;", "typeData", "status", "onSuccess", "onFailure", "required", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Builder;", "synchronous", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Instruction;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalid;
        private String internalonFailure;
        private String internalonSuccess;
        private Boolean internalrequired;
        private Status internalstatus;
        private Boolean internalsynchronous;
        private String internaltype;
        private InstructionTypeData internaltypeData;
        private Integer internaltypeVersion;

        public final Instruction build() {
            return new Instruction(this, null);
        }

        /* JADX INFO: renamed from: getInternalid$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalid() {
            return this.internalid;
        }

        /* JADX INFO: renamed from: getInternalonFailure$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalonFailure() {
            return this.internalonFailure;
        }

        /* JADX INFO: renamed from: getInternalonSuccess$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalonSuccess() {
            return this.internalonSuccess;
        }

        /* JADX INFO: renamed from: getInternalrequired$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalrequired() {
            return this.internalrequired;
        }

        /* JADX INFO: renamed from: getInternalstatus$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Status getInternalstatus() {
            return this.internalstatus;
        }

        /* JADX INFO: renamed from: getInternalsynchronous$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalsynchronous() {
            return this.internalsynchronous;
        }

        /* JADX INFO: renamed from: getInternaltype$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltype() {
            return this.internaltype;
        }

        /* JADX INFO: renamed from: getInternaltypeData$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final InstructionTypeData getInternaltypeData() {
            return this.internaltypeData;
        }

        /* JADX INFO: renamed from: getInternaltypeVersion$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaltypeVersion() {
            return this.internaltypeVersion;
        }

        public final Builder id(String id) {
            this.internalid = id;
            return this;
        }

        public final Builder onFailure(String onFailure) {
            this.internalonFailure = onFailure;
            return this;
        }

        public final Builder onSuccess(String onSuccess) {
            this.internalonSuccess = onSuccess;
            return this;
        }

        public final Builder required(Boolean required) {
            this.internalrequired = required;
            return this;
        }

        public final void setInternalid$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalid = str;
        }

        public final void setInternalonFailure$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalonFailure = str;
        }

        public final void setInternalonSuccess$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalonSuccess = str;
        }

        public final void setInternalrequired$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalrequired = bool;
        }

        public final void setInternalstatus$RabbitInstructionServiceClient_Kotlin_release(Status status) {
            this.internalstatus = status;
        }

        public final void setInternalsynchronous$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalsynchronous = bool;
        }

        public final void setInternaltype$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltype = str;
        }

        public final void setInternaltypeData$RabbitInstructionServiceClient_Kotlin_release(InstructionTypeData instructionTypeData) {
            this.internaltypeData = instructionTypeData;
        }

        public final void setInternaltypeVersion$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaltypeVersion = num;
        }

        public final Builder status(Status status) {
            this.internalstatus = status;
            return this;
        }

        public final Builder synchronous(Boolean synchronous) {
            this.internalsynchronous = synchronous;
            return this;
        }

        public final Builder type(String type) {
            this.internaltype = type;
            return this;
        }

        public final Builder typeData(InstructionTypeData typeData) {
            this.internaltypeData = typeData;
            return this;
        }

        public final Builder typeVersion(Integer typeVersion) {
            this.internaltypeVersion = typeVersion;
            return this;
        }
    }

    /* JADX INFO: compiled from: Instruction.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Instruction$Status;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NOT_SUPPORTED", "NOT_STARTED", "ACKNOWLEDGED", "REJECTED", "IN_PROGRESS", "PENDING", "PENDING_COMPLETION", "COMPLETED", "FAILED", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        NOT_SUPPORTED("NOT_SUPPORTED"),
        NOT_STARTED("NOT_STARTED"),
        ACKNOWLEDGED("ACKNOWLEDGED"),
        REJECTED("REJECTED"),
        IN_PROGRESS("IN_PROGRESS"),
        PENDING("PENDING"),
        PENDING_COMPLETION("PENDING_COMPLETION"),
        COMPLETED("COMPLETED"),
        FAILED("FAILED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        Status(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private Instruction(Builder builder) {
        String internalid = builder.getInternalid();
        Intrinsics.checkNotNull(internalid);
        this.id = internalid;
        String internaltype = builder.getInternaltype();
        Intrinsics.checkNotNull(internaltype);
        this.type = internaltype;
        Integer internaltypeVersion = builder.getInternaltypeVersion();
        Intrinsics.checkNotNull(internaltypeVersion);
        this.typeVersion = internaltypeVersion.intValue();
        InstructionTypeData internaltypeData = builder.getInternaltypeData();
        Intrinsics.checkNotNull(internaltypeData);
        this.typeData = internaltypeData;
        Status internalstatus = builder.getInternalstatus();
        Intrinsics.checkNotNull(internalstatus);
        this.status = internalstatus;
        this.onSuccess = builder.getInternalonSuccess();
        this.onFailure = builder.getInternalonFailure();
        this.required = builder.getInternalrequired();
        this.synchronous = builder.getInternalsynchronous();
    }

    public /* synthetic */ Instruction(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Instruction.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Instruction");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Instruction) other).hashCode()));
    }

    public final String getId() {
        return this.id;
    }

    public final String getOnFailure() {
        return this.onFailure;
    }

    public final String getOnSuccess() {
        return this.onSuccess;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final Boolean getSynchronous() {
        return this.synchronous;
    }

    public final String getType() {
        return this.type;
    }

    public final InstructionTypeData getTypeData() {
        return this.typeData;
    }

    public final int getTypeVersion() {
        return this.typeVersion;
    }

    public int hashCode() {
        int iHashCode = (this.status.hashCode() + ((this.typeData.toString().hashCode() + F$$ExternalSyntheticOutline0.m(this.typeVersion, c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.type), 31)) * 31)) * 31;
        String str = this.onSuccess;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.onFailure;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.required;
        int iHashCode4 = (iHashCode3 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        Boolean bool2 = this.synchronous;
        return iHashCode4 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0);
    }
}
