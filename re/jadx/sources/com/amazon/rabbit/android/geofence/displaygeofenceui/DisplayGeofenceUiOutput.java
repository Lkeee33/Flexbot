package com.amazon.rabbit.android.geofence.displaygeofenceui;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.stopdetail.PhotoGalleryStateMachineAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayGeofenceUiContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÀ\u0003¢\u0006\u0002\b\u001bJ7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/geofence/displaygeofenceui/DisplayGeofenceUiOutput;", "", "result", "Lcom/amazon/rabbit/android/geofence/displaygeofenceui/DisplayGeofenceUiResult;", "failureReason", "", "photoGalleryStateMachineAttributes", "Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "geocodeCorrectionAttributes", "Lcom/amazon/rabbit/android/geofence/displaygeofenceui/GeocodeCorrectionAttributes;", "<init>", "(Lcom/amazon/rabbit/android/geofence/displaygeofenceui/DisplayGeofenceUiResult;Ljava/lang/String;Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;Lcom/amazon/rabbit/android/geofence/displaygeofenceui/GeocodeCorrectionAttributes;)V", "getResult$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/geofence/displaygeofenceui/DisplayGeofenceUiResult;", "getFailureReason$RabbitAndroidStandardDelivery_release", "()Ljava/lang/String;", "getPhotoGalleryStateMachineAttributes$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/stopdetail/PhotoGalleryStateMachineAttributes;", "getGeocodeCorrectionAttributes$RabbitAndroidStandardDelivery_release", "()Lcom/amazon/rabbit/android/geofence/displaygeofenceui/GeocodeCorrectionAttributes;", "component1", "component1$RabbitAndroidStandardDelivery_release", "component2", "component2$RabbitAndroidStandardDelivery_release", "component3", "component3$RabbitAndroidStandardDelivery_release", "component4", "component4$RabbitAndroidStandardDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayGeofenceUiOutput {
    private final String failureReason;
    private final GeocodeCorrectionAttributes geocodeCorrectionAttributes;
    private final PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes;
    private final DisplayGeofenceUiResult result;

    public DisplayGeofenceUiOutput(DisplayGeofenceUiResult result, String str, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, GeocodeCorrectionAttributes geocodeCorrectionAttributes) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.failureReason = str;
        this.photoGalleryStateMachineAttributes = photoGalleryStateMachineAttributes;
        this.geocodeCorrectionAttributes = geocodeCorrectionAttributes;
    }

    public /* synthetic */ DisplayGeofenceUiOutput(DisplayGeofenceUiResult displayGeofenceUiResult, String str, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, GeocodeCorrectionAttributes geocodeCorrectionAttributes, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(displayGeofenceUiResult, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : photoGalleryStateMachineAttributes, (i2 & 8) != 0 ? null : geocodeCorrectionAttributes);
    }

    public static /* synthetic */ DisplayGeofenceUiOutput copy$default(DisplayGeofenceUiOutput displayGeofenceUiOutput, DisplayGeofenceUiResult displayGeofenceUiResult, String str, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, GeocodeCorrectionAttributes geocodeCorrectionAttributes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            displayGeofenceUiResult = displayGeofenceUiOutput.result;
        }
        if ((i2 & 2) != 0) {
            str = displayGeofenceUiOutput.failureReason;
        }
        if ((i2 & 4) != 0) {
            photoGalleryStateMachineAttributes = displayGeofenceUiOutput.photoGalleryStateMachineAttributes;
        }
        if ((i2 & 8) != 0) {
            geocodeCorrectionAttributes = displayGeofenceUiOutput.geocodeCorrectionAttributes;
        }
        return displayGeofenceUiOutput.copy(displayGeofenceUiResult, str, photoGalleryStateMachineAttributes, geocodeCorrectionAttributes);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final DisplayGeofenceUiResult getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final PhotoGalleryStateMachineAttributes getPhotoGalleryStateMachineAttributes() {
        return this.photoGalleryStateMachineAttributes;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidStandardDelivery_release, reason: from getter */
    public final GeocodeCorrectionAttributes getGeocodeCorrectionAttributes() {
        return this.geocodeCorrectionAttributes;
    }

    public final DisplayGeofenceUiOutput copy(DisplayGeofenceUiResult result, String failureReason, PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes, GeocodeCorrectionAttributes geocodeCorrectionAttributes) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new DisplayGeofenceUiOutput(result, failureReason, photoGalleryStateMachineAttributes, geocodeCorrectionAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayGeofenceUiOutput)) {
            return false;
        }
        DisplayGeofenceUiOutput displayGeofenceUiOutput = (DisplayGeofenceUiOutput) other;
        return this.result == displayGeofenceUiOutput.result && Intrinsics.areEqual(this.failureReason, displayGeofenceUiOutput.failureReason) && Intrinsics.areEqual(this.photoGalleryStateMachineAttributes, displayGeofenceUiOutput.photoGalleryStateMachineAttributes) && Intrinsics.areEqual(this.geocodeCorrectionAttributes, displayGeofenceUiOutput.geocodeCorrectionAttributes);
    }

    public final String getFailureReason$RabbitAndroidStandardDelivery_release() {
        return this.failureReason;
    }

    public final GeocodeCorrectionAttributes getGeocodeCorrectionAttributes$RabbitAndroidStandardDelivery_release() {
        return this.geocodeCorrectionAttributes;
    }

    public final PhotoGalleryStateMachineAttributes getPhotoGalleryStateMachineAttributes$RabbitAndroidStandardDelivery_release() {
        return this.photoGalleryStateMachineAttributes;
    }

    public final DisplayGeofenceUiResult getResult$RabbitAndroidStandardDelivery_release() {
        return this.result;
    }

    public int hashCode() {
        int iHashCode = this.result.hashCode() * 31;
        String str = this.failureReason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PhotoGalleryStateMachineAttributes photoGalleryStateMachineAttributes = this.photoGalleryStateMachineAttributes;
        int iHashCode3 = (iHashCode2 + (photoGalleryStateMachineAttributes == null ? 0 : photoGalleryStateMachineAttributes.hashCode())) * 31;
        GeocodeCorrectionAttributes geocodeCorrectionAttributes = this.geocodeCorrectionAttributes;
        return iHashCode3 + (geocodeCorrectionAttributes != null ? geocodeCorrectionAttributes.hashCode() : 0);
    }

    public String toString() {
        return "DisplayGeofenceUiOutput(result=" + this.result + ", failureReason=" + this.failureReason + ", photoGalleryStateMachineAttributes=" + this.photoGalleryStateMachineAttributes + ", geocodeCorrectionAttributes=" + this.geocodeCorrectionAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
