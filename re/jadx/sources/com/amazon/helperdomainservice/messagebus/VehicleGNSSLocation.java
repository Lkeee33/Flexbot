package com.amazon.helperdomainservice.messagebus;

import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleGNSSLocation.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\bU\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0005\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003¢\u0006\u0002\u0010\"J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\fHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\fHÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\fHÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J«\u0002\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u0003HÆ\u0001J\u0013\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010d\u001a\u00020\u0005HÖ\u0001J\t\u0010e\u001a\u00020fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010$R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010&R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010&R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010$R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010$R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010$R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010$R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010$¨\u0006g"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/VehicleGNSSLocation;", "", "age", "", "error", "", "heading", "headingStd", ConfigurationConstants.AttrKeys.mode, "pitch", "pitchStd", "posX", "", "posXStd", "posY", "posYStd", "posZ", "posZStd", "roll", "rollStd", "timeDay", "timeHour", "timeMin", "timeMonth", "timeMs", "timeSec", "timeSystem", "timeYear", "velX", "velXStd", "velY", "velYStd", "velZ", "velZStd", "(FIFFIFFDFDFDFFFIIIIIIIIFFFFFF)V", "getAge", "()F", "getError", "()I", "getHeading", "getHeadingStd", "getMode", "getPitch", "getPitchStd", "getPosX", "()D", "getPosXStd", "getPosY", "getPosYStd", "getPosZ", "getPosZStd", "getRoll", "getRollStd", "getTimeDay", "getTimeHour", "getTimeMin", "getTimeMonth", "getTimeMs", "getTimeSec", "getTimeSystem", "getTimeYear", "getVelX", "getVelXStd", "getVelY", "getVelYStd", "getVelZ", "getVelZStd", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class VehicleGNSSLocation {
    private final float age;
    private final int error;
    private final float heading;
    private final float headingStd;
    private final int mode;
    private final float pitch;
    private final float pitchStd;
    private final double posX;
    private final float posXStd;
    private final double posY;
    private final float posYStd;
    private final double posZ;
    private final float posZStd;
    private final float roll;
    private final float rollStd;
    private final int timeDay;
    private final int timeHour;
    private final int timeMin;
    private final int timeMonth;
    private final int timeMs;
    private final int timeSec;
    private final int timeSystem;
    private final int timeYear;
    private final float velX;
    private final float velXStd;
    private final float velY;
    private final float velYStd;
    private final float velZ;
    private final float velZStd;

    public VehicleGNSSLocation(float f2, int i2, float f3, float f4, int i3, float f5, float f6, double d2, float f7, double d3, float f8, double d4, float f9, float f10, float f11, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.age = f2;
        this.error = i2;
        this.heading = f3;
        this.headingStd = f4;
        this.mode = i3;
        this.pitch = f5;
        this.pitchStd = f6;
        this.posX = d2;
        this.posXStd = f7;
        this.posY = d3;
        this.posYStd = f8;
        this.posZ = d4;
        this.posZStd = f9;
        this.roll = f10;
        this.rollStd = f11;
        this.timeDay = i4;
        this.timeHour = i5;
        this.timeMin = i6;
        this.timeMonth = i7;
        this.timeMs = i8;
        this.timeSec = i9;
        this.timeSystem = i10;
        this.timeYear = i11;
        this.velX = f12;
        this.velXStd = f13;
        this.velY = f14;
        this.velYStd = f15;
        this.velZ = f16;
        this.velZStd = f17;
    }

    public static /* synthetic */ VehicleGNSSLocation copy$default(VehicleGNSSLocation vehicleGNSSLocation, float f2, int i2, float f3, float f4, int i3, float f5, float f6, double d2, float f7, double d3, float f8, double d4, float f9, float f10, float f11, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f12, float f13, float f14, float f15, float f16, float f17, int i12, Object obj) {
        float f18;
        float f19;
        float f20 = (i12 & 1) != 0 ? vehicleGNSSLocation.age : f2;
        int i13 = (i12 & 2) != 0 ? vehicleGNSSLocation.error : i2;
        float f21 = (i12 & 4) != 0 ? vehicleGNSSLocation.heading : f3;
        float f22 = (i12 & 8) != 0 ? vehicleGNSSLocation.headingStd : f4;
        int i14 = (i12 & 16) != 0 ? vehicleGNSSLocation.mode : i3;
        float f23 = (i12 & 32) != 0 ? vehicleGNSSLocation.pitch : f5;
        float f24 = (i12 & 64) != 0 ? vehicleGNSSLocation.pitchStd : f6;
        double d5 = (i12 & 128) != 0 ? vehicleGNSSLocation.posX : d2;
        float f25 = (i12 & 256) != 0 ? vehicleGNSSLocation.posXStd : f7;
        double d6 = (i12 & 512) != 0 ? vehicleGNSSLocation.posY : d3;
        float f26 = (i12 & 1024) != 0 ? vehicleGNSSLocation.posYStd : f8;
        float f27 = f20;
        int i15 = i13;
        double d7 = (i12 & 2048) != 0 ? vehicleGNSSLocation.posZ : d4;
        float f28 = (i12 & 4096) != 0 ? vehicleGNSSLocation.posZStd : f9;
        double d8 = d7;
        float f29 = (i12 & 8192) != 0 ? vehicleGNSSLocation.roll : f10;
        float f30 = (i12 & 16384) != 0 ? vehicleGNSSLocation.rollStd : f11;
        int i16 = (i12 & 32768) != 0 ? vehicleGNSSLocation.timeDay : i4;
        int i17 = (i12 & 65536) != 0 ? vehicleGNSSLocation.timeHour : i5;
        int i18 = (i12 & 131072) != 0 ? vehicleGNSSLocation.timeMin : i6;
        int i19 = (i12 & 262144) != 0 ? vehicleGNSSLocation.timeMonth : i7;
        int i20 = (i12 & 524288) != 0 ? vehicleGNSSLocation.timeMs : i8;
        int i21 = (i12 & 1048576) != 0 ? vehicleGNSSLocation.timeSec : i9;
        int i22 = (i12 & 2097152) != 0 ? vehicleGNSSLocation.timeSystem : i10;
        int i23 = (i12 & 4194304) != 0 ? vehicleGNSSLocation.timeYear : i11;
        float f31 = (i12 & 8388608) != 0 ? vehicleGNSSLocation.velX : f12;
        float f32 = (i12 & 16777216) != 0 ? vehicleGNSSLocation.velXStd : f13;
        float f33 = (i12 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vehicleGNSSLocation.velY : f14;
        float f34 = (i12 & 67108864) != 0 ? vehicleGNSSLocation.velYStd : f15;
        float f35 = (i12 & 134217728) != 0 ? vehicleGNSSLocation.velZ : f16;
        if ((i12 & 268435456) != 0) {
            f19 = f35;
            f18 = vehicleGNSSLocation.velZStd;
        } else {
            f18 = f17;
            f19 = f35;
        }
        return vehicleGNSSLocation.copy(f27, i15, f21, f22, i14, f23, f24, d5, f25, d6, f26, d8, f28, f29, f30, i16, i17, i18, i19, i20, i21, i22, i23, f31, f32, f33, f34, f19, f18);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getAge() {
        return this.age;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getPosY() {
        return this.posY;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getPosYStd() {
        return this.posYStd;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getPosZ() {
        return this.posZ;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getPosZStd() {
        return this.posZStd;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getRoll() {
        return this.roll;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final float getRollStd() {
        return this.rollStd;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getTimeDay() {
        return this.timeDay;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getTimeHour() {
        return this.timeHour;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getTimeMin() {
        return this.timeMin;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getTimeMonth() {
        return this.timeMonth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getTimeMs() {
        return this.timeMs;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getTimeSec() {
        return this.timeSec;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getTimeSystem() {
        return this.timeSystem;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getTimeYear() {
        return this.timeYear;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final float getVelX() {
        return this.velX;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final float getVelXStd() {
        return this.velXStd;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final float getVelY() {
        return this.velY;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final float getVelYStd() {
        return this.velYStd;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final float getVelZ() {
        return this.velZ;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final float getVelZStd() {
        return this.velZStd;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getHeadingStd() {
        return this.headingStd;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getPitch() {
        return this.pitch;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getPitchStd() {
        return this.pitchStd;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getPosX() {
        return this.posX;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getPosXStd() {
        return this.posXStd;
    }

    public final VehicleGNSSLocation copy(float age, int error, float heading, float headingStd, int mode, float pitch, float pitchStd, double posX, float posXStd, double posY, float posYStd, double posZ, float posZStd, float roll, float rollStd, int timeDay, int timeHour, int timeMin, int timeMonth, int timeMs, int timeSec, int timeSystem, int timeYear, float velX, float velXStd, float velY, float velYStd, float velZ, float velZStd) {
        return new VehicleGNSSLocation(age, error, heading, headingStd, mode, pitch, pitchStd, posX, posXStd, posY, posYStd, posZ, posZStd, roll, rollStd, timeDay, timeHour, timeMin, timeMonth, timeMs, timeSec, timeSystem, timeYear, velX, velXStd, velY, velYStd, velZ, velZStd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleGNSSLocation)) {
            return false;
        }
        VehicleGNSSLocation vehicleGNSSLocation = (VehicleGNSSLocation) other;
        return Float.compare(this.age, vehicleGNSSLocation.age) == 0 && this.error == vehicleGNSSLocation.error && Float.compare(this.heading, vehicleGNSSLocation.heading) == 0 && Float.compare(this.headingStd, vehicleGNSSLocation.headingStd) == 0 && this.mode == vehicleGNSSLocation.mode && Float.compare(this.pitch, vehicleGNSSLocation.pitch) == 0 && Float.compare(this.pitchStd, vehicleGNSSLocation.pitchStd) == 0 && Double.compare(this.posX, vehicleGNSSLocation.posX) == 0 && Float.compare(this.posXStd, vehicleGNSSLocation.posXStd) == 0 && Double.compare(this.posY, vehicleGNSSLocation.posY) == 0 && Float.compare(this.posYStd, vehicleGNSSLocation.posYStd) == 0 && Double.compare(this.posZ, vehicleGNSSLocation.posZ) == 0 && Float.compare(this.posZStd, vehicleGNSSLocation.posZStd) == 0 && Float.compare(this.roll, vehicleGNSSLocation.roll) == 0 && Float.compare(this.rollStd, vehicleGNSSLocation.rollStd) == 0 && this.timeDay == vehicleGNSSLocation.timeDay && this.timeHour == vehicleGNSSLocation.timeHour && this.timeMin == vehicleGNSSLocation.timeMin && this.timeMonth == vehicleGNSSLocation.timeMonth && this.timeMs == vehicleGNSSLocation.timeMs && this.timeSec == vehicleGNSSLocation.timeSec && this.timeSystem == vehicleGNSSLocation.timeSystem && this.timeYear == vehicleGNSSLocation.timeYear && Float.compare(this.velX, vehicleGNSSLocation.velX) == 0 && Float.compare(this.velXStd, vehicleGNSSLocation.velXStd) == 0 && Float.compare(this.velY, vehicleGNSSLocation.velY) == 0 && Float.compare(this.velYStd, vehicleGNSSLocation.velYStd) == 0 && Float.compare(this.velZ, vehicleGNSSLocation.velZ) == 0 && Float.compare(this.velZStd, vehicleGNSSLocation.velZStd) == 0;
    }

    public final float getAge() {
        return this.age;
    }

    public final int getError() {
        return this.error;
    }

    public final float getHeading() {
        return this.heading;
    }

    public final float getHeadingStd() {
        return this.headingStd;
    }

    public final int getMode() {
        return this.mode;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final float getPitchStd() {
        return this.pitchStd;
    }

    public final double getPosX() {
        return this.posX;
    }

    public final float getPosXStd() {
        return this.posXStd;
    }

    public final double getPosY() {
        return this.posY;
    }

    public final float getPosYStd() {
        return this.posYStd;
    }

    public final double getPosZ() {
        return this.posZ;
    }

    public final float getPosZStd() {
        return this.posZStd;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final float getRollStd() {
        return this.rollStd;
    }

    public final int getTimeDay() {
        return this.timeDay;
    }

    public final int getTimeHour() {
        return this.timeHour;
    }

    public final int getTimeMin() {
        return this.timeMin;
    }

    public final int getTimeMonth() {
        return this.timeMonth;
    }

    public final int getTimeMs() {
        return this.timeMs;
    }

    public final int getTimeSec() {
        return this.timeSec;
    }

    public final int getTimeSystem() {
        return this.timeSystem;
    }

    public final int getTimeYear() {
        return this.timeYear;
    }

    public final float getVelX() {
        return this.velX;
    }

    public final float getVelXStd() {
        return this.velXStd;
    }

    public final float getVelY() {
        return this.velY;
    }

    public final float getVelYStd() {
        return this.velYStd;
    }

    public final float getVelZ() {
        return this.velZ;
    }

    public final float getVelZStd() {
        return this.velZStd;
    }

    public int hashCode() {
        return Float.hashCode(this.velZStd) + MetricSchema$$ExternalSyntheticOutline1.m(this.velZ, MetricSchema$$ExternalSyntheticOutline1.m(this.velYStd, MetricSchema$$ExternalSyntheticOutline1.m(this.velY, MetricSchema$$ExternalSyntheticOutline1.m(this.velXStd, MetricSchema$$ExternalSyntheticOutline1.m(this.velX, F$$ExternalSyntheticOutline0.m(this.timeYear, F$$ExternalSyntheticOutline0.m(this.timeSystem, F$$ExternalSyntheticOutline0.m(this.timeSec, F$$ExternalSyntheticOutline0.m(this.timeMs, F$$ExternalSyntheticOutline0.m(this.timeMonth, F$$ExternalSyntheticOutline0.m(this.timeMin, F$$ExternalSyntheticOutline0.m(this.timeHour, F$$ExternalSyntheticOutline0.m(this.timeDay, MetricSchema$$ExternalSyntheticOutline1.m(this.rollStd, MetricSchema$$ExternalSyntheticOutline1.m(this.roll, MetricSchema$$ExternalSyntheticOutline1.m(this.posZStd, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.posZ, MetricSchema$$ExternalSyntheticOutline1.m(this.posYStd, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.posY, MetricSchema$$ExternalSyntheticOutline1.m(this.posXStd, ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.posX, MetricSchema$$ExternalSyntheticOutline1.m(this.pitchStd, MetricSchema$$ExternalSyntheticOutline1.m(this.pitch, F$$ExternalSyntheticOutline0.m(this.mode, MetricSchema$$ExternalSyntheticOutline1.m(this.headingStd, MetricSchema$$ExternalSyntheticOutline1.m(this.heading, F$$ExternalSyntheticOutline0.m(this.error, Float.hashCode(this.age) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VehicleGNSSLocation(age=");
        sb.append(this.age);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", heading=");
        sb.append(this.heading);
        sb.append(", headingStd=");
        sb.append(this.headingStd);
        sb.append(", mode=");
        sb.append(this.mode);
        sb.append(", pitch=");
        sb.append(this.pitch);
        sb.append(", pitchStd=");
        sb.append(this.pitchStd);
        sb.append(", posX=");
        sb.append(this.posX);
        sb.append(", posXStd=");
        sb.append(this.posXStd);
        sb.append(", posY=");
        sb.append(this.posY);
        sb.append(", posYStd=");
        sb.append(this.posYStd);
        sb.append(", posZ=");
        sb.append(this.posZ);
        sb.append(", posZStd=");
        sb.append(this.posZStd);
        sb.append(", roll=");
        sb.append(this.roll);
        sb.append(", rollStd=");
        sb.append(this.rollStd);
        sb.append(", timeDay=");
        sb.append(this.timeDay);
        sb.append(", timeHour=");
        sb.append(this.timeHour);
        sb.append(", timeMin=");
        sb.append(this.timeMin);
        sb.append(", timeMonth=");
        sb.append(this.timeMonth);
        sb.append(", timeMs=");
        sb.append(this.timeMs);
        sb.append(", timeSec=");
        sb.append(this.timeSec);
        sb.append(", timeSystem=");
        sb.append(this.timeSystem);
        sb.append(", timeYear=");
        sb.append(this.timeYear);
        sb.append(", velX=");
        sb.append(this.velX);
        sb.append(", velXStd=");
        sb.append(this.velXStd);
        sb.append(", velY=");
        sb.append(this.velY);
        sb.append(", velYStd=");
        sb.append(this.velYStd);
        sb.append(", velZ=");
        sb.append(this.velZ);
        sb.append(", velZStd=");
        return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, this.velZStd);
    }
}
