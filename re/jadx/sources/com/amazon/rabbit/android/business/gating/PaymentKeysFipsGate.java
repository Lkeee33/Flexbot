package com.amazon.rabbit.android.business.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentKeysFipsGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/PaymentKeysFipsGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "weblab", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/business/weblabs/WeblabId;)V", "isEnabled", "", "()Z", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaymentKeysFipsGate {
    public static final String PAYMENT_KEYS_FIPS_WEBLAB = "paymentKeysFipsWeblab";
    private final WeblabId weblab;
    private final WeblabManager weblabManager;
    public static final int $stable = 8;

    @Inject
    public PaymentKeysFipsGate(WeblabManager weblabManager, @Named(PAYMENT_KEYS_FIPS_WEBLAB) WeblabId weblab) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        this.weblabManager = weblabManager;
        this.weblab = weblab;
    }

    public final boolean isEnabled() {
        return this.weblabManager.isTreatment(this.weblab, new String[0]);
    }
}
