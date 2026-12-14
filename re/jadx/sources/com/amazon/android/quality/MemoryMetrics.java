package com.amazon.android.quality;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: MemoryMetrics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0016J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0014\u00101\u001a\u0002022\b\u0010!\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00068"}, d2 = {"Lcom/amazon/android/quality/MemoryMetrics;", "Lcom/amazon/android/quality/QualityMetrics;", "totalDeviceMem", "", "freeDeviceMem", "maxJVMMem", "totalJVMMem", "freeJVMMem", "totalNativeHeap", "freeNativeHeap", "allocatedNativeHeap", "nativeHeapPss", "javaHeapUsage", "totalAppPss", "codeUsage", "systemUsage", "<init>", "(JJJJJJJJJJJJJ)V", "getTotalDeviceMem", "()J", "getFreeDeviceMem", "getMaxJVMMem", "getTotalJVMMem", "getFreeJVMMem", "getTotalNativeHeap", "getFreeNativeHeap", "getAllocatedNativeHeap", "getNativeHeapPss", "getJavaHeapUsage", "getTotalAppPss", "getCodeUsage", "getSystemUsage", "sum", "other", "max", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "", "hashCode", "", "toString", "", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MemoryMetrics implements QualityMetrics<MemoryMetrics> {
    private final long allocatedNativeHeap;
    private final long codeUsage;
    private final long freeDeviceMem;
    private final long freeJVMMem;
    private final long freeNativeHeap;
    private final long javaHeapUsage;
    private final long maxJVMMem;
    private final long nativeHeapPss;
    private final long systemUsage;
    private final long totalAppPss;
    private final long totalDeviceMem;
    private final long totalJVMMem;
    private final long totalNativeHeap;

    public MemoryMetrics(long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
        this.totalDeviceMem = j2;
        this.freeDeviceMem = j3;
        this.maxJVMMem = j4;
        this.totalJVMMem = j5;
        this.freeJVMMem = j6;
        this.totalNativeHeap = j7;
        this.freeNativeHeap = j8;
        this.allocatedNativeHeap = j9;
        this.nativeHeapPss = j10;
        this.javaHeapUsage = j11;
        this.totalAppPss = j12;
        this.codeUsage = j13;
        this.systemUsage = j14;
    }

    public static /* synthetic */ MemoryMetrics copy$default(MemoryMetrics memoryMetrics, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, int i2, Object obj) {
        long j15;
        long j16;
        long j17 = (i2 & 1) != 0 ? memoryMetrics.totalDeviceMem : j2;
        long j18 = (i2 & 2) != 0 ? memoryMetrics.freeDeviceMem : j3;
        long j19 = (i2 & 4) != 0 ? memoryMetrics.maxJVMMem : j4;
        long j20 = (i2 & 8) != 0 ? memoryMetrics.totalJVMMem : j5;
        long j21 = (i2 & 16) != 0 ? memoryMetrics.freeJVMMem : j6;
        long j22 = (i2 & 32) != 0 ? memoryMetrics.totalNativeHeap : j7;
        long j23 = (i2 & 64) != 0 ? memoryMetrics.freeNativeHeap : j8;
        long j24 = j17;
        long j25 = (i2 & 128) != 0 ? memoryMetrics.allocatedNativeHeap : j9;
        long j26 = (i2 & 256) != 0 ? memoryMetrics.nativeHeapPss : j10;
        long j27 = (i2 & 512) != 0 ? memoryMetrics.javaHeapUsage : j11;
        long j28 = (i2 & 1024) != 0 ? memoryMetrics.totalAppPss : j12;
        long j29 = (i2 & 2048) != 0 ? memoryMetrics.codeUsage : j13;
        if ((i2 & 4096) != 0) {
            j16 = j29;
            j15 = memoryMetrics.systemUsage;
        } else {
            j15 = j14;
            j16 = j29;
        }
        return memoryMetrics.copy(j24, j18, j19, j20, j21, j22, j23, j25, j26, j27, j28, j16, j15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTotalDeviceMem() {
        return this.totalDeviceMem;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getJavaHeapUsage() {
        return this.javaHeapUsage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getTotalAppPss() {
        return this.totalAppPss;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getCodeUsage() {
        return this.codeUsage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getSystemUsage() {
        return this.systemUsage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFreeDeviceMem() {
        return this.freeDeviceMem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMaxJVMMem() {
        return this.maxJVMMem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTotalJVMMem() {
        return this.totalJVMMem;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getFreeJVMMem() {
        return this.freeJVMMem;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTotalNativeHeap() {
        return this.totalNativeHeap;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getFreeNativeHeap() {
        return this.freeNativeHeap;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getAllocatedNativeHeap() {
        return this.allocatedNativeHeap;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getNativeHeapPss() {
        return this.nativeHeapPss;
    }

    public final MemoryMetrics copy(long totalDeviceMem, long freeDeviceMem, long maxJVMMem, long totalJVMMem, long freeJVMMem, long totalNativeHeap, long freeNativeHeap, long allocatedNativeHeap, long nativeHeapPss, long javaHeapUsage, long totalAppPss, long codeUsage, long systemUsage) {
        return new MemoryMetrics(totalDeviceMem, freeDeviceMem, maxJVMMem, totalJVMMem, freeJVMMem, totalNativeHeap, freeNativeHeap, allocatedNativeHeap, nativeHeapPss, javaHeapUsage, totalAppPss, codeUsage, systemUsage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryMetrics)) {
            return false;
        }
        MemoryMetrics memoryMetrics = (MemoryMetrics) other;
        return this.totalDeviceMem == memoryMetrics.totalDeviceMem && this.freeDeviceMem == memoryMetrics.freeDeviceMem && this.maxJVMMem == memoryMetrics.maxJVMMem && this.totalJVMMem == memoryMetrics.totalJVMMem && this.freeJVMMem == memoryMetrics.freeJVMMem && this.totalNativeHeap == memoryMetrics.totalNativeHeap && this.freeNativeHeap == memoryMetrics.freeNativeHeap && this.allocatedNativeHeap == memoryMetrics.allocatedNativeHeap && this.nativeHeapPss == memoryMetrics.nativeHeapPss && this.javaHeapUsage == memoryMetrics.javaHeapUsage && this.totalAppPss == memoryMetrics.totalAppPss && this.codeUsage == memoryMetrics.codeUsage && this.systemUsage == memoryMetrics.systemUsage;
    }

    public final long getAllocatedNativeHeap() {
        return this.allocatedNativeHeap;
    }

    public final long getCodeUsage() {
        return this.codeUsage;
    }

    public final long getFreeDeviceMem() {
        return this.freeDeviceMem;
    }

    public final long getFreeJVMMem() {
        return this.freeJVMMem;
    }

    public final long getFreeNativeHeap() {
        return this.freeNativeHeap;
    }

    public final long getJavaHeapUsage() {
        return this.javaHeapUsage;
    }

    public final long getMaxJVMMem() {
        return this.maxJVMMem;
    }

    public final long getNativeHeapPss() {
        return this.nativeHeapPss;
    }

    public final long getSystemUsage() {
        return this.systemUsage;
    }

    public final long getTotalAppPss() {
        return this.totalAppPss;
    }

    public final long getTotalDeviceMem() {
        return this.totalDeviceMem;
    }

    public final long getTotalJVMMem() {
        return this.totalJVMMem;
    }

    public final long getTotalNativeHeap() {
        return this.totalNativeHeap;
    }

    public int hashCode() {
        return Long.hashCode(this.systemUsage) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(Long.hashCode(this.totalDeviceMem) * 31, 31, this.freeDeviceMem), 31, this.maxJVMMem), 31, this.totalJVMMem), 31, this.freeJVMMem), 31, this.totalNativeHeap), 31, this.freeNativeHeap), 31, this.allocatedNativeHeap), 31, this.nativeHeapPss), 31, this.javaHeapUsage), 31, this.totalAppPss), 31, this.codeUsage);
    }

    @Override // com.amazon.android.quality.QualityMetrics
    public MemoryMetrics max(MemoryMetrics other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.totalAppPss > other.totalAppPss ? this : other;
    }

    @Override // com.amazon.android.quality.QualityMetrics
    public MemoryMetrics sum(MemoryMetrics other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long j2 = this.totalDeviceMem;
        if (j2 == 0) {
            j2 = other.totalDeviceMem;
        }
        long j3 = this.freeDeviceMem + other.freeDeviceMem;
        long j4 = this.maxJVMMem;
        if (j4 == 0) {
            j4 = other.maxJVMMem;
        }
        return new MemoryMetrics(j2, j3, j4, this.totalJVMMem + other.totalJVMMem, this.freeJVMMem + other.freeJVMMem, this.totalNativeHeap + other.totalNativeHeap, this.freeNativeHeap + other.freeNativeHeap, this.allocatedNativeHeap + other.allocatedNativeHeap, this.nativeHeapPss + other.nativeHeapPss, this.javaHeapUsage + other.javaHeapUsage, this.totalAppPss + other.totalAppPss, this.codeUsage + other.codeUsage, this.systemUsage + other.systemUsage);
    }

    public String toString() {
        long j2 = this.totalDeviceMem;
        long j3 = this.freeDeviceMem;
        long j4 = this.maxJVMMem;
        long j5 = this.totalJVMMem;
        long j6 = this.freeJVMMem;
        long j7 = this.totalNativeHeap;
        long j8 = this.freeNativeHeap;
        long j9 = this.allocatedNativeHeap;
        long j10 = this.nativeHeapPss;
        long j11 = this.javaHeapUsage;
        long j12 = this.totalAppPss;
        long j13 = this.codeUsage;
        long j14 = this.systemUsage;
        StringBuilder sbM = CCMParameters$$ExternalSyntheticOutline0.m(j2, "MemoryMetrics(totalDeviceMem=", ", freeDeviceMem=");
        sbM.append(j3);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j4, ", maxJVMMem=", ", totalJVMMem=", sbM);
        sbM.append(j5);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j6, ", freeJVMMem=", ", totalNativeHeap=", sbM);
        sbM.append(j7);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j8, ", freeNativeHeap=", ", allocatedNativeHeap=", sbM);
        sbM.append(j9);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j10, ", nativeHeapPss=", ", javaHeapUsage=", sbM);
        sbM.append(j11);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j12, ", totalAppPss=", ", codeUsage=", sbM);
        sbM.append(j13);
        return F$$ExternalSyntheticOutline2.m(j14, ", systemUsage=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
