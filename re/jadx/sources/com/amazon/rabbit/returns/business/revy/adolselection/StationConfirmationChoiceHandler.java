package com.amazon.rabbit.returns.business.revy.adolselection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import v.f$$ExternalSyntheticLambda3;

/* JADX INFO: compiled from: StationConfirmationChoiceHandler.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/StationConfirmationChoiceHandler;", "", "onReturnNow", "Lkotlin/Function0;", "", "onReturnLater", "notifyDismissed", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "resolved", "", "onReturnNowClicked", "onReturnLaterClicked", "onDismissed", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StationConfirmationChoiceHandler {
    private final Function0<Unit> notifyDismissed;
    private final Function0<Unit> onReturnLater;
    private final Function0<Unit> onReturnNow;
    private boolean resolved;

    public StationConfirmationChoiceHandler(Function0<Unit> onReturnNow, Function0<Unit> onReturnLater, Function0<Unit> notifyDismissed) {
        Intrinsics.checkNotNullParameter(onReturnNow, "onReturnNow");
        Intrinsics.checkNotNullParameter(onReturnLater, "onReturnLater");
        Intrinsics.checkNotNullParameter(notifyDismissed, "notifyDismissed");
        this.onReturnNow = onReturnNow;
        this.onReturnLater = onReturnLater;
        this.notifyDismissed = notifyDismissed;
    }

    public /* synthetic */ StationConfirmationChoiceHandler(Function0 function0, Function0 function1, Function0 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, (i2 & 4) != 0 ? new f$$ExternalSyntheticLambda3(6) : function2);
    }

    public final void onDismissed() {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.notifyDismissed.invoke();
    }

    public final void onReturnLaterClicked() {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.onReturnLater.invoke();
    }

    public final void onReturnNowClicked() {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.onReturnNow.invoke();
    }
}
