package com.amazon.weblab;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RuntimeConfiguration.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/weblab/AmazonWeblabRuntimeConfiguration;", "", "logLevel", "Lcom/amazon/weblab/AmazonWeblabLogLevel;", "(Lcom/amazon/weblab/AmazonWeblabLogLevel;)V", "getLogLevel", "()Lcom/amazon/weblab/AmazonWeblabLogLevel;", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AmazonWeblabRuntimeConfiguration {
    private final AmazonWeblabLogLevel logLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public AmazonWeblabRuntimeConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AmazonWeblabRuntimeConfiguration(AmazonWeblabLogLevel logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        this.logLevel = logLevel;
    }

    public /* synthetic */ AmazonWeblabRuntimeConfiguration(AmazonWeblabLogLevel amazonWeblabLogLevel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AmazonWeblabLogLevel.ERROR : amazonWeblabLogLevel);
    }

    public final AmazonWeblabLogLevel getLogLevel() {
        return this.logLevel;
    }
}
