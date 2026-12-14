package com.amazon.rabbit.android.machinelearning;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Types.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/machinelearning/ModelInference;", "", "confidence", "", "label", "", "<init>", "(FLjava/lang/String;)V", "getConfidence", "()F", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidMachineLearning_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModelInference {
    private final float confidence;
    private final String label;

    public ModelInference(float f2, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.confidence = f2;
        this.label = label;
    }

    public static /* synthetic */ ModelInference copy$default(ModelInference modelInference, float f2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = modelInference.confidence;
        }
        if ((i2 & 2) != 0) {
            str = modelInference.label;
        }
        return modelInference.copy(f2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getConfidence() {
        return this.confidence;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final ModelInference copy(float confidence, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new ModelInference(confidence, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelInference)) {
            return false;
        }
        ModelInference modelInference = (ModelInference) other;
        return Float.compare(this.confidence, modelInference.confidence) == 0 && Intrinsics.areEqual(this.label, modelInference.label);
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return this.label.hashCode() + (Float.hashCode(this.confidence) * 31);
    }

    public String toString() {
        return "ModelInference(confidence=" + this.confidence + ", label=" + this.label + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
