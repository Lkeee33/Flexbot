package com.amazon.rabbit.dvic.kmp.impl.business.photostore;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: PhotoUploadDataSource.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH¦@¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH¦@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoUploadDataSource;", "", "fetchPhoto", "", "photoId", "Lkotlin/uuid/Uuid;", "(Lkotlin/uuid/Uuid;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetadata", "", "photoMetadata", "", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoMetadata;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMetadata", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetadata", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoUploadDataSource {
    Object fetchPhoto(Uuid uuid, Continuation<? super byte[]> continuation);

    Object getAllMetadata(Continuation<? super List<PhotoMetadata>> continuation);

    Object getMetadata(Uuid uuid, Continuation<? super PhotoMetadata> continuation);

    Object updateMetadata(List<PhotoMetadata> list, Continuation<? super Unit> continuation);
}
