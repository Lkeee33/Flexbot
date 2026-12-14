package com.amazon.rabbit.doorstepservices.business.exchange.standardize;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.ItemQuestionsContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchItemQuestionsContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/standardize/FetchItemQuestionsResult;", "", "exchangeItems", "", "Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;", "<init>", "(Ljava/util/List;)V", "getExchangeItems$RabbitAndroidDoorStepServices_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchItemQuestionsResult {
    private final List<ItemQuestionsContract> exchangeItems;

    public FetchItemQuestionsResult(List<ItemQuestionsContract> exchangeItems) {
        Intrinsics.checkNotNullParameter(exchangeItems, "exchangeItems");
        this.exchangeItems = exchangeItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchItemQuestionsResult copy$default(FetchItemQuestionsResult fetchItemQuestionsResult, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = fetchItemQuestionsResult.exchangeItems;
        }
        return fetchItemQuestionsResult.copy(list);
    }

    public final List<ItemQuestionsContract> component1$RabbitAndroidDoorStepServices_release() {
        return this.exchangeItems;
    }

    public final FetchItemQuestionsResult copy(List<ItemQuestionsContract> exchangeItems) {
        Intrinsics.checkNotNullParameter(exchangeItems, "exchangeItems");
        return new FetchItemQuestionsResult(exchangeItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FetchItemQuestionsResult) && Intrinsics.areEqual(this.exchangeItems, ((FetchItemQuestionsResult) other).exchangeItems);
    }

    public final List<ItemQuestionsContract> getExchangeItems$RabbitAndroidDoorStepServices_release() {
        return this.exchangeItems;
    }

    public int hashCode() {
        return this.exchangeItems.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("FetchItemQuestionsResult(exchangeItems=", CrashDetailKeys.CLOSED_PARENTHESIS, this.exchangeItems);
    }
}
