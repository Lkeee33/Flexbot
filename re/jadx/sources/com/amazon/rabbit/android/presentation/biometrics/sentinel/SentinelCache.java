package com.amazon.rabbit.android.presentation.biometrics.sentinel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelCache.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\nJ\b\u0010\u001b\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u001c\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelCache;", "", "<init>", "()V", "isSentinelForIO", "", "isSentinelBeforePickUpNonBlocking", "isSentinelBeforePickUpBlocking", "isGsfUser", "source", "", "SOURCE_INSTANT_OFFERS", "SOURCE_BEFORE_PICK_UP", "isLaunchedFromIO", "isBeforePickUpNonBlocking", "isBeforePickUpBlocking", "setSentinelLaunchFromBeforePickUpNonBlocking", "", "setSentinelLaunchFromBeforePickUpBlocking", "setSentinelLaunchFromIO", "clearSentinelLaunchFromIO", "clearSentinelLaunchFromPickUpNonBlocking", "clearSentinelLaunchFromPickUpBlocking", "setIsGsfUser", "clearIsGsfUser", "setLaunchSource", "launchSource", "getLaunchSource", "clearLaunchSource", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelCache {
    public static final String SOURCE_BEFORE_PICK_UP = "before_pickup";
    public static final String SOURCE_INSTANT_OFFERS = "instant_offers";
    private static boolean isGsfUser;
    private static boolean isSentinelBeforePickUpBlocking;
    private static boolean isSentinelBeforePickUpNonBlocking;
    private static boolean isSentinelForIO;
    private static String source;
    public static final SentinelCache INSTANCE = new SentinelCache();
    public static final int $stable = 8;

    private SentinelCache() {
    }

    public final void clearIsGsfUser() {
        isGsfUser = false;
    }

    public final void clearLaunchSource() {
        source = null;
    }

    public final void clearSentinelLaunchFromIO() {
        isSentinelForIO = false;
    }

    public final void clearSentinelLaunchFromPickUpBlocking() {
        isSentinelBeforePickUpBlocking = false;
    }

    public final void clearSentinelLaunchFromPickUpNonBlocking() {
        isSentinelBeforePickUpNonBlocking = false;
    }

    public final String getLaunchSource() {
        return source;
    }

    public final boolean isBeforePickUpBlocking() {
        return isSentinelBeforePickUpBlocking;
    }

    public final boolean isBeforePickUpNonBlocking() {
        return isSentinelBeforePickUpNonBlocking;
    }

    public final boolean isGsfUser() {
        return isGsfUser;
    }

    public final boolean isLaunchedFromIO() {
        return isSentinelForIO;
    }

    public final void setIsGsfUser() {
        isGsfUser = true;
    }

    public final void setLaunchSource(String launchSource) {
        Intrinsics.checkNotNullParameter(launchSource, "launchSource");
        source = launchSource;
    }

    public final void setSentinelLaunchFromBeforePickUpBlocking() {
        isSentinelBeforePickUpBlocking = true;
    }

    public final void setSentinelLaunchFromBeforePickUpNonBlocking() {
        isSentinelBeforePickUpNonBlocking = true;
    }

    public final void setSentinelLaunchFromIO() {
        isSentinelForIO = true;
    }
}
