package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.safeguard.enforcement.config.SafeguardConfigDownloader;
import kotlin.Metadata;

/* JADX INFO: compiled from: SafetyEnforcementGateway.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEnforcementGateway;", "Lcom/amazon/safeguard/enforcement/config/SafeguardConfigDownloader;", "retrieveSafetyEnforcementConfig", "Lcom/amazon/driversafety/enforcement/service/safetyenforcement/SafetyEnforcementResult;", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafetyEnforcementGateway extends SafeguardConfigDownloader {
    SafetyEnforcementResult retrieveSafetyEnforcementConfig() throws NetworkFailureException, GatewayException;
}
