package com.amazon.rabbit.android.dvic.business.photostore;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PhotoUploader.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoUploader;", "", "setDataSource", "", "dataSource", "Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoUploadDataSource;", "upload", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoUploader {
    void setDataSource(PhotoUploadDataSource dataSource);

    Object upload(Continuation<? super Unit> continuation);
}
