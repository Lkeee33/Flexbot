package com.amazon.rabbit.android.startup.base;

import kotlin.Metadata;

/* JADX INFO: compiled from: StartupTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/startup/base/StartupContract;", "", "useLegacy", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StartupContract {

    /* JADX INFO: compiled from: StartupTaskHandlerBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean useLegacy(StartupContract startupContract) {
            return StartupContract.super.useLegacy();
        }
    }

    default boolean useLegacy() {
        return true;
    }
}
