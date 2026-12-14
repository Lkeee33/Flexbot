package com.amazon.accesspointdxcore.dagger.modules.odin.providers;

import com.amazon.accesspointdx.common.interfaces.LoggingProvider;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class OdinLoggingProvider implements LoggingProvider {
    private com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider loggingProvider;

    @Inject
    public OdinLoggingProvider(com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider loggingProvider) {
        if (loggingProvider == null) {
            throw new NullPointerException("loggingProvider is marked non-null but is null");
        }
        this.loggingProvider = loggingProvider;
    }

    @Override // com.amazon.accesspointdx.common.interfaces.LoggingProvider
    public void log(LoggingProvider.LogLevel logLevel, String str) {
        if (logLevel == null) {
            throw new NullPointerException("odinLogLevel is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("message is marked non-null but is null");
        }
        this.loggingProvider.log(com.amazon.accesspointdxcore.interfaces.providers.LoggingProvider.LogLevel.INFO, "[Odin]".concat(str));
    }
}
