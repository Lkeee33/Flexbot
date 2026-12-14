package com.amazon.deposits.validator;

import com.amazon.deposits.exception.TotalRefundAmountExceededException;
import com.amazon.deposits.model.DepositRefundOrder;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalRefundAmountExceededValidator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/deposits/validator/TotalRefundAmountExceededValidator;", "Lcom/amazon/deposits/validator/IDepositRefundOrderValidator;", "cap", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getCap", "()Ljava/math/BigDecimal;", "validate", "", "refundOrder", "Lcom/amazon/deposits/model/DepositRefundOrder;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalRefundAmountExceededValidator implements IDepositRefundOrderValidator {
    private final BigDecimal cap;

    public TotalRefundAmountExceededValidator(BigDecimal cap) {
        Intrinsics.checkNotNullParameter(cap, "cap");
        if (BigDecimal.ZERO.compareTo(cap) != -1) {
            throw new IllegalArgumentException("Cap must be > 0");
        }
        this.cap = cap;
    }

    public final BigDecimal getCap() {
        return this.cap;
    }

    @Override // com.amazon.deposits.validator.IDepositRefundOrderValidator
    public void validate(DepositRefundOrder refundOrder) throws TotalRefundAmountExceededException {
        Intrinsics.checkNotNullParameter(refundOrder, "refundOrder");
        BigDecimal amount = refundOrder.getTotalRefundAmount().getAmount();
        if (amount.compareTo(this.cap) <= 0) {
            return;
        }
        throw new TotalRefundAmountExceededException("Order: '" + refundOrder.getId() + "' with refund amount: " + amount + " exceeded cap:" + this.cap);
    }
}
