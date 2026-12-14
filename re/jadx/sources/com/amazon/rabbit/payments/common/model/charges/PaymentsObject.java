package com.amazon.rabbit.payments.common.model.charges;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentsObject.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/payments/common/model/charges/PaymentsObject;", "", "chargeTypeMap", "", "Lcom/amazon/rabbit/payments/common/model/charges/ChargeType;", "Lcom/amazon/rabbit/payments/common/model/charges/IChargeType;", "<init>", "(Ljava/util/Map;)V", "getChargeTypeMap", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaymentsObject {
    private final Map<ChargeType, IChargeType> chargeTypeMap;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentsObject(Map<ChargeType, ? extends IChargeType> chargeTypeMap) {
        Intrinsics.checkNotNullParameter(chargeTypeMap, "chargeTypeMap");
        this.chargeTypeMap = chargeTypeMap;
    }

    public final Map<ChargeType, IChargeType> getChargeTypeMap() {
        return this.chargeTypeMap;
    }
}
