package com.amazon.rabbit.payments.common.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.data.stops.model.Stop;

/* JADX INFO: loaded from: classes16.dex */
public class StopTransaction {
    public final Money balanceDue;
    public final Stop stop;

    public StopTransaction(Stop stop, Money money) {
        this.stop = stop;
        this.balanceDue = money;
    }
}
