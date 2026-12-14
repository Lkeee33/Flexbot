package com.amazon.deposits.converter;

import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: IConverter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/deposits/converter/IConverter;", "TInput", "TOutput", "", "convert", HistoryManagerImpl.INPUT_KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IConverter<TInput, TOutput> {
    TOutput convert(TInput input);
}
