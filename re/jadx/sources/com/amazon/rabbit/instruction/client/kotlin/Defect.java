package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Defect.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0014\u001a\u00020\u0007H\u0096\u0080\u0004R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Defect;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Defect$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Defect$Builder;)V", "defectCount", "", "getDefectCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "defectType", "", "getDefectType", "()Ljava/lang/String;", PlaceEnrichmentDaoImpl.COL_PLACE_NOTES, "getNotes", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Defect {
    private final Integer defectCount;
    private final String defectType;
    private final String notes;

    /* JADX INFO: compiled from: Defect.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0018\u001a\u00020\u0019R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Defect$Builder;", "", "<init>", "()V", "internaldefectCount", "", "getInternaldefectCount$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternaldefectCount$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internaldefectType", "", "getInternaldefectType$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaldefectType$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalnotes", "getInternalnotes$RabbitInstructionServiceClient_Kotlin_release", "setInternalnotes$RabbitInstructionServiceClient_Kotlin_release", "defectCount", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/Defect$Builder;", "defectType", PlaceEnrichmentDaoImpl.COL_PLACE_NOTES, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Defect;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Integer internaldefectCount;
        private String internaldefectType;
        private String internalnotes;

        public final Defect build() {
            return new Defect(this, null);
        }

        public final Builder defectCount(Integer defectCount) {
            this.internaldefectCount = defectCount;
            return this;
        }

        public final Builder defectType(String defectType) {
            this.internaldefectType = defectType;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldefectCount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaldefectCount() {
            return this.internaldefectCount;
        }

        /* JADX INFO: renamed from: getInternaldefectType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldefectType() {
            return this.internaldefectType;
        }

        /* JADX INFO: renamed from: getInternalnotes$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalnotes() {
            return this.internalnotes;
        }

        public final Builder notes(String notes) {
            this.internalnotes = notes;
            return this;
        }

        public final void setInternaldefectCount$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaldefectCount = num;
        }

        public final void setInternaldefectType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldefectType = str;
        }

        public final void setInternalnotes$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalnotes = str;
        }
    }

    private Defect(Builder builder) {
        this.defectCount = builder.getInternaldefectCount();
        this.defectType = builder.getInternaldefectType();
        this.notes = builder.getInternalnotes();
    }

    public /* synthetic */ Defect(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Defect.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Defect");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Defect) other).hashCode()));
    }

    public final Integer getDefectCount() {
        return this.defectCount;
    }

    public final String getDefectType() {
        return this.defectType;
    }

    public final String getNotes() {
        return this.notes;
    }

    public int hashCode() {
        Integer num = this.defectCount;
        int iHashCode = (num != null ? Integer.hashCode(num.intValue()) : 0) * 31;
        String str = this.defectType;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.notes;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
