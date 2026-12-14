package com.amazon.deposits.datasource;

import kotlin.Metadata;

/* JADX INFO: compiled from: IDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/deposits/datasource/IDataSource;", "TOutputDataType", "", "getData", "()Ljava/lang/Object;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDataSource<TOutputDataType> {
    TOutputDataType getData();
}
