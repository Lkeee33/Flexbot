package com.amazon.rabbit.android.instacheck.bric.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.machinelearning.ModelType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousLoadModelContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/model/DetectEgregiousLoadModelContract;", "", "stopId", "", "modelType", "Lcom/amazon/rabbit/android/machinelearning/ModelType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/machinelearning/ModelType;)V", "getStopId", "()Ljava/lang/String;", "getModelType", "()Lcom/amazon/rabbit/android/machinelearning/ModelType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetectEgregiousLoadModelContract {
    private final ModelType modelType;
    private final String stopId;

    public DetectEgregiousLoadModelContract(String stopId, ModelType modelType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        this.stopId = stopId;
        this.modelType = modelType;
    }

    public static /* synthetic */ DetectEgregiousLoadModelContract copy$default(DetectEgregiousLoadModelContract detectEgregiousLoadModelContract, String str, ModelType modelType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = detectEgregiousLoadModelContract.stopId;
        }
        if ((i2 & 2) != 0) {
            modelType = detectEgregiousLoadModelContract.modelType;
        }
        return detectEgregiousLoadModelContract.copy(str, modelType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModelType getModelType() {
        return this.modelType;
    }

    public final DetectEgregiousLoadModelContract copy(String stopId, ModelType modelType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        return new DetectEgregiousLoadModelContract(stopId, modelType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectEgregiousLoadModelContract)) {
            return false;
        }
        DetectEgregiousLoadModelContract detectEgregiousLoadModelContract = (DetectEgregiousLoadModelContract) other;
        return Intrinsics.areEqual(this.stopId, detectEgregiousLoadModelContract.stopId) && this.modelType == detectEgregiousLoadModelContract.modelType;
    }

    public final ModelType getModelType() {
        return this.modelType;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return this.modelType.hashCode() + (this.stopId.hashCode() * 31);
    }

    public String toString() {
        return "DetectEgregiousLoadModelContract(stopId=" + this.stopId + ", modelType=" + this.modelType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
