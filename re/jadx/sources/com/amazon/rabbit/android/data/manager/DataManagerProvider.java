package com.amazon.rabbit.android.data.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 2)
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/manager/DataManagerProvider;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "getDataManager", "Lcom/amazon/rabbit/android/data/manager/DataManager;", "dataLoader", "Lcom/amazon/rabbit/android/data/manager/DataManager$DataLoader;", "refreshStrategy", "Lcom/amazon/rabbit/android/data/manager/DataManager$RefreshStrategy;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DataManagerProvider<T> {
    public static final int $stable = 0;

    public final DataManager<T> getDataManager(DataManager.DataLoader<T> dataLoader, DataManager.RefreshStrategy<T> refreshStrategy) {
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        Intrinsics.checkNotNullParameter(refreshStrategy, "refreshStrategy");
        return DataManager.INSTANCE.initDataManager(dataLoader, refreshStrategy);
    }
}
