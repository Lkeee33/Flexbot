package aws.smithy.kotlin.runtime.telemetry.metrics;

import androidx.exifinterface.media.ExifInterface;
import aws.smithy.kotlin.runtime.collections.Attributes;
import java.lang.Number;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractHistogram.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/AbstractHistogram;", "", ExifInterface.GPS_DIRECTION_TRUE, "Laws/smithy/kotlin/runtime/telemetry/metrics/Histogram;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractHistogram<T extends Number> implements Histogram<T> {
    @Override // aws.smithy.kotlin.runtime.telemetry.metrics.Histogram
    public final void record(Number value, Attributes attributes) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }
}
