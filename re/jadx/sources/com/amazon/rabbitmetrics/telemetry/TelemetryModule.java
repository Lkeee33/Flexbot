package com.amazon.rabbitmetrics.telemetry;

import android.app.Application;
import com.amazon.switchyard.logging.dagger.Module;
import com.amazon.switchyard.logging.dagger.Provides;
import com.amazon.switchyard.logging.javax.inject.Singleton;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.kinesis.kinesisrecorder.KinesisFirehoseRecorder;
import com.amazonaws.mobileconnectors.kinesis.kinesisrecorder.KinesisRecorderConfig;
import com.google.gson.Gson;
import java.io.File;

/* JADX INFO: loaded from: classes17.dex */
@Module
class TelemetryModule {
    private TelemetryEventClientConfig clientConfig;

    public TelemetryModule(TelemetryEventClientConfig telemetryEventClientConfig) {
        this.clientConfig = telemetryEventClientConfig;
    }

    @Singleton
    @Provides
    public Application provideApplication() {
        return this.clientConfig.getApplication();
    }

    @Singleton
    @Provides
    public CognitoCachingCredentialsProvider provideCognitoCachingCredentialsProvider(TelemetryEventClientConfig telemetryEventClientConfig) {
        return new CognitoCachingCredentialsProvider(telemetryEventClientConfig.getApplication(), telemetryEventClientConfig.getCognitoPoolId(), telemetryEventClientConfig.getRegion());
    }

    @Singleton
    @Provides
    public Gson provideGson() {
        return new Gson();
    }

    @Singleton
    @Provides
    public KinesisFirehoseRecorder provideKinesisFirehoseRecorder(TelemetryEventClientConfig telemetryEventClientConfig, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
        KinesisRecorderConfig kinesisRecorderConfigWithMaxStorageSize = new KinesisRecorderConfig().withMaxStorageSize(telemetryEventClientConfig.getMaxStorageSizeBytes());
        if (telemetryEventClientConfig.getMaxStorageSizeBytes() > 0) {
            kinesisRecorderConfigWithMaxStorageSize.withMaxStorageSize(telemetryEventClientConfig.getMaxStorageSizeBytes());
        }
        return new KinesisFirehoseRecorder(new File(telemetryEventClientConfig.getStorageFolder(), "v1-events"), telemetryEventClientConfig.getRegion(), cognitoCachingCredentialsProvider, kinesisRecorderConfigWithMaxStorageSize);
    }

    @Singleton
    @Provides
    public TelemetryEventClientConfig provideTelemetryEventClientConfig() {
        return this.clientConfig;
    }
}
