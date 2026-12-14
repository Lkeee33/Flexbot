package com.amazon.rabbit.android.securedelivery.performreturnsproximitycheck;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.Geocode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.caverock.androidsvg.SVGParser;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformReturnsProximityCheckContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0017\u001a\u00060\u0003j\u0002`\u0004HÀ\u0003¢\u0006\u0002\b\u0018J\u000e\u0010\u0019\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u001aJ\u000e\u0010\u001b\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u001cJ\u000e\u0010\u001d\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u001eJ\u000e\u0010\u001f\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b J\u000e\u0010!\u001a\u00020\u000bHÀ\u0003¢\u0006\u0002\b\"JI\u0010#\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0006HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\t\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performreturnsproximitycheck/PerformReturnsProximityCheckContract;", "", "geocode", "Lcom/amazon/lastmile/itinerary/models/Geocode;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Geocode;", "title", "", "status", ExtendedNewsfeedRow.BODY, SVGParser.XML_STYLESHEET_ATTR_MEDIA, "distanceThresholdInMeters", "", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Geocode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getGeocode$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/lastmile/itinerary/models/Geocode;", "getTitle$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getStatus$RabbitAndroidSecureDelivery_release", "getBody$RabbitAndroidSecureDelivery_release", "getMedia$RabbitAndroidSecureDelivery_release", "getDistanceThresholdInMeters$RabbitAndroidSecureDelivery_release", "()I", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "component5", "component5$RabbitAndroidSecureDelivery_release", "component6", "component6$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformReturnsProximityCheckContract {
    private final String body;
    private final int distanceThresholdInMeters;
    private final Geocode geocode;
    private final String media;
    private final String status;
    private final String title;

    public PerformReturnsProximityCheckContract(Geocode geocode, String title, String status, String body, String media, int i2) {
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(media, "media");
        this.geocode = geocode;
        this.title = title;
        this.status = status;
        this.body = body;
        this.media = media;
        this.distanceThresholdInMeters = i2;
    }

    public static /* synthetic */ PerformReturnsProximityCheckContract copy$default(PerformReturnsProximityCheckContract performReturnsProximityCheckContract, Geocode geocode, String str, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            geocode = performReturnsProximityCheckContract.geocode;
        }
        if ((i3 & 2) != 0) {
            str = performReturnsProximityCheckContract.title;
        }
        if ((i3 & 4) != 0) {
            str2 = performReturnsProximityCheckContract.status;
        }
        if ((i3 & 8) != 0) {
            str3 = performReturnsProximityCheckContract.body;
        }
        if ((i3 & 16) != 0) {
            str4 = performReturnsProximityCheckContract.media;
        }
        if ((i3 & 32) != 0) {
            i2 = performReturnsProximityCheckContract.distanceThresholdInMeters;
        }
        String str5 = str4;
        int i4 = i2;
        return performReturnsProximityCheckContract.copy(geocode, str, str2, str3, str5, i4);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final Geocode getGeocode() {
        return this.geocode;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final int getDistanceThresholdInMeters() {
        return this.distanceThresholdInMeters;
    }

    public final PerformReturnsProximityCheckContract copy(Geocode geocode, String title, String status, String body, String media, int distanceThresholdInMeters) {
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(media, "media");
        return new PerformReturnsProximityCheckContract(geocode, title, status, body, media, distanceThresholdInMeters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformReturnsProximityCheckContract)) {
            return false;
        }
        PerformReturnsProximityCheckContract performReturnsProximityCheckContract = (PerformReturnsProximityCheckContract) other;
        return Intrinsics.areEqual(this.geocode, performReturnsProximityCheckContract.geocode) && Intrinsics.areEqual(this.title, performReturnsProximityCheckContract.title) && Intrinsics.areEqual(this.status, performReturnsProximityCheckContract.status) && Intrinsics.areEqual(this.body, performReturnsProximityCheckContract.body) && Intrinsics.areEqual(this.media, performReturnsProximityCheckContract.media) && this.distanceThresholdInMeters == performReturnsProximityCheckContract.distanceThresholdInMeters;
    }

    public final String getBody$RabbitAndroidSecureDelivery_release() {
        return this.body;
    }

    public final int getDistanceThresholdInMeters$RabbitAndroidSecureDelivery_release() {
        return this.distanceThresholdInMeters;
    }

    public final Geocode getGeocode$RabbitAndroidSecureDelivery_release() {
        return this.geocode;
    }

    public final String getMedia$RabbitAndroidSecureDelivery_release() {
        return this.media;
    }

    public final String getStatus$RabbitAndroidSecureDelivery_release() {
        return this.status;
    }

    public final String getTitle$RabbitAndroidSecureDelivery_release() {
        return this.title;
    }

    public int hashCode() {
        return Integer.hashCode(this.distanceThresholdInMeters) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.geocode.hashCode() * 31, 31, this.title), 31, this.status), 31, this.body), 31, this.media);
    }

    public String toString() {
        Geocode geocode = this.geocode;
        String str = this.title;
        String str2 = this.status;
        String str3 = this.body;
        String str4 = this.media;
        int i2 = this.distanceThresholdInMeters;
        StringBuilder sb = new StringBuilder("PerformReturnsProximityCheckContract(geocode=");
        sb.append(geocode);
        sb.append(", title=");
        sb.append(str);
        sb.append(", status=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", body=", str3, ", media=");
        sb.append(str4);
        sb.append(", distanceThresholdInMeters=");
        sb.append(i2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
