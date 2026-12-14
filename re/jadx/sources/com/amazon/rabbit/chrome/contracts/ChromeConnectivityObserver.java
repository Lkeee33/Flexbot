package com.amazon.rabbit.chrome.contracts;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChromeConnectivityObserver.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chrome/contracts/ChromeConnectivityObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Factory", "RabbitAndroidChrome-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ChromeConnectivityObserver extends DefaultLifecycleObserver {

    /* JADX INFO: compiled from: ChromeConnectivityObserver.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onCreate(ChromeConnectivityObserver chromeConnectivityObserver, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ChromeConnectivityObserver.super.onCreate(owner);
        }

        @Deprecated
        public static void onDestroy(ChromeConnectivityObserver chromeConnectivityObserver, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ChromeConnectivityObserver.super.onDestroy(owner);
        }

        @Deprecated
        public static void onPause(ChromeConnectivityObserver chromeConnectivityObserver, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ChromeConnectivityObserver.super.onPause(owner);
        }

        @Deprecated
        public static void onResume(ChromeConnectivityObserver chromeConnectivityObserver, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ChromeConnectivityObserver.super.onResume(owner);
        }

        @Deprecated
        public static void onStart(ChromeConnectivityObserver chromeConnectivityObserver, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ChromeConnectivityObserver.super.onStart(owner);
        }

        @Deprecated
        public static void onStop(ChromeConnectivityObserver chromeConnectivityObserver, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            ChromeConnectivityObserver.super.onStop(owner);
        }
    }

    /* JADX INFO: compiled from: ChromeConnectivityObserver.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chrome/contracts/ChromeConnectivityObserver$Factory;", "", "create", "Lcom/amazon/rabbit/chrome/contracts/ChromeConnectivityObserver;", "context", "Landroid/content/Context;", "onChange", "Lkotlin/Function1;", "", "", "RabbitAndroidChrome-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Factory {
        ChromeConnectivityObserver create(Context context, Function1<? super Boolean, Unit> onChange);
    }
}
