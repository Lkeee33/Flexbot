package com.amazon.rabbit.doorstepservices.android.data.cod.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.data.stops.model.Stop;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopTransaction.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/cod/model/StopTransaction;", "", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "balanceDue", "Lcom/amazon/rabbit/android/data/currency/Money;", "<init>", "(Lcom/amazon/rabbit/android/data/stops/model/Stop;Lcom/amazon/rabbit/android/data/currency/Money;)V", "getStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getBalanceDue", "()Lcom/amazon/rabbit/android/data/currency/Money;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopTransaction {
    private final Money balanceDue;
    private final Stop stop;

    public StopTransaction(Stop stop, Money balanceDue) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(balanceDue, "balanceDue");
        this.stop = stop;
        this.balanceDue = balanceDue;
    }

    public final Money getBalanceDue() {
        return this.balanceDue;
    }

    public final Stop getStop() {
        return this.stop;
    }
}
