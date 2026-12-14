package com.amazon.rabbit.android.payments.sdk.business;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.payments.common.model.charges.ChargeType;
import com.amazon.rabbit.payments.common.model.charges.IChargeType;
import com.amazon.rabbit.payments.common.model.charges.PaymentsObject;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CodAmountCalculator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/business/CodAmountCalculator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getAmount", "Lcom/amazon/rabbit/android/data/currency/Money;", "paymentsObjects", "", "Lcom/amazon/rabbit/payments/common/model/charges/PaymentsObject;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CodAmountCalculator {
    private final String TAG = "CodAmountCalculator";

    /* JADX INFO: compiled from: CodAmountCalculator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChargeType.values().length];
            try {
                iArr[ChargeType.COD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChargeType.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChargeType.BUYBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public CodAmountCalculator() {
    }

    public final Money getAmount(List<PaymentsObject> paymentsObjects) {
        Intrinsics.checkNotNullParameter(paymentsObjects, "paymentsObjects");
        Money moneyAdd = Money.ZERO;
        Iterator<PaymentsObject> it = paymentsObjects.iterator();
        Money moneyAdd2 = moneyAdd;
        Money moneyAdd3 = moneyAdd2;
        while (it.hasNext()) {
            for (Map.Entry<ChargeType, IChargeType> entry : it.next().getChargeTypeMap().entrySet()) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[entry.getKey().ordinal()];
                if (i2 == 1) {
                    moneyAdd = moneyAdd.add(entry.getValue().getCharge());
                } else if (i2 == 2) {
                    moneyAdd3 = moneyAdd3.add(entry.getValue().getCharge());
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    moneyAdd2 = moneyAdd2.add(entry.getValue().getCharge());
                }
            }
        }
        try {
            Money moneyAdd4 = moneyAdd.add(moneyAdd2);
            Money moneyAdd5 = moneyAdd4.gt(Money.ZERO) ? moneyAdd4.add(moneyAdd3) : new Money(BigDecimal.ZERO, moneyAdd.currency);
            Intrinsics.checkNotNull(moneyAdd5);
            return moneyAdd5;
        } catch (IllegalArgumentException e2) {
            RLog.wtf(this.TAG, "getAmount illegal state exception: " + e2.getMessage());
            Money money = Money.ZERO;
            Intrinsics.checkNotNull(money);
            return money;
        }
    }
}
