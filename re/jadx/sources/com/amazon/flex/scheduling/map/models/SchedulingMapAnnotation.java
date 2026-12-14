package com.amazon.flex.scheduling.map.models;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.bivis.middleware.dto.Geocode$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingMapAnnotation.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "", "annotationId", "", "selectedDrawableResourceId", "", "unselectedDrawableResourceId", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;IIDD)V", "getAnnotationId", "()Ljava/lang/String;", "getSelectedDrawableResourceId", "()I", "getUnselectedDrawableResourceId", "getLatitude", "()D", "getLongitude", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SchedulingMapAnnotation {
    public static final int $stable = 0;
    private final String annotationId;
    private final double latitude;
    private final double longitude;
    private final int selectedDrawableResourceId;
    private final int unselectedDrawableResourceId;

    public SchedulingMapAnnotation(String annotationId, int i2, int i3, double d2, double d3) {
        Intrinsics.checkNotNullParameter(annotationId, "annotationId");
        this.annotationId = annotationId;
        this.selectedDrawableResourceId = i2;
        this.unselectedDrawableResourceId = i3;
        this.latitude = d2;
        this.longitude = d3;
    }

    public static /* synthetic */ SchedulingMapAnnotation copy$default(SchedulingMapAnnotation schedulingMapAnnotation, String str, int i2, int i3, double d2, double d3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = schedulingMapAnnotation.annotationId;
        }
        if ((i4 & 2) != 0) {
            i2 = schedulingMapAnnotation.selectedDrawableResourceId;
        }
        if ((i4 & 4) != 0) {
            i3 = schedulingMapAnnotation.unselectedDrawableResourceId;
        }
        if ((i4 & 8) != 0) {
            d2 = schedulingMapAnnotation.latitude;
        }
        if ((i4 & 16) != 0) {
            d3 = schedulingMapAnnotation.longitude;
        }
        double d4 = d3;
        int i5 = i3;
        return schedulingMapAnnotation.copy(str, i2, i5, d2, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAnnotationId() {
        return this.annotationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSelectedDrawableResourceId() {
        return this.selectedDrawableResourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUnselectedDrawableResourceId() {
        return this.unselectedDrawableResourceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final SchedulingMapAnnotation copy(String annotationId, int selectedDrawableResourceId, int unselectedDrawableResourceId, double latitude, double longitude) {
        Intrinsics.checkNotNullParameter(annotationId, "annotationId");
        return new SchedulingMapAnnotation(annotationId, selectedDrawableResourceId, unselectedDrawableResourceId, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchedulingMapAnnotation)) {
            return false;
        }
        SchedulingMapAnnotation schedulingMapAnnotation = (SchedulingMapAnnotation) other;
        return Intrinsics.areEqual(this.annotationId, schedulingMapAnnotation.annotationId) && this.selectedDrawableResourceId == schedulingMapAnnotation.selectedDrawableResourceId && this.unselectedDrawableResourceId == schedulingMapAnnotation.unselectedDrawableResourceId && Double.compare(this.latitude, schedulingMapAnnotation.latitude) == 0 && Double.compare(this.longitude, schedulingMapAnnotation.longitude) == 0;
    }

    public final String getAnnotationId() {
        return this.annotationId;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final int getSelectedDrawableResourceId() {
        return this.selectedDrawableResourceId;
    }

    public final int getUnselectedDrawableResourceId() {
        return this.unselectedDrawableResourceId;
    }

    public int hashCode() {
        return Double.hashCode(this.longitude) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.latitude, F$$ExternalSyntheticOutline0.m(this.unselectedDrawableResourceId, F$$ExternalSyntheticOutline0.m(this.selectedDrawableResourceId, this.annotationId.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        String str = this.annotationId;
        int i2 = this.selectedDrawableResourceId;
        int i3 = this.unselectedDrawableResourceId;
        double d2 = this.latitude;
        double d3 = this.longitude;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "SchedulingMapAnnotation(annotationId=", str, ", selectedDrawableResourceId=", ", unselectedDrawableResourceId=");
        sbM.append(i3);
        sbM.append(", latitude=");
        sbM.append(d2);
        return Geocode$$ExternalSyntheticOutline0.m(d3, ", longitude=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
