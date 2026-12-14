package com.amazon.bivis.connectivity.ditto;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;
import software.amazon.app.platform.scope.coroutine.CoroutineScopeServiceKt;

/* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u0010\u0017\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller;", "Lcom/amazon/bivis/connectivity/ditto/DittoInstaller;", "Lsoftware/amazon/app/platform/scope/Scoped;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "remoteFeatureFlag", "Lcom/amazon/bivis/connectivity/ditto/DittoRemoteFeatureFlag;", "<init>", "(Landroid/app/Application;Lcom/amazon/bivis/connectivity/ditto/DittoRemoteFeatureFlag;)V", "splitInstallManager", "Lcom/google/android/play/core/splitinstall/SplitInstallManager;", "kotlin.jvm.PlatformType", "_dittoInstalled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "dittoInstalled", "Lkotlinx/coroutines/flow/StateFlow;", "getDittoInstalled", "()Lkotlinx/coroutines/flow/StateFlow;", "onEnterScope", "", "scope", "Lsoftware/amazon/app/platform/scope/Scope;", "installDittoWithRetry", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "installDitto", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus;", "isDittoAvailable", "InstallationStatus", "Companion", "bivis-connectivity-impl-ditto-optional.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnDemandDittoInstaller implements DittoInstaller, Scoped {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String DITTO_MODULE = "ditto";

    @Deprecated
    public static final boolean NETWORK_FAILURE_TESTING = false;
    private final MutableStateFlow<Boolean> _dittoInstalled;
    private final StateFlow<Boolean> dittoInstalled;
    private final DittoRemoteFeatureFlag remoteFeatureFlag;
    private final SplitInstallManager splitInstallManager;

    /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$Companion;", "", "<init>", "()V", "DITTO_MODULE", "", "NETWORK_FAILURE_TESTING", "", "bivis-connectivity-impl-ditto-optional.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus;", "", "terminalStatus", "", "getTerminalStatus", "()Z", CommunicationMetricFailedReason.SUCCESS, "Failure", "InProgress", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus$Failure;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus$InProgress;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus$Success;", "bivis-connectivity-impl-ditto-optional.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface InstallationStatus {

        /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus$Failure;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus;", "<init>", "()V", "terminalStatus", "", "getTerminalStatus", "()Z", "equals", "other", "", "hashCode", "", "toString", "", "bivis-connectivity-impl-ditto-optional.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Failure implements InstallationStatus {
            public static final Failure INSTANCE = new Failure();
            private static final boolean terminalStatus = true;

            private Failure() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Failure);
            }

            @Override // com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller.InstallationStatus
            public boolean getTerminalStatus() {
                return terminalStatus;
            }

            public int hashCode() {
                return 814699365;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus$InProgress;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus;", "progress", "", "<init>", "(F)V", "getProgress", "()F", "terminalStatus", "", "getTerminalStatus", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "bivis-connectivity-impl-ditto-optional.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class InProgress implements InstallationStatus {
            private final float progress;
            private final boolean terminalStatus;

            public InProgress(float f2) {
                this.progress = f2;
            }

            public static /* synthetic */ InProgress copy$default(InProgress inProgress, float f2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    f2 = inProgress.progress;
                }
                return inProgress.copy(f2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final float getProgress() {
                return this.progress;
            }

            public final InProgress copy(float progress) {
                return new InProgress(progress);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InProgress) && Float.compare(this.progress, ((InProgress) other).progress) == 0;
            }

            public final float getProgress() {
                return this.progress;
            }

            @Override // com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller.InstallationStatus
            public boolean getTerminalStatus() {
                return this.terminalStatus;
            }

            public int hashCode() {
                return Float.hashCode(this.progress);
            }

            public String toString() {
                return "InProgress(progress=" + this.progress + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus$Success;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus;", "<init>", "()V", "terminalStatus", "", "getTerminalStatus", "()Z", "equals", "other", "", "hashCode", "", "toString", "", "bivis-connectivity-impl-ditto-optional.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Success implements InstallationStatus {
            public static final Success INSTANCE = new Success();
            private static final boolean terminalStatus = true;

            private Success() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Success);
            }

            @Override // com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller.InstallationStatus
            public boolean getTerminalStatus() {
                return terminalStatus;
            }

            public int hashCode() {
                return 34103774;
            }

            public String toString() {
                return CommunicationMetricFailedReason.SUCCESS;
            }
        }

        boolean getTerminalStatus();
    }

    /* JADX INFO: renamed from: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/amazon/bivis/connectivity/ditto/OnDemandDittoInstaller$InstallationStatus;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1", f = "OnDemandDittoInstaller.kt", i = {0, 0, 0, 0}, l = {133}, m = "invokeSuspend", n = {"$this$callbackFlow", "listener", "request", "sessionId"}, nl = {144}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super InstallationStatus>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, SplitInstallSessionState splitInstallSessionState) {
            Logger.INSTANCE.i("SplitInstall update: " + splitInstallSessionState);
            if (splitInstallSessionState.moduleNames().contains(OnDemandDittoInstaller.DITTO_MODULE)) {
                Intrinsics.checkNotNull(splitInstallSessionState);
                if (!splitInstallSessionState.hasTerminalStatus()) {
                    producerScope.mo20251trySendJP2dKIU(new InstallationStatus.InProgress(splitInstallSessionState.bytesDownloaded() / splitInstallSessionState.totalBytesToDownload()));
                } else if (splitInstallSessionState.status() == 5) {
                    producerScope.mo20251trySendJP2dKIU(InstallationStatus.Success.INSTANCE);
                } else {
                    producerScope.mo20251trySendJP2dKIU(InstallationStatus.Failure.INSTANCE);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Ref$IntRef ref$IntRef, Integer num) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            ref$IntRef.element = iIntValue;
            Logger.INSTANCE.i("Start installDitto request " + iIntValue);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3(ProducerScope producerScope, Exception exc) {
            Logger.INSTANCE.e(exc, "Failed to start install request");
            producerScope.mo20251trySendJP2dKIU(InstallationStatus.Failure.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:8:0x002a  */
        public static final Unit invokeSuspend$lambda$4(Ref$IntRef ref$IntRef, OnDemandDittoInstaller onDemandDittoInstaller, SplitInstallStateUpdatedListener splitInstallStateUpdatedListener) {
            if (ref$IntRef.element >= 0) {
                Task<SplitInstallSessionState> sessionState = onDemandDittoInstaller.splitInstallManager.getSessionState(ref$IntRef.element);
                Intrinsics.checkNotNullExpressionValue(sessionState, "getSessionState(...)");
                if (sessionState.isComplete()) {
                    SplitInstallSessionState result = sessionState.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    if (!result.hasTerminalStatus()) {
                        onDemandDittoInstaller.splitInstallManager.cancelInstall(ref$IntRef.element);
                    }
                } else {
                    onDemandDittoInstaller.splitInstallManager.cancelInstall(ref$IntRef.element);
                }
            }
            onDemandDittoInstaller.splitInstallManager.unregisterListener(splitInstallStateUpdatedListener);
            Logger.INSTANCE.i("Closed installDitto request " + ref$IntRef.element);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OnDemandDittoInstaller.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super InstallationStatus> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda1] */
        /* JADX WARN: Type inference failed for: r9v1, types: [com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                final ?? r9 = new SplitInstallStateUpdatedListener() { // from class: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda0
                    @Override // com.google.android.play.core.listener.StateUpdatedListener
                    public final void onStateUpdate(SplitInstallSessionState splitInstallSessionState) {
                        OnDemandDittoInstaller.AnonymousClass1.invokeSuspend$lambda$0(producerScope, splitInstallSessionState);
                    }
                };
                OnDemandDittoInstaller.this.splitInstallManager.registerListener(r9);
                SplitInstallRequest.Builder builderNewBuilder = SplitInstallRequest.newBuilder();
                builderNewBuilder.zza.add(OnDemandDittoInstaller.DITTO_MODULE);
                SplitInstallRequest splitInstallRequest = new SplitInstallRequest(builderNewBuilder);
                Intrinsics.checkNotNullExpressionValue(splitInstallRequest, "build(...)");
                final Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.element = -1;
                Task<Integer> taskStartInstall = OnDemandDittoInstaller.this.splitInstallManager.startInstall(splitInstallRequest);
                final ?? r6 = new Function1() { // from class: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return OnDemandDittoInstaller.AnonymousClass1.invokeSuspend$lambda$1(ref$IntRef, (Integer) obj2);
                    }
                };
                taskStartInstall.addOnSuccessListener(new OnSuccessListener() { // from class: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda2
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj2) {
                        invoke(obj2);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        OnDemandDittoInstaller.AnonymousClass1.invokeSuspend$lambda$3(producerScope, exc);
                    }
                });
                final OnDemandDittoInstaller onDemandDittoInstaller = OnDemandDittoInstaller.this;
                Function0 function0 = new Function0() { // from class: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDitto$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OnDemandDittoInstaller.AnonymousClass1.invokeSuspend$lambda$4(ref$IntRef, onDemandDittoInstaller, r9);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r9);
                this.L$2 = SpillingKt.nullOutSpilledVariable(splitInstallRequest);
                this.L$3 = SpillingKt.nullOutSpilledVariable(ref$IntRef);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$installDittoWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller", f = "OnDemandDittoInstaller.kt", i = {0, 0, 1, 1, 1}, l = {72, 89}, m = "installDittoWithRetry", n = {"iteration", "$i$a$-repeat-OnDemandDittoInstaller$installDittoWithRetry$2", "result", "iteration", "$i$a$-repeat-OnDemandDittoInstaller$installDittoWithRetry$2"}, nl = {73, 91}, s = {"I$2", "I$3", "L$0", "I$2", "I$3"}, v = 2)
    public static final class C11441 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11441(Continuation<? super C11441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnDemandDittoInstaller.this.installDittoWithRetry(this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$onEnterScope$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$onEnterScope$1", f = "OnDemandDittoInstaller.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, nl = {67}, s = {}, v = 2)
    public static final class C11451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$onEnterScope$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OnDemandDittoInstaller.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "dittoEnabled", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller$onEnterScope$1$1", f = "OnDemandDittoInstaller.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"dittoEnabled"}, nl = {66}, s = {"Z$0"}, v = 2)
        public static final class C01111 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ OnDemandDittoInstaller this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01111(OnDemandDittoInstaller onDemandDittoInstaller, Continuation<? super C01111> continuation) {
                super(2, continuation);
                this.this$0 = onDemandDittoInstaller;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01111 c01111 = new C01111(this.this$0, continuation);
                c01111.Z$0 = ((Boolean) obj).booleanValue();
                return c01111;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z2, Continuation<? super Unit> continuation) {
                return ((C01111) create(Boolean.valueOf(z2), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z2 = this.Z$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Logger.INSTANCE.i("DittoInstaller: enabled " + z2 + ", installed " + this.this$0.getDittoInstalled().getValue());
                    if (z2 && !this.this$0.getDittoInstalled().getValue().booleanValue()) {
                        OnDemandDittoInstaller onDemandDittoInstaller = this.this$0;
                        this.Z$0 = z2;
                        this.label = 1;
                        if (onDemandDittoInstaller.installDittoWithRetry(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public C11451(Continuation<? super C11451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnDemandDittoInstaller.this.new C11451(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> dittoFeatureFlagEnabled = OnDemandDittoInstaller.this.remoteFeatureFlag.getDittoFeatureFlagEnabled();
                C01111 c01111 = new C01111(OnDemandDittoInstaller.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(dittoFeatureFlagEnabled, c01111, this) == coroutine_suspended) {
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

    public OnDemandDittoInstaller(Application application, DittoRemoteFeatureFlag remoteFeatureFlag) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(remoteFeatureFlag, "remoteFeatureFlag");
        this.remoteFeatureFlag = remoteFeatureFlag;
        this.splitInstallManager = SplitInstallManagerFactory.create(application);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(isDittoAvailable()));
        this._dittoInstalled = MutableStateFlow;
        this.dittoInstalled = MutableStateFlow;
    }

    private final Flow<InstallationStatus> installDitto() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c2 -> B:30:0x00c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object installDittoWithRetry(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.bivis.connectivity.ditto.OnDemandDittoInstaller.installDittoWithRetry(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean isDittoAvailable() {
        try {
            if (!this.splitInstallManager.getInstalledModules().contains(DITTO_MODULE)) {
                return false;
            }
            Class.forName("live.ditto.Ditto");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.amazon.bivis.connectivity.ditto.DittoInstaller
    public StateFlow<Boolean> getDittoInstalled() {
        return this.dittoInstalled;
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public void onEnterScope(Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        CoroutineScopeServiceKt.launch$default(scope, null, new C11451(null), 1, null);
    }

    @Override // software.amazon.app.platform.scope.Scoped
    public /* bridge */ void onExitScope() {
    }
}
