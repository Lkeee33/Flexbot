package com.amazon.rabbit.dvic.kmp.impl.business.photostore;

import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PhotoAssetRepository.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH¦@¢\u0006\u0002\u0010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0014\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\r¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAssetRepository;", "", "store", "", "photoAsset", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAsset;", "photo", "", "(Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAsset;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetadata", "(Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPhoto", "id", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoAssetId;", "fetchPhoto-6GGyTvA", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "delete-6GGyTvA", "deleteAll", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoAssetRepository {
    /* JADX INFO: renamed from: delete-6GGyTvA */
    Object mo18900delete6GGyTvA(String str, Continuation<? super Unit> continuation);

    Object deleteAll(Continuation<? super Unit> continuation);

    Object fetchAll(Continuation<? super List<PhotoAsset>> continuation);

    /* JADX INFO: renamed from: fetchPhoto-6GGyTvA */
    Object mo18901fetchPhoto6GGyTvA(String str, Continuation<? super byte[]> continuation);

    Object store(PhotoAsset photoAsset, byte[] bArr, Continuation<? super Unit> continuation);

    Object updateMetadata(PhotoAsset photoAsset, Continuation<? super Unit> continuation);
}
