package com.amazon.rabbit.android.keyforbusiness.lockbox.common.helper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.common.utils.ExcludeFromCoverageGenerated;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: CurrentTimeProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/helper/CurrentTimeProvider;", "", "<init>", "()V", "currentTimeMillis", "", "currentTimeMillis$RabbitSecureAccessLockbox_Android_release", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@ExcludeFromCoverageGenerated
public final class CurrentTimeProvider {
    public static final int $stable = 0;

    @Inject
    public CurrentTimeProvider() {
    }

    public final long currentTimeMillis$RabbitSecureAccessLockbox_Android_release() {
        return System.currentTimeMillis();
    }
}
