package com.amazon.lastmile.mobile.notification;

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
import software.amazon.app.platform.scope.Scope;
import software.amazon.app.platform.scope.Scoped;
import software.amazon.app.platform.scope.coroutine.CoroutineScopeServiceKt;

/* JADX INFO: compiled from: NotificationServiceScoped.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/NotificationServiceScoped;", "Lsoftware/amazon/app/platform/scope/Scoped;", "notificationServiceImpl", "Lcom/amazon/lastmile/mobile/notification/NotificationServiceImpl;", "<init>", "(Lcom/amazon/lastmile/mobile/notification/NotificationServiceImpl;)V", "onEnterScope", "", "scope", "Lsoftware/amazon/app/platform/scope/Scope;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationServiceScoped implements Scoped {
    private final NotificationServiceImpl notificationServiceImpl;

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.notification.NotificationServiceScoped$onEnterScope$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationServiceScoped.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.lastmile.mobile.notification.NotificationServiceScoped$onEnterScope$1", f = "NotificationServiceScoped.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationServiceScoped.this.new AnonymousClass1(continuation);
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
                NotificationServiceImpl notificationServiceImpl = NotificationServiceScoped.this.notificationServiceImpl;
                this.label = 1;
                if (notificationServiceImpl.processNotifications(this) == coroutine_suspended) {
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

    public NotificationServiceScoped(NotificationServiceImpl notificationServiceImpl) {
        Intrinsics.checkNotNullParameter(notificationServiceImpl, "notificationServiceImpl");
        this.notificationServiceImpl = notificationServiceImpl;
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
