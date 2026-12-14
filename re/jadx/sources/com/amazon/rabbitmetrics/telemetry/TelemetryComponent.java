package com.amazon.rabbitmetrics.telemetry;

import com.amazon.switchyard.logging.dagger.Component;
import com.amazon.switchyard.logging.javax.inject.Singleton;

/* JADX INFO: loaded from: classes17.dex */
@Component(modules = {TelemetryModule.class})
@Singleton
interface TelemetryComponent {
    void inject(TelemetryFactoryAbstract telemetryFactoryAbstract);
}
