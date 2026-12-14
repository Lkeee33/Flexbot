package com.amazon.rabbit.avd.business.keystore;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PublicKeyStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\n¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/avd/business/keystore/KeyStorage;", ExifInterface.GPS_DIRECTION_TRUE, "", "write", "", "key", "", "value", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface KeyStorage<T> {
    Object delete(String str, Continuation<? super Unit> continuation);

    Object read(String str, Continuation<? super T> continuation);

    Object write(String str, T t2, Continuation<? super Unit> continuation);
}
