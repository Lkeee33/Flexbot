package com.amplifyframework.ui.liveness.state;

import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessState.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amplifyframework/ui/liveness/state/InitialStreamFace;", "", "faceRect", "Landroid/graphics/RectF;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "<init>", "(Landroid/graphics/RectF;J)V", "getFaceRect", "()Landroid/graphics/RectF;", "getTimestamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InitialStreamFace {
    public static final int $stable = 8;
    private final RectF faceRect;
    private final long timestamp;

    public InitialStreamFace(RectF faceRect, long j2) {
        Intrinsics.checkNotNullParameter(faceRect, "faceRect");
        this.faceRect = faceRect;
        this.timestamp = j2;
    }

    public static /* synthetic */ InitialStreamFace copy$default(InitialStreamFace initialStreamFace, RectF rectF, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rectF = initialStreamFace.faceRect;
        }
        if ((i2 & 2) != 0) {
            j2 = initialStreamFace.timestamp;
        }
        return initialStreamFace.copy(rectF, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RectF getFaceRect() {
        return this.faceRect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final InitialStreamFace copy(RectF faceRect, long timestamp) {
        Intrinsics.checkNotNullParameter(faceRect, "faceRect");
        return new InitialStreamFace(faceRect, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialStreamFace)) {
            return false;
        }
        InitialStreamFace initialStreamFace = (InitialStreamFace) other;
        return Intrinsics.areEqual(this.faceRect, initialStreamFace.faceRect) && this.timestamp == initialStreamFace.timestamp;
    }

    public final RectF getFaceRect() {
        return this.faceRect;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + (this.faceRect.hashCode() * 31);
    }

    public String toString() {
        return "InitialStreamFace(faceRect=" + this.faceRect + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
