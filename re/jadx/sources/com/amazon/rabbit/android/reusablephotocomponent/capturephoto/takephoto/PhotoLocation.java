package com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0017J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/takephoto/PhotoLocation;", "", "latitude", "", "longitude", "altitude", "", "accuracy", "<init>", "(Ljava/lang/String;Ljava/lang/String;FF)V", "getLatitude$RabbitReusablePhotoComponent_Kotlin_release", "()Ljava/lang/String;", "getLongitude$RabbitReusablePhotoComponent_Kotlin_release", "getAltitude$RabbitReusablePhotoComponent_Kotlin_release", "()F", "getAccuracy$RabbitReusablePhotoComponent_Kotlin_release", "component1", "component1$RabbitReusablePhotoComponent_Kotlin_release", "component2", "component2$RabbitReusablePhotoComponent_Kotlin_release", "component3", "component3$RabbitReusablePhotoComponent_Kotlin_release", "component4", "component4$RabbitReusablePhotoComponent_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoLocation {
    private final float accuracy;
    private final float altitude;
    private final String latitude;
    private final String longitude;

    public PhotoLocation(String latitude, String longitude, float f2, float f3) {
        Intrinsics.checkNotNullParameter(latitude, "latitude");
        Intrinsics.checkNotNullParameter(longitude, "longitude");
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitude = f2;
        this.accuracy = f3;
    }

    public static /* synthetic */ PhotoLocation copy$default(PhotoLocation photoLocation, String str, String str2, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = photoLocation.latitude;
        }
        if ((i2 & 2) != 0) {
            str2 = photoLocation.longitude;
        }
        if ((i2 & 4) != 0) {
            f2 = photoLocation.altitude;
        }
        if ((i2 & 8) != 0) {
            f3 = photoLocation.accuracy;
        }
        return photoLocation.copy(str, str2, f2, f3);
    }

    /* JADX INFO: renamed from: component1$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final String getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final String getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final float getAltitude() {
        return this.altitude;
    }

    /* JADX INFO: renamed from: component4$RabbitReusablePhotoComponent_Kotlin_release, reason: from getter */
    public final float getAccuracy() {
        return this.accuracy;
    }

    public final PhotoLocation copy(String latitude, String longitude, float altitude, float accuracy) {
        Intrinsics.checkNotNullParameter(latitude, "latitude");
        Intrinsics.checkNotNullParameter(longitude, "longitude");
        return new PhotoLocation(latitude, longitude, altitude, accuracy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoLocation)) {
            return false;
        }
        PhotoLocation photoLocation = (PhotoLocation) other;
        return Intrinsics.areEqual(this.latitude, photoLocation.latitude) && Intrinsics.areEqual(this.longitude, photoLocation.longitude) && Float.compare(this.altitude, photoLocation.altitude) == 0 && Float.compare(this.accuracy, photoLocation.accuracy) == 0;
    }

    public final float getAccuracy$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.accuracy;
    }

    public final float getAltitude$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.altitude;
    }

    public final String getLatitude$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.latitude;
    }

    public final String getLongitude$RabbitReusablePhotoComponent_Kotlin_release() {
        return this.longitude;
    }

    public int hashCode() {
        return Float.hashCode(this.accuracy) + MetricSchema$$ExternalSyntheticOutline1.m(this.altitude, c$$ExternalSyntheticOutline0.m(this.latitude.hashCode() * 31, 31, this.longitude), 31);
    }

    public String toString() {
        String str = this.latitude;
        String str2 = this.longitude;
        float f2 = this.altitude;
        float f3 = this.accuracy;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhotoLocation(latitude=", str, ", longitude=", str2, ", altitude=");
        sbM.append(f2);
        sbM.append(", accuracy=");
        sbM.append(f3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
