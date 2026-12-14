package com.amazon.rabbitmetrics.telemetry;

import com.amazon.switchyard.logging.javax.inject.Inject;
import com.amazonaws.mobileconnectors.kinesis.kinesisrecorder.KinesisFirehoseRecorder;
import com.google.gson.Gson;

/* JADX INFO: loaded from: classes17.dex */
abstract class TelemetryFactoryAbstract {

    @Inject
    AndroidAppDetails androidAppDetails;

    @Inject
    AndroidDeviceDetails androidDeviceDetails;

    @Inject
    TelemetryEventClientConfig clientConfig;

    @Inject
    ClientInfo clientInfo;

    @Inject
    Gson gson;

    @Inject
    KinesisFirehoseRecorder kinesisFirehoseRecorder;

    public abstract TelemetryEventClient create(TelemetryEventClientConfig telemetryEventClientConfig);
}
