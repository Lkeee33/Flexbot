package com.amazon.lastmile.routepause.models;

import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;

/* JADX INFO: compiled from: RoutePauseEnrichmentData.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentData;", "", Extras.INSTANT_OFFER_START_TIME, "Lkotlinx/datetime/Instant;", "endTime", "enrichmentName", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;", ExtendedNewsfeedRow.PRIORITY, "", "metadata", "Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;", "<init>", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/Instant;Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;ILcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;)V", "getStartTime", "()Lkotlinx/datetime/Instant;", "getEndTime", "getEnrichmentName", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentName;", "getPriority", "()I", "getMetadata", "()Lcom/amazon/lastmile/routepause/models/RoutePauseEnrichmentMetadata;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutePauseEnrichmentData {
    private final Instant endTime;
    private final RoutePauseEnrichmentName enrichmentName;
    private final RoutePauseEnrichmentMetadata metadata;
    private final int priority;
    private final Instant startTime;
    public static final int $stable = 8;

    public RoutePauseEnrichmentData(Instant startTime, Instant endTime, RoutePauseEnrichmentName enrichmentName, int i2, RoutePauseEnrichmentMetadata metadata) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(enrichmentName, "enrichmentName");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.startTime = startTime;
        this.endTime = endTime;
        this.enrichmentName = enrichmentName;
        this.priority = i2;
        this.metadata = metadata;
    }

    public static /* synthetic */ RoutePauseEnrichmentData copy$default(RoutePauseEnrichmentData routePauseEnrichmentData, Instant instant, Instant instant2, RoutePauseEnrichmentName routePauseEnrichmentName, int i2, RoutePauseEnrichmentMetadata routePauseEnrichmentMetadata, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            instant = routePauseEnrichmentData.startTime;
        }
        if ((i3 & 2) != 0) {
            instant2 = routePauseEnrichmentData.endTime;
        }
        if ((i3 & 4) != 0) {
            routePauseEnrichmentName = routePauseEnrichmentData.enrichmentName;
        }
        if ((i3 & 8) != 0) {
            i2 = routePauseEnrichmentData.priority;
        }
        if ((i3 & 16) != 0) {
            routePauseEnrichmentMetadata = routePauseEnrichmentData.metadata;
        }
        RoutePauseEnrichmentMetadata routePauseEnrichmentMetadata2 = routePauseEnrichmentMetadata;
        RoutePauseEnrichmentName routePauseEnrichmentName2 = routePauseEnrichmentName;
        return routePauseEnrichmentData.copy(instant, instant2, routePauseEnrichmentName2, i2, routePauseEnrichmentMetadata2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Instant getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Instant getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RoutePauseEnrichmentName getEnrichmentName() {
        return this.enrichmentName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RoutePauseEnrichmentMetadata getMetadata() {
        return this.metadata;
    }

    public final RoutePauseEnrichmentData copy(Instant startTime, Instant endTime, RoutePauseEnrichmentName enrichmentName, int priority, RoutePauseEnrichmentMetadata metadata) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(enrichmentName, "enrichmentName");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new RoutePauseEnrichmentData(startTime, endTime, enrichmentName, priority, metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutePauseEnrichmentData)) {
            return false;
        }
        RoutePauseEnrichmentData routePauseEnrichmentData = (RoutePauseEnrichmentData) other;
        return Intrinsics.areEqual(this.startTime, routePauseEnrichmentData.startTime) && Intrinsics.areEqual(this.endTime, routePauseEnrichmentData.endTime) && this.enrichmentName == routePauseEnrichmentData.enrichmentName && this.priority == routePauseEnrichmentData.priority && Intrinsics.areEqual(this.metadata, routePauseEnrichmentData.metadata);
    }

    public final Instant getEndTime() {
        return this.endTime;
    }

    public final RoutePauseEnrichmentName getEnrichmentName() {
        return this.enrichmentName;
    }

    public final RoutePauseEnrichmentMetadata getMetadata() {
        return this.metadata;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final Instant getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return this.metadata.hashCode() + F$$ExternalSyntheticOutline0.m(this.priority, (this.enrichmentName.hashCode() + ((this.endTime.hashCode() + (this.startTime.hashCode() * 31)) * 31)) * 31, 31);
    }

    public String toString() {
        return "RoutePauseEnrichmentData(startTime=" + this.startTime + ", endTime=" + this.endTime + ", enrichmentName=" + this.enrichmentName + ", priority=" + this.priority + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
