package com.amazon.rabbit.dvic.kmp.impl.business.photostore;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PhotoUploader.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoUploader;", "", "upload", "", "photoDataStore", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoUploadDataSource;", "(Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoUploadDataSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoUploader {
    Object upload(PhotoUploadDataSource photoUploadDataSource, Continuation<? super Unit> continuation);
}
