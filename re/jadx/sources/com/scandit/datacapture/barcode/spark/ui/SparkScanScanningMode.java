package com.scandit.datacapture.barcode.spark.ui;

import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanScanningModeDefault;
import com.scandit.datacapture.barcode.spark.internal.module.capture.NativeSparkScanScanningModeTarget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class SparkScanScanningMode {

    public static final class Default extends SparkScanScanningMode {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparkScanScanningBehavior f5753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparkScanPreviewBehavior f5754b;

        public Default(SparkScanScanningBehavior scanningBehavior, SparkScanPreviewBehavior previewBehavior) {
            Intrinsics.checkNotNullParameter(scanningBehavior, "scanningBehavior");
            Intrinsics.checkNotNullParameter(previewBehavior, "previewBehavior");
            this.f5753a = scanningBehavior;
            this.f5754b = previewBehavior;
            NativeSparkScanScanningModeDefault.create(scanningBehavior, previewBehavior);
        }

        public static Default copy$default(Default r0, SparkScanScanningBehavior scanningBehavior, SparkScanPreviewBehavior previewBehavior, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanningBehavior = r0.f5753a;
            }
            if ((i2 & 2) != 0) {
                previewBehavior = r0.f5754b;
            }
            r0.getClass();
            Intrinsics.checkNotNullParameter(scanningBehavior, "scanningBehavior");
            Intrinsics.checkNotNullParameter(previewBehavior, "previewBehavior");
            return new Default(scanningBehavior, previewBehavior);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Default)) {
                return false;
            }
            Default r5 = (Default) obj;
            return this.f5753a == r5.f5753a && this.f5754b == r5.f5754b;
        }

        public final int hashCode() {
            return this.f5754b.hashCode() + (this.f5753a.hashCode() * 31);
        }

        public final String toString() {
            return "Default(scanningBehavior=" + this.f5753a + ", previewBehavior=" + this.f5754b + ')';
        }
    }

    public static final class Target extends SparkScanScanningMode {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparkScanScanningBehavior f5755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparkScanPreviewBehavior f5756b;

        public Target(SparkScanScanningBehavior scanningBehavior, SparkScanPreviewBehavior previewBehavior) {
            Intrinsics.checkNotNullParameter(scanningBehavior, "scanningBehavior");
            Intrinsics.checkNotNullParameter(previewBehavior, "previewBehavior");
            this.f5755a = scanningBehavior;
            this.f5756b = previewBehavior;
            NativeSparkScanScanningModeTarget.create(scanningBehavior, previewBehavior);
        }

        public static Target copy$default(Target target, SparkScanScanningBehavior scanningBehavior, SparkScanPreviewBehavior previewBehavior, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanningBehavior = target.f5755a;
            }
            if ((i2 & 2) != 0) {
                previewBehavior = target.f5756b;
            }
            target.getClass();
            Intrinsics.checkNotNullParameter(scanningBehavior, "scanningBehavior");
            Intrinsics.checkNotNullParameter(previewBehavior, "previewBehavior");
            return new Target(scanningBehavior, previewBehavior);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Target)) {
                return false;
            }
            Target target = (Target) obj;
            return this.f5755a == target.f5755a && this.f5756b == target.f5756b;
        }

        public final int hashCode() {
            return this.f5756b.hashCode() + (this.f5755a.hashCode() * 31);
        }

        public final String toString() {
            return "Target(scanningBehavior=" + this.f5755a + ", previewBehavior=" + this.f5756b + ')';
        }
    }
}
