package com.amazon.rabbit.android.data.gateway.ris;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.random.Random;

/* JADX INFO: compiled from: RISInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/ris/RandomUtility;", "", "<init>", "()V", "generateRandomInt", "", "range", "generateRandomBytes", "", MetricsConfigurationConstants.SIZE_KEY, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RandomUtility {
    public static final int $stable = 0;

    @Inject
    public RandomUtility() {
    }

    public final byte[] generateRandomBytes(int size) {
        return Random.INSTANCE.nextBytes(size);
    }

    public final int generateRandomInt(int range) {
        return Random.INSTANCE.nextInt(range);
    }
}
