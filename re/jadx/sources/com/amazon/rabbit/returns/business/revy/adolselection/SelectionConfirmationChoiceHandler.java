package com.amazon.rabbit.returns.business.revy.adolselection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectionConfirmationChoiceHandler.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/SelectionConfirmationChoiceHandler;", "", "onConfirm", "Lkotlin/Function0;", "", "onNevermind", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "resolved", "", "onConfirmClicked", "onNevermindClicked", "onDismissed", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectionConfirmationChoiceHandler {
    private final Function0<Unit> onConfirm;
    private final Function0<Unit> onNevermind;
    private boolean resolved;

    public SelectionConfirmationChoiceHandler(Function0<Unit> onConfirm, Function0<Unit> onNevermind) {
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onNevermind, "onNevermind");
        this.onConfirm = onConfirm;
        this.onNevermind = onNevermind;
    }

    public final void onConfirmClicked() {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.onConfirm.invoke();
    }

    public final void onDismissed() {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.onNevermind.invoke();
    }

    public final void onNevermindClicked() {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.onNevermind.invoke();
    }
}
