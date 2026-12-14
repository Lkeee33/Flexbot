package kotlinx.atomicfu;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Trace.common.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lkotlinx/atomicfu/TraceBase;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "atomicfu"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class TraceBase {

    /* JADX INFO: compiled from: Trace.common.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/atomicfu/TraceBase$None;", "Lkotlinx/atomicfu/TraceBase;", "<init>", "()V", "atomicfu"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class None extends TraceBase {
        public static final None INSTANCE = new None();

        private None() {
        }
    }

    public static void append(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
