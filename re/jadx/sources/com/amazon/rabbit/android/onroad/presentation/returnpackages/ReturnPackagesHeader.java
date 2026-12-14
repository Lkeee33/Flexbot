package com.amazon.rabbit.android.onroad.presentation.returnpackages;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnPackagesTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÀ\u0003¢\u0006\u0002\b\u0014J \u0010\u0015\u001a\u0014\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b\u0016JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR&\u0010\u0007\u001a\u0014\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/returnpackages/ReturnPackagesHeader;", "", "title", "", "reason", "Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentReason;", "subtitles", "", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;Ljava/util/Map;)V", "getTitle$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getReason$RabbitAndroidOnRoad_release", "()Lcom/amazon/lastmile/itinerary/models/FulfillmentReason;", "getSubtitles$RabbitAndroidOnRoad_release", "()Ljava/util/Map;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnPackagesHeader {
    private final FulfillmentReason reason;
    private final Map<FulfillmentReason, String> subtitles;
    private final String title;

    public ReturnPackagesHeader(String title, FulfillmentReason fulfillmentReason, Map<FulfillmentReason, String> map) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.reason = fulfillmentReason;
        this.subtitles = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReturnPackagesHeader copy$default(ReturnPackagesHeader returnPackagesHeader, String str, FulfillmentReason fulfillmentReason, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = returnPackagesHeader.title;
        }
        if ((i2 & 2) != 0) {
            fulfillmentReason = returnPackagesHeader.reason;
        }
        if ((i2 & 4) != 0) {
            map = returnPackagesHeader.subtitles;
        }
        return returnPackagesHeader.copy(str, fulfillmentReason, map);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final FulfillmentReason getReason() {
        return this.reason;
    }

    public final Map<FulfillmentReason, String> component3$RabbitAndroidOnRoad_release() {
        return this.subtitles;
    }

    public final ReturnPackagesHeader copy(String title, FulfillmentReason reason, Map<FulfillmentReason, String> subtitles) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ReturnPackagesHeader(title, reason, subtitles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnPackagesHeader)) {
            return false;
        }
        ReturnPackagesHeader returnPackagesHeader = (ReturnPackagesHeader) other;
        return Intrinsics.areEqual(this.title, returnPackagesHeader.title) && this.reason == returnPackagesHeader.reason && Intrinsics.areEqual(this.subtitles, returnPackagesHeader.subtitles);
    }

    public final FulfillmentReason getReason$RabbitAndroidOnRoad_release() {
        return this.reason;
    }

    public final Map<FulfillmentReason, String> getSubtitles$RabbitAndroidOnRoad_release() {
        return this.subtitles;
    }

    public final String getTitle$RabbitAndroidOnRoad_release() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        FulfillmentReason fulfillmentReason = this.reason;
        int iHashCode2 = (iHashCode + (fulfillmentReason == null ? 0 : fulfillmentReason.hashCode())) * 31;
        Map<FulfillmentReason, String> map = this.subtitles;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        FulfillmentReason fulfillmentReason = this.reason;
        Map<FulfillmentReason, String> map = this.subtitles;
        StringBuilder sb = new StringBuilder("ReturnPackagesHeader(title=");
        sb.append(str);
        sb.append(", reason=");
        sb.append(fulfillmentReason);
        sb.append(", subtitles=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sb);
    }
}
