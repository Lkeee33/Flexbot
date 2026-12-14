package com.amazon.lastmile.mobile.network;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.lastmile.mobile.time.TimeProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;
import software.amazon.app.platform.scope.coroutine.CoroutineScopeServiceKt;

/* JADX INFO: compiled from: NetworkMonitorService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkMonitorService;", "Lsoftware/amazon/app/platform/scope/Scoped;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "timeProvider", "Lcom/amazon/lastmile/mobile/time/TimeProvider;", "<init>", "(Landroid/app/Application;Lcom/amazon/lastmile/mobile/time/TimeProvider;)V", "monitor", "Lcom/amazon/lastmile/mobile/network/NetworkMonitorAndroid;", "onEnterScope", "", "scope", "Lsoftware/amazon/app/platform/scope/Scope;", "Component", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NetworkMonitorService implements Scoped {
    private final NetworkMonitorAndroid monitor;

    /* JADX INFO: compiled from: NetworkMonitorService.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/NetworkMonitorService$Component;", "", "provideNetworkMonitor", "Lcom/amazon/lastmile/mobile/network/NetworkMonitor;", "service", "Lcom/amazon/lastmile/mobile/network/NetworkMonitorService;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Component {

        /* JADX INFO: compiled from: NetworkMonitorService.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static NetworkMonitor provideNetworkMonitor(Component component, NetworkMonitorService service) {
                Intrinsics.checkNotNullParameter(service, "service");
                return Component.super.provideNetworkMonitor(service);
            }
        }

        default NetworkMonitor provideNetworkMonitor(NetworkMonitorService service) {
            Intrinsics.checkNotNullParameter(service, "service");
            return service.monitor;
        }
    }

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.network.NetworkMonitorService$onEnterScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkMonitorService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.lastmile.mobile.network.NetworkMonitorService$onEnterScope$1", f = "NetworkMonitorService.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkMonitorService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                NetworkMonitorAndroid networkMonitorAndroid = NetworkMonitorService.this.monitor;
                this.label = 1;
                if (networkMonitorAndroid.monitor(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public NetworkMonitorService(Application application, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.monitor = new NetworkMonitorAndroid(application, timeProvider);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public void onEnterScope(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        CoroutineScopeServiceKt.launch$default(scope, null, new AnonymousClass1(null), 1, null);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public /* bridge */ void onExitScope() {
    }
}
