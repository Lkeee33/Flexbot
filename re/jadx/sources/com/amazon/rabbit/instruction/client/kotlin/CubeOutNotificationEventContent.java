package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CubeOutNotificationEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CubeOutNotificationEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CubeOutNotificationEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CubeOutNotificationEventContent$Builder;)V", "routeIds", "", "", "getRouteIds", "()Ljava/util/List;", "taskIds", "getTaskIds", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "getScannableIds", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CubeOutNotificationEventContent extends EventContent {
    private final List<String> routeIds;
    private final List<String> scannableIds;
    private final List<String> taskIds;

    /* JADX INFO: compiled from: CubeOutNotificationEventContent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0011\u001a\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010\u0012\u001a\u00020\u00002\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010\u0013\u001a\u00020\u00002\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0006\u0010\u0014\u001a\u00020\u0015R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CubeOutNotificationEventContent$Builder;", "", "<init>", "()V", "internalrouteIds", "", "", "getInternalrouteIds$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalrouteIds$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internaltaskIds", "getInternaltaskIds$RabbitInstructionServiceClient_Kotlin_release", "setInternaltaskIds$RabbitInstructionServiceClient_Kotlin_release", "internalscannableIds", "getInternalscannableIds$RabbitInstructionServiceClient_Kotlin_release", "setInternalscannableIds$RabbitInstructionServiceClient_Kotlin_release", "routeIds", "taskIds", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CubeOutNotificationEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<String> internalrouteIds;
        private List<String> internalscannableIds;
        private List<String> internaltaskIds;

        public final CubeOutNotificationEventContent build() {
            return new CubeOutNotificationEventContent(this, null);
        }

        public final List<String> getInternalrouteIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalrouteIds;
        }

        public final List<String> getInternalscannableIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalscannableIds;
        }

        public final List<String> getInternaltaskIds$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaltaskIds;
        }

        public final Builder routeIds(List<String> routeIds) {
            this.internalrouteIds = routeIds;
            return this;
        }

        public final Builder scannableIds(List<String> scannableIds) {
            this.internalscannableIds = scannableIds;
            return this;
        }

        public final void setInternalrouteIds$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalrouteIds = list;
        }

        public final void setInternalscannableIds$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalscannableIds = list;
        }

        public final void setInternaltaskIds$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internaltaskIds = list;
        }

        public final Builder taskIds(List<String> taskIds) {
            this.internaltaskIds = taskIds;
            return this;
        }
    }

    private CubeOutNotificationEventContent(Builder builder) {
        List<String> internalrouteIds$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalrouteIds$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalrouteIds$RabbitInstructionServiceClient_Kotlin_release);
        this.routeIds = internalrouteIds$RabbitInstructionServiceClient_Kotlin_release;
        this.taskIds = builder.getInternaltaskIds$RabbitInstructionServiceClient_Kotlin_release();
        this.scannableIds = builder.getInternalscannableIds$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ CubeOutNotificationEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CubeOutNotificationEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CubeOutNotificationEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CubeOutNotificationEventContent) other).hashCode()));
    }

    public final List<String> getRouteIds() {
        return this.routeIds;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final List<String> getTaskIds() {
        return this.taskIds;
    }

    public int hashCode() {
        int iHashCode = this.routeIds.hashCode() * 31;
        List<String> list = this.taskIds;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.scannableIds;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }
}
