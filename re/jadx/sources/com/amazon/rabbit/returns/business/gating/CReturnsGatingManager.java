package com.amazon.rabbit.returns.business.gating;

import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import kotlin.Metadata;

/* JADX INFO: compiled from: CReturnsGatingManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/gating/CReturnsGatingManager;", "", "getCReturnsVersion", "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "isCReturnsEnabled", "", "isSsrCretEligibilityEnabled", "getSsrCretEligibilityConfigKey", "", "getSsrCretEligibilityTreatment", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CReturnsGatingManager {
    ReturnsVersion getCReturnsVersion();

    String getSsrCretEligibilityConfigKey();

    String getSsrCretEligibilityTreatment();

    boolean isCReturnsEnabled();

    boolean isSsrCretEligibilityEnabled();
}
