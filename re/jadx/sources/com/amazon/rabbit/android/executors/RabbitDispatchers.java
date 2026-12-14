package com.amazon.rabbit.android.executors;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.android.HandlerDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* JADX INFO: compiled from: RabbitExecutors.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/executors/RabbitDispatchers;", "", "<init>", "()V", "Main", "Lkotlinx/coroutines/android/HandlerDispatcher;", "getMain$annotations", "getMain", "()Lkotlinx/coroutines/android/HandlerDispatcher;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitDispatchers {
    public static final RabbitDispatchers INSTANCE = new RabbitDispatchers();
    private static final HandlerDispatcher Main = HandlerDispatcherKt.from$default(new Handler(Looper.getMainLooper()), null, 1, null);
    public static final int $stable = 8;

    private RabbitDispatchers() {
    }

    public static final HandlerDispatcher getMain() {
        return Main;
    }

    @JvmStatic
    public static /* synthetic */ void getMain$annotations() {
    }
}
