package com.amazon.maps.visualnav.camera;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CameraZoomTiltConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/amazon/maps/visualnav/camera/CameraZoomTiltConfig;", "", "defaultZoom", "", "defaultTilt", "speedThresholdMps", "minDistanceToZoomOut", "distanceToZoomIn", "zoomInMultiplier", "minZoom", "maxZoom", "tiltNearManeuver", "tiltAtSpeed", "speedAverageWindow", "", "<init>", "(DDDDDDDDDDI)V", "getDefaultZoom", "()D", "getDefaultTilt", "getSpeedThresholdMps", "getMinDistanceToZoomOut", "getDistanceToZoomIn", "getZoomInMultiplier", "getMinZoom", "getMaxZoom", "getTiltNearManeuver", "getTiltAtSpeed", "getSpeedAverageWindow", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CameraZoomTiltConfig {
    private final double defaultTilt;
    private final double defaultZoom;
    private final double distanceToZoomIn;
    private final double maxZoom;
    private final double minDistanceToZoomOut;
    private final double minZoom;
    private final int speedAverageWindow;
    private final double speedThresholdMps;
    private final double tiltAtSpeed;
    private final double tiltNearManeuver;
    private final double zoomInMultiplier;

    public CameraZoomTiltConfig() {
        this(0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 2047, null);
    }

    public CameraZoomTiltConfig(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, int i2) {
        this.defaultZoom = d2;
        this.defaultTilt = d3;
        this.speedThresholdMps = d4;
        this.minDistanceToZoomOut = d5;
        this.distanceToZoomIn = d6;
        this.zoomInMultiplier = d7;
        this.minZoom = d8;
        this.maxZoom = d9;
        this.tiltNearManeuver = d10;
        this.tiltAtSpeed = d11;
        this.speedAverageWindow = i2;
    }

    public /* synthetic */ CameraZoomTiltConfig(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 15.5d : d2, (i3 & 2) != 0 ? 45.0d : d3, (i3 & 4) != 0 ? 17.5d : d4, (i3 & 8) != 0 ? 150.0d : d5, (i3 & 16) != 0 ? 125.0d : d6, (i3 & 32) != 0 ? 1.06d : d7, (i3 & 64) != 0 ? 13.5d : d8, (i3 & 128) != 0 ? 16.75d : d9, (i3 & 256) != 0 ? 35.0d : d10, (i3 & 512) != 0 ? 50.0d : d11, (i3 & 1024) != 0 ? 5 : i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getDefaultZoom() {
        return this.defaultZoom;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getTiltAtSpeed() {
        return this.tiltAtSpeed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSpeedAverageWindow() {
        return this.speedAverageWindow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDefaultTilt() {
        return this.defaultTilt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSpeedThresholdMps() {
        return this.speedThresholdMps;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getMinDistanceToZoomOut() {
        return this.minDistanceToZoomOut;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getDistanceToZoomIn() {
        return this.distanceToZoomIn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getZoomInMultiplier() {
        return this.zoomInMultiplier;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getMinZoom() {
        return this.minZoom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getMaxZoom() {
        return this.maxZoom;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getTiltNearManeuver() {
        return this.tiltNearManeuver;
    }

    public final CameraZoomTiltConfig copy(double defaultZoom, double defaultTilt, double speedThresholdMps, double minDistanceToZoomOut, double distanceToZoomIn, double zoomInMultiplier, double minZoom, double maxZoom, double tiltNearManeuver, double tiltAtSpeed, int speedAverageWindow) {
        return new CameraZoomTiltConfig(defaultZoom, defaultTilt, speedThresholdMps, minDistanceToZoomOut, distanceToZoomIn, zoomInMultiplier, minZoom, maxZoom, tiltNearManeuver, tiltAtSpeed, speedAverageWindow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraZoomTiltConfig)) {
            return false;
        }
        CameraZoomTiltConfig cameraZoomTiltConfig = (CameraZoomTiltConfig) other;
        return Double.compare(this.defaultZoom, cameraZoomTiltConfig.defaultZoom) == 0 && Double.compare(this.defaultTilt, cameraZoomTiltConfig.defaultTilt) == 0 && Double.compare(this.speedThresholdMps, cameraZoomTiltConfig.speedThresholdMps) == 0 && Double.compare(this.minDistanceToZoomOut, cameraZoomTiltConfig.minDistanceToZoomOut) == 0 && Double.compare(this.distanceToZoomIn, cameraZoomTiltConfig.distanceToZoomIn) == 0 && Double.compare(this.zoomInMultiplier, cameraZoomTiltConfig.zoomInMultiplier) == 0 && Double.compare(this.minZoom, cameraZoomTiltConfig.minZoom) == 0 && Double.compare(this.maxZoom, cameraZoomTiltConfig.maxZoom) == 0 && Double.compare(this.tiltNearManeuver, cameraZoomTiltConfig.tiltNearManeuver) == 0 && Double.compare(this.tiltAtSpeed, cameraZoomTiltConfig.tiltAtSpeed) == 0 && this.speedAverageWindow == cameraZoomTiltConfig.speedAverageWindow;
    }

    public final double getDefaultTilt() {
        return this.defaultTilt;
    }

    public final double getDefaultZoom() {
        return this.defaultZoom;
    }

    public final double getDistanceToZoomIn() {
        return this.distanceToZoomIn;
    }

    public final double getMaxZoom() {
        return this.maxZoom;
    }

    public final double getMinDistanceToZoomOut() {
        return this.minDistanceToZoomOut;
    }

    public final double getMinZoom() {
        return this.minZoom;
    }

    public final int getSpeedAverageWindow() {
        return this.speedAverageWindow;
    }

    public final double getSpeedThresholdMps() {
        return this.speedThresholdMps;
    }

    public final double getTiltAtSpeed() {
        return this.tiltAtSpeed;
    }

    public final double getTiltNearManeuver() {
        return this.tiltNearManeuver;
    }

    public final double getZoomInMultiplier() {
        return this.zoomInMultiplier;
    }

    public int hashCode() {
        return Integer.hashCode(this.speedAverageWindow) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.tiltAtSpeed, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.tiltNearManeuver, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.maxZoom, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.minZoom, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.zoomInMultiplier, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.distanceToZoomIn, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.minDistanceToZoomOut, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.speedThresholdMps, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.defaultTilt, Double.hashCode(this.defaultZoom) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        double d2 = this.defaultZoom;
        double d3 = this.defaultTilt;
        double d4 = this.speedThresholdMps;
        double d5 = this.minDistanceToZoomOut;
        double d6 = this.distanceToZoomIn;
        double d7 = this.zoomInMultiplier;
        double d8 = this.minZoom;
        double d9 = this.maxZoom;
        double d10 = this.tiltNearManeuver;
        double d11 = this.tiltAtSpeed;
        int i2 = this.speedAverageWindow;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "CameraZoomTiltConfig(defaultZoom=", ", defaultTilt=");
        sbM.append(d3);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d4, ", speedThresholdMps=", ", minDistanceToZoomOut=", sbM);
        sbM.append(d5);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d6, ", distanceToZoomIn=", ", zoomInMultiplier=", sbM);
        sbM.append(d7);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d8, ", minZoom=", ", maxZoom=", sbM);
        sbM.append(d9);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d10, ", tiltNearManeuver=", ", tiltAtSpeed=", sbM);
        sbM.append(d11);
        sbM.append(", speedAverageWindow=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
