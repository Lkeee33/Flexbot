package com.amazon.geospatial.offline;

import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AutoRegionUpdateManagerHolder.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/geospatial/offline/AutoRegionUpdateManagerHolder;", "Lcom/amazon/geospatial/offline/IAutoRegionManager;", "<init>", "()V", "autoUpdateManager", "getAutoUpdateManager", "()Lcom/amazon/geospatial/offline/IAutoRegionManager;", "setAutoUpdateManager", "(Lcom/amazon/geospatial/offline/IAutoRegionManager;)V", "checkForAutoUpdates", "", "forceUpdate", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceCheckForAutoUpdates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInfo", "", "onDestroy", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoRegionUpdateManagerHolder implements IAutoRegionManager {
    private IAutoRegionManager autoUpdateManager;

    /* JADX INFO: renamed from: com.amazon.geospatial.offline.AutoRegionUpdateManagerHolder$checkForAutoUpdates$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoRegionUpdateManagerHolder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.geospatial.offline.AutoRegionUpdateManagerHolder", f = "AutoRegionUpdateManagerHolder.kt", i = {0}, l = {16}, m = "checkForAutoUpdates", n = {"forceUpdate"}, nl = {17}, s = {"Z$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutoRegionUpdateManagerHolder.this.checkForAutoUpdates(false, this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.geospatial.offline.AutoRegionUpdateManagerHolder$forceCheckForAutoUpdates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutoRegionUpdateManagerHolder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.geospatial.offline.AutoRegionUpdateManagerHolder", f = "AutoRegionUpdateManagerHolder.kt", i = {}, l = {22}, m = "forceCheckForAutoUpdates", n = {}, nl = {23}, s = {}, v = 2)
    public static final class C13931 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C13931(Continuation<? super C13931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutoRegionUpdateManagerHolder.this.forceCheckForAutoUpdates(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.geospatial.offline.IAutoRegionManager
    public Object checkForAutoUpdates(boolean z2, Continuation<? super Unit> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            IAutoRegionManager iAutoRegionManager = this.autoUpdateManager;
            if (iAutoRegionManager != null) {
                anonymousClass1.Z$0 = z2;
                anonymousClass1.label = 1;
                if (iAutoRegionManager.checkForAutoUpdates(z2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Boxing.boxInt(MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "AutoUpdateManagerHolder: no backing IAutoRegionManager not set", null, null, 12, null));
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.geospatial.offline.IAutoRegionManager
    public Object forceCheckForAutoUpdates(Continuation<? super Unit> continuation) {
        C13931 c13931;
        if (continuation instanceof C13931) {
            c13931 = (C13931) continuation;
            int i2 = c13931.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c13931.label = i2 - Integer.MIN_VALUE;
            } else {
                c13931 = new C13931(continuation);
            }
        } else {
            c13931 = new C13931(continuation);
        }
        Object obj = c13931.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c13931.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            IAutoRegionManager iAutoRegionManager = this.autoUpdateManager;
            if (iAutoRegionManager != null) {
                c13931.label = 1;
                if (iAutoRegionManager.forceCheckForAutoUpdates(c13931) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Boxing.boxInt(MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "AutoUpdateManagerHolder: no backing IAutoRegionManager not set", null, null, 12, null));
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final IAutoRegionManager getAutoUpdateManager() {
        return this.autoUpdateManager;
    }

    @Override // com.amazon.geospatial.offline.IAutoRegionManager
    public String getInfo() {
        String info;
        IAutoRegionManager iAutoRegionManager = this.autoUpdateManager;
        if (iAutoRegionManager != null && (info = iAutoRegionManager.getInfo()) != null) {
            return info;
        }
        MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "AutoUpdateManagerHolder: no backing IAutoRegionManager not set", null, null, 12, null);
        return "Missing Region Auto Update Manger";
    }

    @Override // com.amazon.geospatial.offline.IAutoRegionManager
    public void onDestroy() {
        IAutoRegionManager iAutoRegionManager = this.autoUpdateManager;
        if (iAutoRegionManager != null) {
            iAutoRegionManager.onDestroy();
        } else {
            MLog.w$default(MLog.INSTANCE, PlatformExtensionsKt.getLOG_TAG(this), "AutoUpdateManagerHolder: onDestroy() backing IAutoRegionManager not set", null, null, 12, null);
        }
    }

    public final void setAutoUpdateManager(IAutoRegionManager iAutoRegionManager) {
        this.autoUpdateManager = iAutoRegionManager;
    }
}
