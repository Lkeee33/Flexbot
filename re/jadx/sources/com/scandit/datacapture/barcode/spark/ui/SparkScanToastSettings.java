package com.scandit.datacapture.barcode.spark.ui;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.scandit.datacapture.barcode.spark.capture.SparkScanViewDefaults;
import com.scandit.datacapture.core.time.TimeInterval;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/barcode/spark/ui/SparkScanToastSettings;", "", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final /* data */ class SparkScanToastSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f5758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f5759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f5766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f5767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f5768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f5769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f5770n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TimeInterval f5771o;

    public SparkScanToastSettings() {
        this(0);
    }

    public /* synthetic */ SparkScanToastSettings(int i2) {
        this(SparkScanViewDefaults.getDefaultToastEnabled(), SparkScanViewDefaults.getDefaultToastBackgroundColor(), SparkScanViewDefaults.getDefaultToastTextColor(), SparkScanViewDefaults.getDefaultTargetModeEnabledMessage(), SparkScanViewDefaults.getDefaultTargetModeDisabledMessage(), SparkScanViewDefaults.getDefaultContinuousModeEnabledMessage(), SparkScanViewDefaults.getDefaultContinuousModeDisabledMessage(), SparkScanViewDefaults.getDefaultScanPausedMessage(), SparkScanViewDefaults.getDefaultZoomedInMessage(), SparkScanViewDefaults.getDefaultZoomedOutMessage(), SparkScanViewDefaults.getDefaultTorchEnabledMessage(), SparkScanViewDefaults.getDefaultTorchDisabledMessage(), SparkScanViewDefaults.getDefaultUserFacingCameraEnabledMessage(), SparkScanViewDefaults.getDefaultWorldFacingCameraEnabledMessage());
    }

    public SparkScanToastSettings(boolean z2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f5757a = z2;
        this.f5758b = num;
        this.f5759c = num2;
        this.f5760d = str;
        this.f5761e = str2;
        this.f5762f = str3;
        this.f5763g = str4;
        this.f5764h = str5;
        this.f5765i = str6;
        this.f5766j = str7;
        this.f5767k = str8;
        this.f5768l = str9;
        this.f5769m = str10;
        this.f5770n = str11;
        TimeInterval.Companion.getClass();
        this.f5771o = TimeInterval.Companion.millis(1500L);
    }

    public static SparkScanToastSettings copy$default(SparkScanToastSettings sparkScanToastSettings, boolean z2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i2, Object obj) {
        boolean z3 = (i2 & 1) != 0 ? sparkScanToastSettings.f5757a : z2;
        Integer num3 = (i2 & 2) != 0 ? sparkScanToastSettings.f5758b : num;
        Integer num4 = (i2 & 4) != 0 ? sparkScanToastSettings.f5759c : num2;
        String str12 = (i2 & 8) != 0 ? sparkScanToastSettings.f5760d : str;
        String str13 = (i2 & 16) != 0 ? sparkScanToastSettings.f5761e : str2;
        String str14 = (i2 & 32) != 0 ? sparkScanToastSettings.f5762f : str3;
        String str15 = (i2 & 64) != 0 ? sparkScanToastSettings.f5763g : str4;
        String str16 = (i2 & 128) != 0 ? sparkScanToastSettings.f5764h : str5;
        String str17 = (i2 & 256) != 0 ? sparkScanToastSettings.f5765i : str6;
        String str18 = (i2 & 512) != 0 ? sparkScanToastSettings.f5766j : str7;
        String str19 = (i2 & 1024) != 0 ? sparkScanToastSettings.f5767k : str8;
        String str20 = (i2 & 2048) != 0 ? sparkScanToastSettings.f5768l : str9;
        String str21 = (i2 & 4096) != 0 ? sparkScanToastSettings.f5769m : str10;
        String str22 = (i2 & 8192) != 0 ? sparkScanToastSettings.f5770n : str11;
        sparkScanToastSettings.getClass();
        return new SparkScanToastSettings(z3, num3, num4, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SparkScanToastSettings)) {
            return false;
        }
        SparkScanToastSettings sparkScanToastSettings = (SparkScanToastSettings) obj;
        return this.f5757a == sparkScanToastSettings.f5757a && Intrinsics.areEqual(this.f5758b, sparkScanToastSettings.f5758b) && Intrinsics.areEqual(this.f5759c, sparkScanToastSettings.f5759c) && Intrinsics.areEqual(this.f5760d, sparkScanToastSettings.f5760d) && Intrinsics.areEqual(this.f5761e, sparkScanToastSettings.f5761e) && Intrinsics.areEqual(this.f5762f, sparkScanToastSettings.f5762f) && Intrinsics.areEqual(this.f5763g, sparkScanToastSettings.f5763g) && Intrinsics.areEqual(this.f5764h, sparkScanToastSettings.f5764h) && Intrinsics.areEqual(this.f5765i, sparkScanToastSettings.f5765i) && Intrinsics.areEqual(this.f5766j, sparkScanToastSettings.f5766j) && Intrinsics.areEqual(this.f5767k, sparkScanToastSettings.f5767k) && Intrinsics.areEqual(this.f5768l, sparkScanToastSettings.f5768l) && Intrinsics.areEqual(this.f5769m, sparkScanToastSettings.f5769m) && Intrinsics.areEqual(this.f5770n, sparkScanToastSettings.f5770n);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f5757a) * 31;
        Integer num = this.f5758b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f5759c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f5760d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f5761e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f5762f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f5763g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f5764h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f5765i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f5766j;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f5767k;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f5768l;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f5769m;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f5770n;
        return iHashCode13 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SparkScanToastSettings(toastEnabled=");
        sb.append(this.f5757a);
        sb.append(", toastBackgroundColor=");
        sb.append(this.f5758b);
        sb.append(", toastTextColor=");
        sb.append(this.f5759c);
        sb.append(", targetModeEnabledMessage=");
        sb.append(this.f5760d);
        sb.append(", targetModeDisabledMessage=");
        sb.append(this.f5761e);
        sb.append(", continuousModeEnabledMessage=");
        sb.append(this.f5762f);
        sb.append(", continuousModeDisabledMessage=");
        sb.append(this.f5763g);
        sb.append(", scanPausedMessage=");
        sb.append(this.f5764h);
        sb.append(", zoomedInMessage=");
        sb.append(this.f5765i);
        sb.append(", zoomedOutMessage=");
        sb.append(this.f5766j);
        sb.append(", torchEnabledMessage=");
        sb.append(this.f5767k);
        sb.append(", torchDisabledMessage=");
        sb.append(this.f5768l);
        sb.append(", userFacingCameraEnabledMessage=");
        sb.append(this.f5769m);
        sb.append(", worldFacingCameraEnabledMessage=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.f5770n, sb);
    }
}
