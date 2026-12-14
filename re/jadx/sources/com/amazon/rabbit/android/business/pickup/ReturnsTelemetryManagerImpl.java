package com.amazon.rabbit.android.business.pickup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.telemetry.SpanManager;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbit.returns.business.telemetry.ReturnsTelemetryManager;
import com.amazon.rabbit.returns.business.telemetry.ReturnsTelemetrySpan;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsTelemetryManagerImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016J$\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/business/pickup/ReturnsTelemetryManagerImpl;", "Lcom/amazon/rabbit/returns/business/telemetry/ReturnsTelemetryManager;", "spanManager", "Lcom/amazon/rabbit/android/telemetry/SpanManager;", "<init>", "(Lcom/amazon/rabbit/android/telemetry/SpanManager;)V", "getSpanManager", "()Lcom/amazon/rabbit/android/telemetry/SpanManager;", "start", "", "span", "Lcom/amazon/rabbit/returns/business/telemetry/ReturnsTelemetrySpan;", MessageBusConstant.ATTRIBUTES, "", "", "", "end", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnsTelemetryManagerImpl implements ReturnsTelemetryManager {
    public static final int $stable = 8;
    private final SpanManager spanManager;

    public ReturnsTelemetryManagerImpl(SpanManager spanManager) {
        Intrinsics.checkNotNullParameter(spanManager, "spanManager");
        this.spanManager = spanManager;
    }

    @Override // com.amazon.rabbit.returns.business.telemetry.ReturnsTelemetryManager
    public void end(ReturnsTelemetrySpan span, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        SpanManager.endSpan$default(this.spanManager, span.name(), null, attributes, 2, null);
    }

    public final SpanManager getSpanManager() {
        return this.spanManager;
    }

    @Override // com.amazon.rabbit.returns.business.telemetry.ReturnsTelemetryManager
    public void start(ReturnsTelemetrySpan span, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        SpanManager.startSpan$default(this.spanManager, span.name(), null, attributes, 2, null);
    }
}
