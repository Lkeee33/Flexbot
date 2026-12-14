package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.geospatial.offline.OfflineService;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDay.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010 \u001a\u00020\u0013H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay$Builder;)V", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "getTimestamp", "()Ljava/util/Date;", "defectList", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Defect;", "getDefectList", "()Ljava/util/List;", "blockList", "Lcom/amazon/rabbit/instruction/client/kotlin/Block;", "getBlockList", "packageDeliveredCount", "", "getPackageDeliveredCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "packagePickupCount", "getPackagePickupCount", OfflineService.RESULT_ACTION_REGION_UPDATED, "", "getUpdated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "equals", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkDay {
    private final List<Block> blockList;
    private final List<Defect> defectList;
    private final Integer packageDeliveredCount;
    private final Integer packagePickupCount;
    private final Date timestamp;
    private final Boolean updated;

    /* JADX INFO: compiled from: WorkDay.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0005J\u0016\u0010'\u001a\u00020\u00002\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0016\u0010(\u001a\u00020\u00002\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000bJ\u0015\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010*J\u0015\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010*J\u0015\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020/R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001e\u0010\u001f\u001a\u0004\u0018\u00010 X\u0080\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00060"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay$Builder;", "", "<init>", "()V", "internaltimestamp", "Ljava/util/Date;", "getInternaltimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Date;", "setInternaltimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Date;)V", "internaldefectList", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Defect;", "getInternaldefectList$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternaldefectList$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalblockList", "Lcom/amazon/rabbit/instruction/client/kotlin/Block;", "getInternalblockList$RabbitInstructionServiceClient_Kotlin_release", "setInternalblockList$RabbitInstructionServiceClient_Kotlin_release", "internalpackageDeliveredCount", "", "getInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalpackagePickupCount", "getInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release", "setInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release", "internalupdated", "", "getInternalupdated$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalupdated$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "defectList", "blockList", "packageDeliveredCount", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay$Builder;", "packagePickupCount", OfflineService.RESULT_ACTION_REGION_UPDATED, "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/WorkDay;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<Block> internalblockList;
        private List<Defect> internaldefectList;
        private Integer internalpackageDeliveredCount;
        private Integer internalpackagePickupCount;
        private Date internaltimestamp;
        private Boolean internalupdated;

        public final Builder blockList(List<Block> blockList) {
            this.internalblockList = blockList;
            return this;
        }

        public final WorkDay build() {
            return new WorkDay(this, null);
        }

        public final Builder defectList(List<Defect> defectList) {
            this.internaldefectList = defectList;
            return this;
        }

        public final List<Block> getInternalblockList$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalblockList;
        }

        public final List<Defect> getInternaldefectList$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldefectList;
        }

        /* JADX INFO: renamed from: getInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalpackageDeliveredCount() {
            return this.internalpackageDeliveredCount;
        }

        /* JADX INFO: renamed from: getInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalpackagePickupCount() {
            return this.internalpackagePickupCount;
        }

        /* JADX INFO: renamed from: getInternaltimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Date getInternaltimestamp() {
            return this.internaltimestamp;
        }

        /* JADX INFO: renamed from: getInternalupdated$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalupdated() {
            return this.internalupdated;
        }

        public final Builder packageDeliveredCount(Integer packageDeliveredCount) {
            this.internalpackageDeliveredCount = packageDeliveredCount;
            return this;
        }

        public final Builder packagePickupCount(Integer packagePickupCount) {
            this.internalpackagePickupCount = packagePickupCount;
            return this;
        }

        public final void setInternalblockList$RabbitInstructionServiceClient_Kotlin_release(List<Block> list) {
            this.internalblockList = list;
        }

        public final void setInternaldefectList$RabbitInstructionServiceClient_Kotlin_release(List<Defect> list) {
            this.internaldefectList = list;
        }

        public final void setInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalpackageDeliveredCount = num;
        }

        public final void setInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalpackagePickupCount = num;
        }

        public final void setInternaltimestamp$RabbitInstructionServiceClient_Kotlin_release(Date date) {
            this.internaltimestamp = date;
        }

        public final void setInternalupdated$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalupdated = bool;
        }

        public final Builder timestamp(Date timestamp) {
            this.internaltimestamp = timestamp;
            return this;
        }

        public final Builder updated(Boolean updated) {
            this.internalupdated = updated;
            return this;
        }
    }

    private WorkDay(Builder builder) {
        this.timestamp = builder.getInternaltimestamp();
        this.defectList = builder.getInternaldefectList$RabbitInstructionServiceClient_Kotlin_release();
        this.blockList = builder.getInternalblockList$RabbitInstructionServiceClient_Kotlin_release();
        this.packageDeliveredCount = builder.getInternalpackageDeliveredCount();
        this.packagePickupCount = builder.getInternalpackagePickupCount();
        this.updated = builder.getInternalupdated();
    }

    public /* synthetic */ WorkDay(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, WorkDay.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.WorkDay");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((WorkDay) other).hashCode()));
    }

    public final List<Block> getBlockList() {
        return this.blockList;
    }

    public final List<Defect> getDefectList() {
        return this.defectList;
    }

    public final Integer getPackageDeliveredCount() {
        return this.packageDeliveredCount;
    }

    public final Integer getPackagePickupCount() {
        return this.packagePickupCount;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final Boolean getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        Date date = this.timestamp;
        String string = date != null ? date.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        List<Defect> list = this.defectList;
        String string2 = list != null ? list.toString() : null;
        int iHashCode2 = (iHashCode + (string2 != null ? string2.hashCode() : 0)) * 31;
        List<Block> list2 = this.blockList;
        String string3 = list2 != null ? list2.toString() : null;
        int iHashCode3 = (iHashCode2 + (string3 != null ? string3.hashCode() : 0)) * 31;
        Integer num = this.packageDeliveredCount;
        int iHashCode4 = (iHashCode3 + (num != null ? Integer.hashCode(num.intValue()) : 0)) * 31;
        Integer num2 = this.packagePickupCount;
        int iHashCode5 = (iHashCode4 + (num2 != null ? Integer.hashCode(num2.intValue()) : 0)) * 31;
        Boolean bool = this.updated;
        return iHashCode5 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0);
    }
}
