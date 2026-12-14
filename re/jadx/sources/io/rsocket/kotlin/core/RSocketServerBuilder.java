package io.rsocket.kotlin.core;

import io.rsocket.kotlin.logging.DefaultLoggerFactoryKt;
import io.rsocket.kotlin.logging.LoggerFactory;
import kotlin.Metadata;

/* JADX INFO: compiled from: RSocketServerBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lio/rsocket/kotlin/core/RSocketServerBuilder;", "", "<init>", "()V", "Lio/rsocket/kotlin/logging/LoggerFactory;", "loggerFactory", "Lio/rsocket/kotlin/logging/LoggerFactory;", "getLoggerFactory", "()Lio/rsocket/kotlin/logging/LoggerFactory;", "setLoggerFactory", "(Lio/rsocket/kotlin/logging/LoggerFactory;)V", "getLoggerFactory$annotations", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RSocketServerBuilder {
    public final LoggerFactory loggerFactory = DefaultLoggerFactoryKt.getDefaultLoggerFactory();
    public final InterceptorsBuilder interceptors = new InterceptorsBuilder();

    public static /* synthetic */ void getLoggerFactory$annotations() {
    }
}
