package com.amazon.flex.scheduling.instantoffers.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StationDetails.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/domain/model/PopularityLabel;", "", "popularityLabel", "", "popularityLabelBackground", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPopularityLabel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPopularityLabelBackground", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/flex/scheduling/instantoffers/domain/model/PopularityLabel;", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PopularityLabel {
    public static final int $stable = 0;
    private final Integer popularityLabel;
    private final Integer popularityLabelBackground;

    public PopularityLabel(Integer num, Integer num2) {
        this.popularityLabel = num;
        this.popularityLabelBackground = num2;
    }

    public static /* synthetic */ PopularityLabel copy$default(PopularityLabel popularityLabel, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = popularityLabel.popularityLabel;
        }
        if ((i2 & 2) != 0) {
            num2 = popularityLabel.popularityLabelBackground;
        }
        return popularityLabel.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPopularityLabel() {
        return this.popularityLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPopularityLabelBackground() {
        return this.popularityLabelBackground;
    }

    public final PopularityLabel copy(Integer popularityLabel, Integer popularityLabelBackground) {
        return new PopularityLabel(popularityLabel, popularityLabelBackground);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopularityLabel)) {
            return false;
        }
        PopularityLabel popularityLabel = (PopularityLabel) other;
        return Intrinsics.areEqual(this.popularityLabel, popularityLabel.popularityLabel) && Intrinsics.areEqual(this.popularityLabelBackground, popularityLabel.popularityLabelBackground);
    }

    public final Integer getPopularityLabel() {
        return this.popularityLabel;
    }

    public final Integer getPopularityLabelBackground() {
        return this.popularityLabelBackground;
    }

    public int hashCode() {
        Integer num = this.popularityLabel;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.popularityLabelBackground;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PopularityLabel(popularityLabel=" + this.popularityLabel + ", popularityLabelBackground=" + this.popularityLabelBackground + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
