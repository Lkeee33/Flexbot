package com.amazon.lastmile.polaroid.di;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.app.platform.scope.loggedin.LoggedInScopeProvider;
import com.amazon.lastmile.polaroid.managers.PolaroidAssetManager;
import com.amazon.lastmile.polaroid.managers.PolaroidAssetManagerImpl;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.ScopeKt;
import software.amazon.app.platform.scope.di.ComponentServiceKt;

/* JADX INFO: compiled from: PolaroidAssetManagerProviderAppScope.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/polaroid/di/PolaroidAssetManagerProviderAppScope;", "", "loggedInScopeProvider", "Lcom/amazon/lastmile/app/platform/scope/loggedin/LoggedInScopeProvider;", "<init>", "(Lcom/amazon/lastmile/app/platform/scope/loggedin/LoggedInScopeProvider;)V", "assetManager", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/polaroid/managers/PolaroidAssetManager;", "LoggedInScopeComponent", "polaroid-shared-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PolaroidAssetManagerProviderAppScope {
    public static final int $stable = 8;
    private final LoggedInScopeProvider loggedInScopeProvider;

    /* JADX INFO: compiled from: PolaroidAssetManagerProviderAppScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/polaroid/di/PolaroidAssetManagerProviderAppScope$LoggedInScopeComponent;", "", "assetManager", "Lcom/amazon/lastmile/polaroid/managers/PolaroidAssetManagerImpl;", "getAssetManager", "()Lcom/amazon/lastmile/polaroid/managers/PolaroidAssetManagerImpl;", "polaroid-shared-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface LoggedInScopeComponent {
        PolaroidAssetManagerImpl getAssetManager();
    }

    public PolaroidAssetManagerProviderAppScope(LoggedInScopeProvider loggedInScopeProvider) {
        Intrinsics.checkNotNullParameter(loggedInScopeProvider, "loggedInScopeProvider");
        this.loggedInScopeProvider = loggedInScopeProvider;
    }

    public final Flow<PolaroidAssetManager> assetManager() {
        final StateFlow<Scope> loggedInScope = this.loggedInScopeProvider.getLoggedInScope();
        return new Flow<PolaroidAssetManagerImpl>() { // from class: com.amazon.lastmile.polaroid.di.PolaroidAssetManagerProviderAppScope$assetManager$$inlined$map$1

            /* JADX INFO: renamed from: com.amazon.lastmile.polaroid.di.PolaroidAssetManagerProviderAppScope$assetManager$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.amazon.lastmile.polaroid.di.PolaroidAssetManagerProviderAppScope$assetManager$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.amazon.lastmile.polaroid.di.PolaroidAssetManagerProviderAppScope$assetManager$$inlined$map$1$2", f = "PolaroidAssetManagerProviderAppScope.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i2 = anonymousClass1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i2 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass1.label;
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Scope scope = (Scope) obj;
                        PolaroidAssetManagerImpl assetManager = null;
                        PolaroidAssetManagerProviderAppScope.LoggedInScopeComponent loggedInScopeComponent = null;
                        if (scope != null) {
                            Iterator<Scope> it = ScopeKt.parents(scope, true).iterator();
                            while (it.hasNext()) {
                                Object service = it.next().getService(ComponentServiceKt.DI_COMPONENT_KEY);
                                if (!(service instanceof PolaroidAssetManagerProviderAppScope.LoggedInScopeComponent)) {
                                    service = null;
                                }
                                PolaroidAssetManagerProviderAppScope.LoggedInScopeComponent loggedInScopeComponent2 = (PolaroidAssetManagerProviderAppScope.LoggedInScopeComponent) service;
                                if (loggedInScopeComponent2 != null) {
                                    loggedInScopeComponent = loggedInScopeComponent2;
                                    break;
                                }
                            }
                            if (loggedInScopeComponent == null) {
                                Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(ScopeKt.parents(scope, true), PolaroidAssetManagerProviderAppScope$assetManager$lambda$0$$inlined$kotlinInjectComponent$1.INSTANCE)), PolaroidAssetManagerProviderAppScope$assetManager$lambda$0$$inlined$kotlinInjectComponent$2.INSTANCE);
                                throw new NoSuchElementException(G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline3.m("Couldn't find component implementing ", Reflection.getOrCreateKotlinClass(PolaroidAssetManagerProviderAppScope.LoggedInScopeComponent.class), ". Inspected: [", SequencesKt___SequencesKt.joinToString$default(map, null, null, null, 0, null, PolaroidAssetManagerProviderAppScope$assetManager$lambda$0$$inlined$kotlinInjectComponent$3.INSTANCE, 31, null), "] (fully qualified names: ["), SequencesKt___SequencesKt.joinToString$default(map, null, null, null, 0, null, PolaroidAssetManagerProviderAppScope$assetManager$lambda$0$$inlined$kotlinInjectComponent$4.INSTANCE, 31, null), "])"));
                            }
                            assetManager = loggedInScopeComponent.getAssetManager();
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(assetManager, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super PolaroidAssetManagerImpl> flowCollector, Continuation continuation) {
                Object objCollect = loggedInScope.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
