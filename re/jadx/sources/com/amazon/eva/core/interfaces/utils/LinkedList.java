package com.amazon.eva.core.interfaces.utils;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkedList.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH&R\u0014\u0010\u0003\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/utils/LinkedList;", ExifInterface.GPS_DIRECTION_TRUE, "", "first", "getFirst", "()Ljava/lang/Object;", "last", "getLast", MetricsConfigurationConstants.SIZE_KEY, "", "getSize", "()I", "toList", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LinkedList<T> {
    T getFirst();

    T getLast();

    int getSize();

    List<T> toList();
}
