package com.amazon.rabbit.android.tedp;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.mobile.network.CommunicationLayer;
import com.amazon.rabbit.android.tedp.permissions.PermissionManager;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.ScopeKt;
import software.amazon.app.platform.scope.Scoped;
import software.amazon.app.platform.scope.coroutine.CoroutineScopeServiceKt;

/* JADX INFO: compiled from: NetworkManager.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\u00020\r*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/tedp/NetworkManager;", "Lsoftware/amazon/app/platform/scope/Scoped;", "permissionManager", "Lcom/amazon/rabbit/android/tedp/permissions/PermissionManager;", "communicationLayer", "Lcom/amazon/lastmile/mobile/network/CommunicationLayer;", "<init>", "(Lcom/amazon/rabbit/android/tedp/permissions/PermissionManager;Lcom/amazon/lastmile/mobile/network/CommunicationLayer;)V", "onEnterScope", "", "scope", "Lsoftware/amazon/app/platform/scope/Scope;", "isRunning", "", "(Lcom/amazon/lastmile/mobile/network/CommunicationLayer;)Z", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkManager implements Scoped {
    public static final int $stable = 8;
    private final CommunicationLayer communicationLayer;
    private final PermissionManager permissionManager;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.tedp.NetworkManager$onEnterScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.android.tedp.NetworkManager$onEnterScope$1", f = "NetworkManager.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkManager.this.new AnonymousClass1(continuation);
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
                StateFlow<Boolean> hasPermissions = NetworkManager.this.permissionManager.getHasPermissions();
                final NetworkManager networkManager = NetworkManager.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.amazon.rabbit.android.tedp.NetworkManager.onEnterScope.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z2, Continuation<? super Unit> continuation) {
                        if (z2) {
                            NetworkManager networkManager2 = networkManager;
                            if (!networkManager2.isRunning(networkManager2.communicationLayer)) {
                                networkManager.communicationLayer.start();
                            }
                        } else {
                            networkManager.communicationLayer.stop();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (hasPermissions.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public NetworkManager(PermissionManager permissionManager, CommunicationLayer communicationLayer) {
        Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
        Intrinsics.checkNotNullParameter(communicationLayer, "communicationLayer");
        this.permissionManager = permissionManager;
        this.communicationLayer = communicationLayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRunning(CommunicationLayer communicationLayer) {
        return Intrinsics.areEqual(communicationLayer.getStatus().getValue(), CommunicationLayer.Status.Started.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onEnterScope$lambda$0(NetworkManager networkManager) {
        networkManager.communicationLayer.stop();
        return Unit.INSTANCE;
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public void onEnterScope(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        CoroutineScopeServiceKt.launch$default(scope, null, new AnonymousClass1(null), 1, null);
        ScopeKt.onExit(scope, new NetworkManager$$ExternalSyntheticLambda0(this, 0));
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public /* bridge */ void onExitScope() {
    }
}
