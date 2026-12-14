package com.amazon.rabbit.android.instacheck.datamodels;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.machinelearning.ModelDataHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelEntry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/datamodels/ModelEntry;", "", "modelVersion", "", "modelDataHandler", "Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;)V", "getModelVersion", "()Ljava/lang/String;", "getModelDataHandler", "()Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModelEntry {
    private final ModelDataHandler modelDataHandler;
    private final String modelVersion;

    public ModelEntry(String modelVersion, ModelDataHandler modelDataHandler) {
        Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
        Intrinsics.checkNotNullParameter(modelDataHandler, "modelDataHandler");
        this.modelVersion = modelVersion;
        this.modelDataHandler = modelDataHandler;
    }

    public static /* synthetic */ ModelEntry copy$default(ModelEntry modelEntry, String str, ModelDataHandler modelDataHandler, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = modelEntry.modelVersion;
        }
        if ((i2 & 2) != 0) {
            modelDataHandler = modelEntry.modelDataHandler;
        }
        return modelEntry.copy(str, modelDataHandler);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelVersion() {
        return this.modelVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModelDataHandler getModelDataHandler() {
        return this.modelDataHandler;
    }

    public final ModelEntry copy(String modelVersion, ModelDataHandler modelDataHandler) {
        Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
        Intrinsics.checkNotNullParameter(modelDataHandler, "modelDataHandler");
        return new ModelEntry(modelVersion, modelDataHandler);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelEntry)) {
            return false;
        }
        ModelEntry modelEntry = (ModelEntry) other;
        return Intrinsics.areEqual(this.modelVersion, modelEntry.modelVersion) && Intrinsics.areEqual(this.modelDataHandler, modelEntry.modelDataHandler);
    }

    public final ModelDataHandler getModelDataHandler() {
        return this.modelDataHandler;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public int hashCode() {
        return this.modelDataHandler.hashCode() + (this.modelVersion.hashCode() * 31);
    }

    public String toString() {
        return "ModelEntry(modelVersion=" + this.modelVersion + ", modelDataHandler=" + this.modelDataHandler + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
