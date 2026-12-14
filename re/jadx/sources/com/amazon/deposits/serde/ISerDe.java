package com.amazon.deposits.serde;

import com.amazon.deposits.exception.SerDeException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: ISerDe.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007H&¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u0004\u0018\u00010\n\"\u0004\b\u0000\u0010\u000b2\b\u0010\f\u001a\u0004\u0018\u0001H\u000bH&¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/deposits/serde/ISerDe;", "", "deserialize", "TOutput", "dataStream", "Ljava/io/InputStream;", "objectClass", "Ljava/lang/Class;", "(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object;", "serialize", "", "TInput", "data", "(Ljava/lang/Object;)Ljava/lang/String;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISerDe {
    <TOutput> TOutput deserialize(InputStream dataStream, Class<TOutput> objectClass) throws SerDeException;

    <TInput> String serialize(TInput data) throws SerDeException;
}
