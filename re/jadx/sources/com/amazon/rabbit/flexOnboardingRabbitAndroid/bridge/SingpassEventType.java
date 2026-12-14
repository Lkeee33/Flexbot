package com.amazon.rabbit.flexOnboardingRabbitAndroid.bridge;

import kotlin.Metadata;

/* JADX INFO: compiled from: SingpassEventType.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/flexOnboardingRabbitAndroid/bridge/SingpassEventType;", "", "<init>", "()V", "START_AUTH", "", "AUTH_RESULT", "FlexOnboardingRabbitAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SingpassEventType {
    public static final String AUTH_RESULT = "singpassAuthResult";
    public static final SingpassEventType INSTANCE = new SingpassEventType();
    public static final String START_AUTH = "startSingpassAuth";

    private SingpassEventType() {
    }
}
