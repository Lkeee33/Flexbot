package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.geospatial.offline.OfflineService;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Block.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001&B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010#\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010%\u001a\u00020\u0018H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Block;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/Block$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/Block$Builder;)V", "blockStartTimestamp", "Ljava/util/Date;", "getBlockStartTimestamp", "()Ljava/util/Date;", "blockEndTimestamp", "getBlockEndTimestamp", "blockType", "", "getBlockType", "()Ljava/lang/String;", "deliveryStation", "getDeliveryStation", "defectList", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Defect;", "getDefectList", "()Ljava/util/List;", "packageDeliveredCount", "", "getPackageDeliveredCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "packagePickupCount", "getPackagePickupCount", OfflineService.RESULT_ACTION_REGION_UPDATED, "", "getUpdated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "equals", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Block {
    private final Date blockEndTimestamp;
    private final Date blockStartTimestamp;
    private final String blockType;
    private final List<Defect> defectList;
    private final String deliveryStation;
    private final Integer packageDeliveredCount;
    private final Integer packagePickupCount;
    private final Boolean updated;

    /* JADX INFO: compiled from: Block.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0005J\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u000eJ\u0010\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u000eJ\u0016\u00102\u001a\u00020\u00002\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\u0015\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u00104J\u0015\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u00104J\u0015\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010(¢\u0006\u0002\u00107J\u0006\u00108\u001a\u000209R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010$\u001a\u0004\u0018\u00010\u001eX\u0080\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001e\u0010'\u001a\u0004\u0018\u00010(X\u0080\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006:"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/Block$Builder;", "", "<init>", "()V", "internalblockStartTimestamp", "Ljava/util/Date;", "getInternalblockStartTimestamp$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Date;", "setInternalblockStartTimestamp$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Date;)V", "internalblockEndTimestamp", "getInternalblockEndTimestamp$RabbitInstructionServiceClient_Kotlin_release", "setInternalblockEndTimestamp$RabbitInstructionServiceClient_Kotlin_release", "internalblockType", "", "getInternalblockType$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalblockType$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaldeliveryStation", "getInternaldeliveryStation$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeliveryStation$RabbitInstructionServiceClient_Kotlin_release", "internaldefectList", "", "Lcom/amazon/rabbit/instruction/client/kotlin/Defect;", "getInternaldefectList$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternaldefectList$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalpackageDeliveredCount", "", "getInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalpackagePickupCount", "getInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release", "setInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release", "internalupdated", "", "getInternalupdated$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalupdated$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "blockStartTimestamp", "blockEndTimestamp", "blockType", "deliveryStation", "defectList", "packageDeliveredCount", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/Block$Builder;", "packagePickupCount", OfflineService.RESULT_ACTION_REGION_UPDATED, "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/Block$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/Block;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Date internalblockEndTimestamp;
        private Date internalblockStartTimestamp;
        private String internalblockType;
        private List<Defect> internaldefectList;
        private String internaldeliveryStation;
        private Integer internalpackageDeliveredCount;
        private Integer internalpackagePickupCount;
        private Boolean internalupdated;

        public final Builder blockEndTimestamp(Date blockEndTimestamp) {
            this.internalblockEndTimestamp = blockEndTimestamp;
            return this;
        }

        public final Builder blockStartTimestamp(Date blockStartTimestamp) {
            this.internalblockStartTimestamp = blockStartTimestamp;
            return this;
        }

        public final Builder blockType(String blockType) {
            this.internalblockType = blockType;
            return this;
        }

        public final Block build() {
            return new Block(this, null);
        }

        public final Builder defectList(List<Defect> defectList) {
            this.internaldefectList = defectList;
            return this;
        }

        public final Builder deliveryStation(String deliveryStation) {
            this.internaldeliveryStation = deliveryStation;
            return this;
        }

        /* JADX INFO: renamed from: getInternalblockEndTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Date getInternalblockEndTimestamp() {
            return this.internalblockEndTimestamp;
        }

        /* JADX INFO: renamed from: getInternalblockStartTimestamp$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Date getInternalblockStartTimestamp() {
            return this.internalblockStartTimestamp;
        }

        /* JADX INFO: renamed from: getInternalblockType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalblockType() {
            return this.internalblockType;
        }

        public final List<Defect> getInternaldefectList$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldefectList;
        }

        /* JADX INFO: renamed from: getInternaldeliveryStation$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldeliveryStation() {
            return this.internaldeliveryStation;
        }

        /* JADX INFO: renamed from: getInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalpackageDeliveredCount() {
            return this.internalpackageDeliveredCount;
        }

        /* JADX INFO: renamed from: getInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalpackagePickupCount() {
            return this.internalpackagePickupCount;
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

        public final void setInternalblockEndTimestamp$RabbitInstructionServiceClient_Kotlin_release(Date date) {
            this.internalblockEndTimestamp = date;
        }

        public final void setInternalblockStartTimestamp$RabbitInstructionServiceClient_Kotlin_release(Date date) {
            this.internalblockStartTimestamp = date;
        }

        public final void setInternalblockType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalblockType = str;
        }

        public final void setInternaldefectList$RabbitInstructionServiceClient_Kotlin_release(List<Defect> list) {
            this.internaldefectList = list;
        }

        public final void setInternaldeliveryStation$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldeliveryStation = str;
        }

        public final void setInternalpackageDeliveredCount$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalpackageDeliveredCount = num;
        }

        public final void setInternalpackagePickupCount$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalpackagePickupCount = num;
        }

        public final void setInternalupdated$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalupdated = bool;
        }

        public final Builder updated(Boolean updated) {
            this.internalupdated = updated;
            return this;
        }
    }

    private Block(Builder builder) {
        this.blockStartTimestamp = builder.getInternalblockStartTimestamp();
        this.blockEndTimestamp = builder.getInternalblockEndTimestamp();
        this.blockType = builder.getInternalblockType();
        this.deliveryStation = builder.getInternaldeliveryStation();
        this.defectList = builder.getInternaldefectList$RabbitInstructionServiceClient_Kotlin_release();
        this.packageDeliveredCount = builder.getInternalpackageDeliveredCount();
        this.packagePickupCount = builder.getInternalpackagePickupCount();
        this.updated = builder.getInternalupdated();
    }

    public /* synthetic */ Block(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, Block.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.Block");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((Block) other).hashCode()));
    }

    public final Date getBlockEndTimestamp() {
        return this.blockEndTimestamp;
    }

    public final Date getBlockStartTimestamp() {
        return this.blockStartTimestamp;
    }

    public final String getBlockType() {
        return this.blockType;
    }

    public final List<Defect> getDefectList() {
        return this.defectList;
    }

    public final String getDeliveryStation() {
        return this.deliveryStation;
    }

    public final Integer getPackageDeliveredCount() {
        return this.packageDeliveredCount;
    }

    public final Integer getPackagePickupCount() {
        return this.packagePickupCount;
    }

    public final Boolean getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        Date date = this.blockStartTimestamp;
        String string = date != null ? date.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        Date date2 = this.blockEndTimestamp;
        String string2 = date2 != null ? date2.toString() : null;
        int iHashCode2 = (iHashCode + (string2 != null ? string2.hashCode() : 0)) * 31;
        String str = this.blockType;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.deliveryStation;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<Defect> list = this.defectList;
        String string3 = list != null ? list.toString() : null;
        int iHashCode5 = (iHashCode4 + (string3 != null ? string3.hashCode() : 0)) * 31;
        Integer num = this.packageDeliveredCount;
        int iHashCode6 = (iHashCode5 + (num != null ? Integer.hashCode(num.intValue()) : 0)) * 31;
        Integer num2 = this.packagePickupCount;
        int iHashCode7 = (iHashCode6 + (num2 != null ? Integer.hashCode(num2.intValue()) : 0)) * 31;
        Boolean bool = this.updated;
        return iHashCode7 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0);
    }
}
