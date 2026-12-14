package com.amazon.rabbit.android.machinelearning;

import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/machinelearning/ModelConfig;", "", "type", "Lcom/amazon/rabbit/android/machinelearning/ModelType;", "version", "", "name", "filePath", "labelFilePath", "normalizeMean", "", "normalizeStd", "<init>", "(Lcom/amazon/rabbit/android/machinelearning/ModelType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FF)V", "getType", "()Lcom/amazon/rabbit/android/machinelearning/ModelType;", "getVersion", "()Ljava/lang/String;", "getName", "getFilePath", "getLabelFilePath", "getNormalizeMean", "()F", "getNormalizeStd", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidMachineLearning_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModelConfig {
    private final String filePath;
    private final String labelFilePath;
    private final String name;
    private final float normalizeMean;
    private final float normalizeStd;
    private final ModelType type;
    private final String version;

    public ModelConfig(ModelType type, String version, String name, String filePath, String labelFilePath, float f2, float f3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(labelFilePath, "labelFilePath");
        this.type = type;
        this.version = version;
        this.name = name;
        this.filePath = filePath;
        this.labelFilePath = labelFilePath;
        this.normalizeMean = f2;
        this.normalizeStd = f3;
    }

    public static /* synthetic */ ModelConfig copy$default(ModelConfig modelConfig, ModelType modelType, String str, String str2, String str3, String str4, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            modelType = modelConfig.type;
        }
        if ((i2 & 2) != 0) {
            str = modelConfig.version;
        }
        if ((i2 & 4) != 0) {
            str2 = modelConfig.name;
        }
        if ((i2 & 8) != 0) {
            str3 = modelConfig.filePath;
        }
        if ((i2 & 16) != 0) {
            str4 = modelConfig.labelFilePath;
        }
        if ((i2 & 32) != 0) {
            f2 = modelConfig.normalizeMean;
        }
        if ((i2 & 64) != 0) {
            f3 = modelConfig.normalizeStd;
        }
        float f4 = f2;
        float f5 = f3;
        String str5 = str4;
        String str6 = str2;
        return modelConfig.copy(modelType, str, str6, str3, str5, f4, f5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModelType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLabelFilePath() {
        return this.labelFilePath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getNormalizeMean() {
        return this.normalizeMean;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getNormalizeStd() {
        return this.normalizeStd;
    }

    public final ModelConfig copy(ModelType type, String version, String name, String filePath, String labelFilePath, float normalizeMean, float normalizeStd) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(labelFilePath, "labelFilePath");
        return new ModelConfig(type, version, name, filePath, labelFilePath, normalizeMean, normalizeStd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelConfig)) {
            return false;
        }
        ModelConfig modelConfig = (ModelConfig) other;
        return this.type == modelConfig.type && Intrinsics.areEqual(this.version, modelConfig.version) && Intrinsics.areEqual(this.name, modelConfig.name) && Intrinsics.areEqual(this.filePath, modelConfig.filePath) && Intrinsics.areEqual(this.labelFilePath, modelConfig.labelFilePath) && Float.compare(this.normalizeMean, modelConfig.normalizeMean) == 0 && Float.compare(this.normalizeStd, modelConfig.normalizeStd) == 0;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getLabelFilePath() {
        return this.labelFilePath;
    }

    public final String getName() {
        return this.name;
    }

    public final float getNormalizeMean() {
        return this.normalizeMean;
    }

    public final float getNormalizeStd() {
        return this.normalizeStd;
    }

    public final ModelType getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Float.hashCode(this.normalizeStd) + MetricSchema$$ExternalSyntheticOutline1.m(this.normalizeMean, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.version), 31, this.name), 31, this.filePath), 31, this.labelFilePath), 31);
    }

    public String toString() {
        ModelType modelType = this.type;
        String str = this.version;
        String str2 = this.name;
        String str3 = this.filePath;
        String str4 = this.labelFilePath;
        float f2 = this.normalizeMean;
        float f3 = this.normalizeStd;
        StringBuilder sb = new StringBuilder("ModelConfig(type=");
        sb.append(modelType);
        sb.append(", version=");
        sb.append(str);
        sb.append(", name=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", filePath=", str3, ", labelFilePath=");
        sb.append(str4);
        sb.append(", normalizeMean=");
        sb.append(f2);
        sb.append(", normalizeStd=");
        return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, f3);
    }
}
