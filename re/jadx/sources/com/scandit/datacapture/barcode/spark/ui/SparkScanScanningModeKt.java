package com.scandit.datacapture.barcode.spark.ui;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class SparkScanScanningModeKt {
    public static final SparkScanScanningMode changeMode(SparkScanScanningMode sparkScanScanningMode) {
        Intrinsics.checkNotNullParameter(sparkScanScanningMode, "<this>");
        if (sparkScanScanningMode instanceof SparkScanScanningMode.Target) {
            SparkScanScanningMode.Target target = (SparkScanScanningMode.Target) sparkScanScanningMode;
            return new SparkScanScanningMode.Default(target.f5755a, target.f5756b);
        }
        if (!(sparkScanScanningMode instanceof SparkScanScanningMode.Default)) {
            throw new NoWhenBranchMatchedException();
        }
        SparkScanScanningMode.Default r2 = (SparkScanScanningMode.Default) sparkScanScanningMode;
        return new SparkScanScanningMode.Target(r2.f5753a, r2.f5754b);
    }

    public static final SparkScanScanningMode copyWith(SparkScanScanningMode sparkScanScanningMode, SparkScanScanningBehavior sparkScanScanningBehavior, SparkScanPreviewBehavior sparkScanPreviewBehavior) {
        Intrinsics.checkNotNullParameter(sparkScanScanningMode, "<this>");
        if (sparkScanScanningMode instanceof SparkScanScanningMode.Target) {
            if (sparkScanScanningBehavior == null) {
                sparkScanScanningBehavior = ((SparkScanScanningMode.Target) sparkScanScanningMode).f5755a;
            }
            if (sparkScanPreviewBehavior == null) {
                sparkScanPreviewBehavior = ((SparkScanScanningMode.Target) sparkScanScanningMode).f5756b;
            }
            return new SparkScanScanningMode.Target(sparkScanScanningBehavior, sparkScanPreviewBehavior);
        }
        if (!(sparkScanScanningMode instanceof SparkScanScanningMode.Default)) {
            throw new NoWhenBranchMatchedException();
        }
        if (sparkScanScanningBehavior == null) {
            sparkScanScanningBehavior = ((SparkScanScanningMode.Default) sparkScanScanningMode).f5753a;
        }
        if (sparkScanPreviewBehavior == null) {
            sparkScanPreviewBehavior = ((SparkScanScanningMode.Default) sparkScanScanningMode).f5754b;
        }
        return new SparkScanScanningMode.Default(sparkScanScanningBehavior, sparkScanPreviewBehavior);
    }

    public static /* synthetic */ SparkScanScanningMode copyWith$default(SparkScanScanningMode sparkScanScanningMode, SparkScanScanningBehavior sparkScanScanningBehavior, SparkScanPreviewBehavior sparkScanPreviewBehavior, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sparkScanScanningBehavior = null;
        }
        if ((i2 & 2) != 0) {
            sparkScanPreviewBehavior = null;
        }
        return copyWith(sparkScanScanningMode, sparkScanScanningBehavior, sparkScanPreviewBehavior);
    }

    public static final SparkScanPreviewBehavior getPreviewBehavior(SparkScanScanningMode sparkScanScanningMode) {
        Intrinsics.checkNotNullParameter(sparkScanScanningMode, "<this>");
        if (sparkScanScanningMode instanceof SparkScanScanningMode.Target) {
            return ((SparkScanScanningMode.Target) sparkScanScanningMode).f5756b;
        }
        if (sparkScanScanningMode instanceof SparkScanScanningMode.Default) {
            return ((SparkScanScanningMode.Default) sparkScanScanningMode).f5754b;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final SparkScanScanningBehavior getScanningBehavior(SparkScanScanningMode sparkScanScanningMode) {
        Intrinsics.checkNotNullParameter(sparkScanScanningMode, "<this>");
        if (sparkScanScanningMode instanceof SparkScanScanningMode.Target) {
            return ((SparkScanScanningMode.Target) sparkScanScanningMode).f5755a;
        }
        if (sparkScanScanningMode instanceof SparkScanScanningMode.Default) {
            return ((SparkScanScanningMode.Default) sparkScanScanningMode).f5753a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
