package com.scandit.datacapture.barcode.spark.serialization;

import com.amazon.rabbit.android.log.metrics.AttributeValues;
import com.scandit.datacapture.barcode.spark.ui.SparkScanPreviewBehavior;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/barcode/spark/serialization/SparkScanPreviewBehaviorSerializer;", "", "Lcom/scandit/datacapture/barcode/spark/ui/SparkScanPreviewBehavior;", "scanningPrecision", "", "toJson", "(Lcom/scandit/datacapture/barcode/spark/ui/SparkScanPreviewBehavior;)Ljava/lang/String;", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class SparkScanPreviewBehaviorSerializer {
    public static final SparkScanPreviewBehaviorSerializer INSTANCE = new SparkScanPreviewBehaviorSerializer();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SparkScanPreviewBehavior.values().length];
            try {
                iArr[SparkScanPreviewBehavior.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SparkScanPreviewBehavior.PERSISTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SparkScanPreviewBehaviorSerializer() {
    }

    @JvmStatic
    public static final String toJson(SparkScanPreviewBehavior scanningPrecision) {
        Intrinsics.checkNotNullParameter(scanningPrecision, "scanningPrecision");
        int i2 = WhenMappings.$EnumSwitchMapping$0[scanningPrecision.ordinal()];
        if (i2 == 1) {
            return "default";
        }
        if (i2 == 2) {
            return AttributeValues.InstantOffers.PERSISTENT_NOTIFICATION;
        }
        throw new NoWhenBranchMatchedException();
    }
}
