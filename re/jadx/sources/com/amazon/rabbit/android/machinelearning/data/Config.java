package com.amazon.rabbit.android.machinelearning.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/machinelearning/data/Config;", "", "modelVersion", "", "modelFile", "os", "labelFile", "inputImageMean", "", "inputImageStd", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;)V", "getModelVersion", "()Ljava/lang/String;", "setModelVersion", "(Ljava/lang/String;)V", "getModelFile", "setModelFile", "getOs", "setOs", "getLabelFile", "setLabelFile", "getInputImageMean", "()Ljava/lang/Number;", "setInputImageMean", "(Ljava/lang/Number;)V", "getInputImageStd", "setInputImageStd", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidMachineLearning_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Config {
    private Number inputImageMean;
    private Number inputImageStd;
    private String labelFile;
    private String modelFile;
    private String modelVersion;
    private String os;

    public Config(String str, String str2, String str3, String str4, Number number, Number number2) {
        this.modelVersion = str;
        this.modelFile = str2;
        this.os = str3;
        this.labelFile = str4;
        this.inputImageMean = number;
        this.inputImageStd = number2;
    }

    public static /* synthetic */ Config copy$default(Config config, String str, String str2, String str3, String str4, Number number, Number number2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = config.modelVersion;
        }
        if ((i2 & 2) != 0) {
            str2 = config.modelFile;
        }
        if ((i2 & 4) != 0) {
            str3 = config.os;
        }
        if ((i2 & 8) != 0) {
            str4 = config.labelFile;
        }
        if ((i2 & 16) != 0) {
            number = config.inputImageMean;
        }
        if ((i2 & 32) != 0) {
            number2 = config.inputImageStd;
        }
        Number number3 = number;
        Number number4 = number2;
        return config.copy(str, str2, str3, str4, number3, number4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelVersion() {
        return this.modelVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelFile() {
        return this.modelFile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelFile() {
        return this.labelFile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Number getInputImageMean() {
        return this.inputImageMean;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Number getInputImageStd() {
        return this.inputImageStd;
    }

    public final Config copy(String modelVersion, String modelFile, String os, String labelFile, Number inputImageMean, Number inputImageStd) {
        return new Config(modelVersion, modelFile, os, labelFile, inputImageMean, inputImageStd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Config)) {
            return false;
        }
        Config config = (Config) other;
        return Intrinsics.areEqual(this.modelVersion, config.modelVersion) && Intrinsics.areEqual(this.modelFile, config.modelFile) && Intrinsics.areEqual(this.os, config.os) && Intrinsics.areEqual(this.labelFile, config.labelFile) && Intrinsics.areEqual(this.inputImageMean, config.inputImageMean) && Intrinsics.areEqual(this.inputImageStd, config.inputImageStd);
    }

    public final Number getInputImageMean() {
        return this.inputImageMean;
    }

    public final Number getInputImageStd() {
        return this.inputImageStd;
    }

    public final String getLabelFile() {
        return this.labelFile;
    }

    public final String getModelFile() {
        return this.modelFile;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final String getOs() {
        return this.os;
    }

    public int hashCode() {
        String str = this.modelVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modelFile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.os;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.labelFile;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Number number = this.inputImageMean;
        int iHashCode5 = (iHashCode4 + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.inputImageStd;
        return iHashCode5 + (number2 != null ? number2.hashCode() : 0);
    }

    public final void setInputImageMean(Number number) {
        this.inputImageMean = number;
    }

    public final void setInputImageStd(Number number) {
        this.inputImageStd = number;
    }

    public final void setLabelFile(String str) {
        this.labelFile = str;
    }

    public final void setModelFile(String str) {
        this.modelFile = str;
    }

    public final void setModelVersion(String str) {
        this.modelVersion = str;
    }

    public final void setOs(String str) {
        this.os = str;
    }

    public String toString() {
        String str = this.modelVersion;
        String str2 = this.modelFile;
        String str3 = this.os;
        String str4 = this.labelFile;
        Number number = this.inputImageMean;
        Number number2 = this.inputImageStd;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Config(modelVersion=", str, ", modelFile=", str2, ", os=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", labelFile=", str4, ", inputImageMean=");
        sbM.append(number);
        sbM.append(", inputImageStd=");
        sbM.append(number2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
