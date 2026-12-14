package com.amazon.rabbit.android.raus;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import java.io.Closeable;

/* JADX INFO: compiled from: RausRepository.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/raus/RausRepository;", "Ljava/io/Closeable;", "get", "Lcom/amazon/rabbit/android/raus/RabbitAsset;", "name", "", "majorVersion", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "rabbitAsset", "cleanUp", "", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RausRepository extends Closeable {
    boolean cleanUp();

    RabbitAsset get(String name, int majorVersion);

    void save(RabbitAsset rabbitAsset);
}
