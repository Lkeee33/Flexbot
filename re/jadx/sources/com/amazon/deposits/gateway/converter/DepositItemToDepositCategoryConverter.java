package com.amazon.deposits.gateway.converter;

import com.amazon.deposits.converter.IConverter;
import com.amazon.deposits.gateway.model.DepositCategory;
import com.amazon.deposits.gateway.model.DepositRefundAmount;
import com.amazon.deposits.model.IDepositItem;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemToDepositCategoryConverter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/deposits/gateway/converter/DepositItemToDepositCategoryConverter;", "Lcom/amazon/deposits/converter/IConverter;", "Lcom/amazon/deposits/model/IDepositItem;", "Lcom/amazon/deposits/gateway/model/DepositCategory;", "<init>", "()V", "convert", HistoryManagerImpl.INPUT_KEY, "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DepositItemToDepositCategoryConverter implements IConverter<IDepositItem, DepositCategory> {
    @Override // com.amazon.deposits.converter.IConverter
    public DepositCategory convert(IDepositItem input) {
        Intrinsics.checkNotNullParameter(input, "input");
        DepositCategory depositCategory = new DepositCategory();
        depositCategory.setId(input.getId());
        depositCategory.setName(input.getName());
        DepositRefundAmount depositRefundAmount = new DepositRefundAmount();
        depositRefundAmount.setPrice(input.getRefundAmount().getAmount());
        String string = input.getRefundAmount().getCurrencyUnit().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        depositRefundAmount.setCurrency(string);
        depositCategory.setRefundAmount(depositRefundAmount);
        return depositCategory;
    }
}
