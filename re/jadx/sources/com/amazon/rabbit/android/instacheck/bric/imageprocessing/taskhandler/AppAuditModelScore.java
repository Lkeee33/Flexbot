package com.amazon.rabbit.android.instacheck.bric.imageprocessing.taskhandler;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousImageProcessingTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/AppAuditModelScore;", "", "modelName", "", "modelVersion", "scores", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getModelName", "()Ljava/lang/String;", "getModelVersion", "getScores", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppAuditModelScore {
    private final String modelName;
    private final String modelVersion;
    private final Map<String, Float> scores;

    public AppAuditModelScore(String modelName, String modelVersion, Map<String, Float> scores) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
        Intrinsics.checkNotNullParameter(scores, "scores");
        this.modelName = modelName;
        this.modelVersion = modelVersion;
        this.scores = scores;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppAuditModelScore copy$default(AppAuditModelScore appAuditModelScore, String str, String str2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appAuditModelScore.modelName;
        }
        if ((i2 & 2) != 0) {
            str2 = appAuditModelScore.modelVersion;
        }
        if ((i2 & 4) != 0) {
            map = appAuditModelScore.scores;
        }
        return appAuditModelScore.copy(str, str2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final Map<String, Float> component3() {
        return this.scores;
    }

    public final AppAuditModelScore copy(String modelName, String modelVersion, Map<String, Float> scores) {
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
        Intrinsics.checkNotNullParameter(scores, "scores");
        return new AppAuditModelScore(modelName, modelVersion, scores);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppAuditModelScore)) {
            return false;
        }
        AppAuditModelScore appAuditModelScore = (AppAuditModelScore) other;
        return Intrinsics.areEqual(this.modelName, appAuditModelScore.modelName) && Intrinsics.areEqual(this.modelVersion, appAuditModelScore.modelVersion) && Intrinsics.areEqual(this.scores, appAuditModelScore.scores);
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final Map<String, Float> getScores() {
        return this.scores;
    }

    public int hashCode() {
        return this.scores.hashCode() + c$$ExternalSyntheticOutline0.m(this.modelName.hashCode() * 31, 31, this.modelVersion);
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.scores, MetricSchema$$ExternalSyntheticOutline2.m("AppAuditModelScore(modelName=", this.modelName, ", modelVersion=", this.modelVersion, ", scores="));
    }
}
