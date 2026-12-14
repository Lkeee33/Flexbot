package com.amazon.rabbit.android.bunny.commandexecutors;

import com.amazon.rabbit.android.bunny.VaprExitScanManager;
import dagger.Module;
import dagger.Provides;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultCommandHandlersModule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/bunny/commandexecutors/DefaultCommandHandlersModule;", "", "<init>", "()V", "provideDefaultCommandHandlers", "", "Lcom/amazon/rabbit/android/bunny/commandexecutors/BunnyDefaultCommandHandler;", "authorizeCBLCommandExecutor", "Lcom/amazon/rabbit/android/bunny/commandexecutors/AuthorizeCBLCommandHandler;", "breakCommandHandler", "Lcom/amazon/rabbit/android/bunny/commandexecutors/BreakCommandHandler;", "vaprExitScanManager", "Lcom/amazon/rabbit/android/bunny/VaprExitScanManager;", "provideDefaultCommandHandlers$RabbitBunnyIntegration_Android_release", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class DefaultCommandHandlersModule {
    @Provides(type = Provides.Type.SET_VALUES)
    public final Set<BunnyDefaultCommandHandler> provideDefaultCommandHandlers$RabbitBunnyIntegration_Android_release(AuthorizeCBLCommandHandler authorizeCBLCommandExecutor, BreakCommandHandler breakCommandHandler, VaprExitScanManager vaprExitScanManager) {
        Intrinsics.checkNotNullParameter(authorizeCBLCommandExecutor, "authorizeCBLCommandExecutor");
        Intrinsics.checkNotNullParameter(breakCommandHandler, "breakCommandHandler");
        Intrinsics.checkNotNullParameter(vaprExitScanManager, "vaprExitScanManager");
        return SetsKt__SetsKt.setOf((Object[]) new BunnyDefaultCommandHandler[]{authorizeCBLCommandExecutor, breakCommandHandler, vaprExitScanManager});
    }
}
