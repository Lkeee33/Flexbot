package com.amazon.deposits.validator;

import com.amazon.deposits.exception.BizException;
import com.amazon.deposits.model.DepositRefundOrder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChainedDepositRefundOrderValidator.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/amazon/deposits/validator/ChainedDepositRefundOrderValidator;", "Lcom/amazon/deposits/validator/IDepositRefundOrderValidator;", "validators", "", "<init>", "(Ljava/util/List;)V", "underlyingValidators", "getUnderlyingValidators", "()Ljava/util/List;", "validate", "", "refundOrder", "Lcom/amazon/deposits/model/DepositRefundOrder;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChainedDepositRefundOrderValidator implements IDepositRefundOrderValidator {
    private final List<IDepositRefundOrderValidator> underlyingValidators;

    /* JADX WARN: Multi-variable type inference failed */
    public ChainedDepositRefundOrderValidator(List<? extends IDepositRefundOrderValidator> validators) {
        Intrinsics.checkNotNullParameter(validators, "validators");
        if (validators.isEmpty()) {
            throw new IllegalArgumentException("Validator List must be non-empty");
        }
        this.underlyingValidators = validators;
    }

    public final List<IDepositRefundOrderValidator> getUnderlyingValidators() {
        return this.underlyingValidators;
    }

    @Override // com.amazon.deposits.validator.IDepositRefundOrderValidator
    public void validate(DepositRefundOrder refundOrder) throws BizException {
        Intrinsics.checkNotNullParameter(refundOrder, "refundOrder");
        Iterator<IDepositRefundOrderValidator> it = this.underlyingValidators.iterator();
        while (it.hasNext()) {
            it.next().validate(refundOrder);
        }
    }
}
