package com.amazon.rabbit.returns.business.revy.adolselection;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ADOLAssignmentConfirming.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u000e\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0004¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLAssignmentConfirming;", "", "refreshItinerary", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReturnToADOLStopKey", "", "hasReturnToADOLActivity", "isADOLAlreadyConfirmed", "awaitItineraryUpdate", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ADOLAssignmentConfirming {

    /* JADX INFO: compiled from: ADOLAssignmentConfirming.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object awaitItineraryUpdate(ADOLAssignmentConfirming aDOLAssignmentConfirming, Continuation<? super Unit> continuation) {
            return ADOLAssignmentConfirming.super.awaitItineraryUpdate(continuation);
        }

        @Deprecated
        public static boolean hasReturnToADOLActivity(ADOLAssignmentConfirming aDOLAssignmentConfirming) {
            return ADOLAssignmentConfirming.super.hasReturnToADOLActivity();
        }

        @Deprecated
        public static boolean isADOLAlreadyConfirmed(ADOLAssignmentConfirming aDOLAssignmentConfirming) {
            return ADOLAssignmentConfirming.super.isADOLAlreadyConfirmed();
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming$awaitItineraryUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: ADOLAssignmentConfirming.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.rabbit.returns.business.revy.adolselection.ADOLAssignmentConfirming", f = "ADOLAssignmentConfirming.kt", i = {0}, l = {70}, m = "awaitItineraryUpdate$suspendImpl", n = {"$this"}, nl = {-1}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ADOLAssignmentConfirming.awaitItineraryUpdate$suspendImpl(ADOLAssignmentConfirming.this, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object awaitItineraryUpdate$suspendImpl(ADOLAssignmentConfirming aDOLAssignmentConfirming, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = aDOLAssignmentConfirming.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = aDOLAssignmentConfirming.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(aDOLAssignmentConfirming);
            anonymousClass1.label = 1;
            if (DelayKt.awaitCancellation(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    default Object awaitItineraryUpdate(Continuation<? super Unit> continuation) {
        return awaitItineraryUpdate$suspendImpl(this, continuation);
    }

    String getReturnToADOLStopKey();

    default boolean hasReturnToADOLActivity() {
        return getReturnToADOLStopKey() != null;
    }

    default boolean isADOLAlreadyConfirmed() {
        return false;
    }

    Object refreshItinerary(Continuation<? super Boolean> continuation);
}
