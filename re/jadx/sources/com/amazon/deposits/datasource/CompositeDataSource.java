package com.amazon.deposits.datasource;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/deposits/datasource/CompositeDataSource;", "TOutputDataType", "Lcom/amazon/deposits/datasource/IDataSource;", "dataSources", "", "<init>", "(Ljava/util/List;)V", "underlyingDataSources", "getUnderlyingDataSources", "()Ljava/util/List;", "getData", "()Ljava/lang/Object;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CompositeDataSource<TOutputDataType> implements IDataSource<TOutputDataType> {
    private final List<IDataSource<TOutputDataType>> underlyingDataSources;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeDataSource(List<? extends IDataSource<TOutputDataType>> dataSources) {
        Intrinsics.checkNotNullParameter(dataSources, "dataSources");
        if (dataSources.isEmpty()) {
            throw new IllegalArgumentException("DataSources List must be non-empty");
        }
        this.underlyingDataSources = dataSources;
    }

    @Override // com.amazon.deposits.datasource.IDataSource
    public TOutputDataType getData() {
        Iterator<IDataSource<TOutputDataType>> it = this.underlyingDataSources.iterator();
        while (it.hasNext()) {
            TOutputDataType data = it.next().getData();
            if (data != null) {
                return data;
            }
        }
        return null;
    }

    public final List<IDataSource<TOutputDataType>> getUnderlyingDataSources() {
        return this.underlyingDataSources;
    }
}
