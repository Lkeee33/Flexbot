package com.withpersona.sdk2.camera;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Result;

/* JADX INFO: compiled from: GovernmentIdFeed.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AnalyzerResult {
    public final boolean isActiveAnalyzer;
    public final Object result;

    public AnalyzerResult(Object obj, boolean z2) {
        this.result = obj;
        this.isActiveAnalyzer = z2;
    }

    public static AnalyzerResult copy$default(AnalyzerResult analyzerResult, Result result, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            result = Result.m21537boximpl(analyzerResult.result);
        }
        if ((i2 & 2) != 0) {
            z2 = analyzerResult.isActiveAnalyzer;
        }
        Object obj2 = result.value;
        analyzerResult.getClass();
        return new AnalyzerResult(obj2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnalyzerResult)) {
            return false;
        }
        AnalyzerResult analyzerResult = (AnalyzerResult) obj;
        return Result.m21540equalsimpl0(this.result, analyzerResult.result) && this.isActiveAnalyzer == analyzerResult.isActiveAnalyzer;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isActiveAnalyzer) + (Result.m21543hashCodeimpl(this.result) * 31);
    }

    public final String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("AnalyzerResult(result=", Result.m21546toStringimpl(this.result), ", isActiveAnalyzer=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isActiveAnalyzer);
    }
}
