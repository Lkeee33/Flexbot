package com.amazon.rabbit.platform.data;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: DataSyncSource.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010(\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/data/DataSyncSource;", ExifInterface.GPS_DIRECTION_TRUE, "", "getSyncData", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataSyncSource<T> {
    Iterator<T> getSyncData();
}
