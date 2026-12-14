package com.amazon.rabbit.utrtelemetry.testing;

import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbit.utrtelemetry.managers.UTRSpanBuilder;
import com.amazon.rabbit.utrtelemetry.managers.UTRTelemetrySpanManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FakeUTRTelemetrySpanManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/utrtelemetry/testing/FakeUTRSpanBuilder;", "Lcom/amazon/rabbit/utrtelemetry/managers/UTRSpanBuilder;", "manager", "Lcom/amazon/rabbit/utrtelemetry/managers/UTRTelemetrySpanManager;", "<init>", "(Lcom/amazon/rabbit/utrtelemetry/managers/UTRTelemetrySpanManager;)V", "addAttributes", MessageBusConstant.ATTRIBUTES, "", "", "start", "RabbitUTRTelemetry-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FakeUTRSpanBuilder implements UTRSpanBuilder {
    private final UTRTelemetrySpanManager manager;

    public FakeUTRSpanBuilder(UTRTelemetrySpanManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
    }

    @Override // com.amazon.rabbit.utrtelemetry.managers.UTRSpanBuilder
    public UTRSpanBuilder addAttributes(Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return this;
    }

    @Override // com.amazon.rabbit.utrtelemetry.managers.UTRSpanBuilder
    /* JADX INFO: renamed from: start, reason: from getter */
    public UTRTelemetrySpanManager getManager() {
        return this.manager;
    }
}
