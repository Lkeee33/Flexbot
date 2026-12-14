package com.amazon.rabbit.android.securedelivery.customview;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryMediaView.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "", "type", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMediaType;", "location", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMediaLocation;", "resourceIdentifier", "", "fitCenter", "", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMediaType;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMediaLocation;Ljava/lang/String;Z)V", "getType", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMediaType;", "getLocation", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMediaLocation;", "getResourceIdentifier", "()Ljava/lang/String;", "getFitCenter", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureDeliveryMedia {
    private final boolean fitCenter;
    private final SecureDeliveryMediaLocation location;
    private final String resourceIdentifier;
    private final SecureDeliveryMediaType type;

    public SecureDeliveryMedia(SecureDeliveryMediaType type, SecureDeliveryMediaLocation location, String resourceIdentifier, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
        this.type = type;
        this.location = location;
        this.resourceIdentifier = resourceIdentifier;
        this.fitCenter = z2;
    }

    public /* synthetic */ SecureDeliveryMedia(SecureDeliveryMediaType secureDeliveryMediaType, SecureDeliveryMediaLocation secureDeliveryMediaLocation, String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(secureDeliveryMediaType, secureDeliveryMediaLocation, str, (i2 & 8) != 0 ? false : z2);
    }

    public static /* synthetic */ SecureDeliveryMedia copy$default(SecureDeliveryMedia secureDeliveryMedia, SecureDeliveryMediaType secureDeliveryMediaType, SecureDeliveryMediaLocation secureDeliveryMediaLocation, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            secureDeliveryMediaType = secureDeliveryMedia.type;
        }
        if ((i2 & 2) != 0) {
            secureDeliveryMediaLocation = secureDeliveryMedia.location;
        }
        if ((i2 & 4) != 0) {
            str = secureDeliveryMedia.resourceIdentifier;
        }
        if ((i2 & 8) != 0) {
            z2 = secureDeliveryMedia.fitCenter;
        }
        return secureDeliveryMedia.copy(secureDeliveryMediaType, secureDeliveryMediaLocation, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SecureDeliveryMediaType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SecureDeliveryMediaLocation getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourceIdentifier() {
        return this.resourceIdentifier;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFitCenter() {
        return this.fitCenter;
    }

    public final SecureDeliveryMedia copy(SecureDeliveryMediaType type, SecureDeliveryMediaLocation location, String resourceIdentifier, boolean fitCenter) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
        return new SecureDeliveryMedia(type, location, resourceIdentifier, fitCenter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureDeliveryMedia)) {
            return false;
        }
        SecureDeliveryMedia secureDeliveryMedia = (SecureDeliveryMedia) other;
        return this.type == secureDeliveryMedia.type && this.location == secureDeliveryMedia.location && Intrinsics.areEqual(this.resourceIdentifier, secureDeliveryMedia.resourceIdentifier) && this.fitCenter == secureDeliveryMedia.fitCenter;
    }

    public final boolean getFitCenter() {
        return this.fitCenter;
    }

    public final SecureDeliveryMediaLocation getLocation() {
        return this.location;
    }

    public final String getResourceIdentifier() {
        return this.resourceIdentifier;
    }

    public final SecureDeliveryMediaType getType() {
        return this.type;
    }

    public int hashCode() {
        return Boolean.hashCode(this.fitCenter) + c$$ExternalSyntheticOutline0.m((this.location.hashCode() + (this.type.hashCode() * 31)) * 31, 31, this.resourceIdentifier);
    }

    public String toString() {
        SecureDeliveryMediaType secureDeliveryMediaType = this.type;
        SecureDeliveryMediaLocation secureDeliveryMediaLocation = this.location;
        String str = this.resourceIdentifier;
        boolean z2 = this.fitCenter;
        StringBuilder sb = new StringBuilder("SecureDeliveryMedia(type=");
        sb.append(secureDeliveryMediaType);
        sb.append(", location=");
        sb.append(secureDeliveryMediaLocation);
        sb.append(", resourceIdentifier=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str, ", fitCenter=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
