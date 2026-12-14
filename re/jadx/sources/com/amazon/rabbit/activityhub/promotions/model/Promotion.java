package com.amazon.rabbit.activityhub.promotions.model;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.data.safety.telematics.alert.telemetryalertpayload.TelemetryAlertPayloadKey;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lapin.utils.DateUtils;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÂ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÂ\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotions/model/Promotion;", "", "promotionId", "", TelemetryAlertPayloadKey.START_TIMESTAMP, "endTimestamp", "progress", "", TypedValues.AttributesType.S_TARGET, "rewardAmount", "", "lastUpdatedTimestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJLjava/lang/String;)V", "getPromotionId", "()Ljava/lang/String;", "getProgress", "()I", "getTarget", "getRewardAmount", "()J", "lastUpdatedDateTime", "Ljava/time/ZonedDateTime;", "getLastUpdatedDateTime", "()Ljava/time/ZonedDateTime;", "startDateTime", "getStartDateTime", "endDateTime", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Promotion {
    public static final int $stable = 0;
    private final String endTimestamp;
    private final String lastUpdatedTimestamp;
    private final int progress;
    private final String promotionId;
    private final long rewardAmount;
    private final String startTimestamp;
    private final int target;

    public Promotion(String promotionId, String startTimestamp, String endTimestamp, int i2, int i3, long j2, String lastUpdatedTimestamp) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(startTimestamp, "startTimestamp");
        Intrinsics.checkNotNullParameter(endTimestamp, "endTimestamp");
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        this.promotionId = promotionId;
        this.startTimestamp = startTimestamp;
        this.endTimestamp = endTimestamp;
        this.progress = i2;
        this.target = i3;
        this.rewardAmount = j2;
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getStartTimestamp() {
        return this.startTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getEndTimestamp() {
        return this.endTimestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public static /* synthetic */ Promotion copy$default(Promotion promotion, String str, String str2, String str3, int i2, int i3, long j2, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = promotion.promotionId;
        }
        if ((i4 & 2) != 0) {
            str2 = promotion.startTimestamp;
        }
        if ((i4 & 4) != 0) {
            str3 = promotion.endTimestamp;
        }
        if ((i4 & 8) != 0) {
            i2 = promotion.progress;
        }
        if ((i4 & 16) != 0) {
            i3 = promotion.target;
        }
        if ((i4 & 32) != 0) {
            j2 = promotion.rewardAmount;
        }
        if ((i4 & 64) != 0) {
            str4 = promotion.lastUpdatedTimestamp;
        }
        String str5 = str4;
        long j3 = j2;
        int i5 = i3;
        String str6 = str3;
        return promotion.copy(str, str2, str6, i2, i5, j3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPromotionId() {
        return this.promotionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRewardAmount() {
        return this.rewardAmount;
    }

    public final Promotion copy(String promotionId, String startTimestamp, String endTimestamp, int progress, int target, long rewardAmount, String lastUpdatedTimestamp) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(startTimestamp, "startTimestamp");
        Intrinsics.checkNotNullParameter(endTimestamp, "endTimestamp");
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        return new Promotion(promotionId, startTimestamp, endTimestamp, progress, target, rewardAmount, lastUpdatedTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Promotion)) {
            return false;
        }
        Promotion promotion = (Promotion) other;
        return Intrinsics.areEqual(this.promotionId, promotion.promotionId) && Intrinsics.areEqual(this.startTimestamp, promotion.startTimestamp) && Intrinsics.areEqual(this.endTimestamp, promotion.endTimestamp) && this.progress == promotion.progress && this.target == promotion.target && this.rewardAmount == promotion.rewardAmount && Intrinsics.areEqual(this.lastUpdatedTimestamp, promotion.lastUpdatedTimestamp);
    }

    public final ZonedDateTime getEndDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.endTimestamp);
    }

    public final ZonedDateTime getLastUpdatedDateTime() {
        return DateUtils.INSTANCE.parseDate(this.lastUpdatedTimestamp);
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getRewardAmount() {
        return this.rewardAmount;
    }

    public final ZonedDateTime getStartDateTime() {
        return DateUtils.INSTANCE.parsedDateWithUTCTimeZoneAsLocalTimeZone(this.startTimestamp);
    }

    public final int getTarget() {
        return this.target;
    }

    public int hashCode() {
        return this.lastUpdatedTimestamp.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.target, F$$ExternalSyntheticOutline0.m(this.progress, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.promotionId.hashCode() * 31, 31, this.startTimestamp), 31, this.endTimestamp), 31), 31), 31, this.rewardAmount);
    }

    public String toString() {
        String str = this.promotionId;
        String str2 = this.startTimestamp;
        String str3 = this.endTimestamp;
        int i2 = this.progress;
        int i3 = this.target;
        long j2 = this.rewardAmount;
        String str4 = this.lastUpdatedTimestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Promotion(promotionId=", str, ", startTimestamp=", str2, ", endTimestamp=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", progress=", ", target=", sbM);
        sbM.append(i3);
        sbM.append(", rewardAmount=");
        sbM.append(j2);
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, ", lastUpdatedTimestamp=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
