package com.amazon.deposits.datasource;

import com.amazon.deposits.parser.IContentParser;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractDataSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\fH$R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/deposits/datasource/AbstractDataSource;", "TOutputDataType", "Lcom/amazon/deposits/datasource/IDataSource;", "parser", "Lcom/amazon/deposits/parser/IContentParser;", "dataClass", "Ljava/lang/Class;", "<init>", "(Lcom/amazon/deposits/parser/IContentParser;Ljava/lang/Class;)V", "getData", "()Ljava/lang/Object;", "getStreamedData", "Ljava/io/InputStream;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AbstractDataSource<TOutputDataType> implements IDataSource<TOutputDataType> {
    private final Class<TOutputDataType> dataClass;
    private final IContentParser parser;

    public AbstractDataSource(IContentParser parser, Class<TOutputDataType> dataClass) {
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(dataClass, "dataClass");
        this.parser = parser;
        this.dataClass = dataClass;
    }

    @Override // com.amazon.deposits.datasource.IDataSource
    public TOutputDataType getData() {
        InputStream streamedData = getStreamedData();
        if (streamedData == null) {
            return null;
        }
        return (TOutputDataType) this.parser.parse(streamedData, this.dataClass);
    }

    public abstract InputStream getStreamedData();
}
