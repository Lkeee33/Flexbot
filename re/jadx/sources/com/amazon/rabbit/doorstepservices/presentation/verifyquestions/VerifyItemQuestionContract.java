package com.amazon.rabbit.doorstepservices.presentation.verifyquestions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.ItemQuestionsContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerifyItemQuestionContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/verifyquestions/VerifyItemQuestionContract;", "", "exchangeItem", "Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;)V", "getExchangeItem$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/business/ItemQuestionsContract;", "component1", "component1$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VerifyItemQuestionContract {
    private final ItemQuestionsContract exchangeItem;

    public VerifyItemQuestionContract(ItemQuestionsContract exchangeItem) {
        Intrinsics.checkNotNullParameter(exchangeItem, "exchangeItem");
        this.exchangeItem = exchangeItem;
    }

    public static /* synthetic */ VerifyItemQuestionContract copy$default(VerifyItemQuestionContract verifyItemQuestionContract, ItemQuestionsContract itemQuestionsContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itemQuestionsContract = verifyItemQuestionContract.exchangeItem;
        }
        return verifyItemQuestionContract.copy(itemQuestionsContract);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final ItemQuestionsContract getExchangeItem() {
        return this.exchangeItem;
    }

    public final VerifyItemQuestionContract copy(ItemQuestionsContract exchangeItem) {
        Intrinsics.checkNotNullParameter(exchangeItem, "exchangeItem");
        return new VerifyItemQuestionContract(exchangeItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VerifyItemQuestionContract) && Intrinsics.areEqual(this.exchangeItem, ((VerifyItemQuestionContract) other).exchangeItem);
    }

    public final ItemQuestionsContract getExchangeItem$RabbitAndroidDoorStepServices_release() {
        return this.exchangeItem;
    }

    public int hashCode() {
        return this.exchangeItem.hashCode();
    }

    public String toString() {
        return "VerifyItemQuestionContract(exchangeItem=" + this.exchangeItem + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
