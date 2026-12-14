package com.amazon.rabbit.platform.tasks;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: HistoryManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u000f\u0010\u0004\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\tJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\bH&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/HistoryManager;", "K", ExifInterface.GPS_DIRECTION_TRUE, "", "getHistory", "()Ljava/lang/Object;", "popToBeginning", "id", "", "(Ljava/lang/String;)Ljava/lang/Object;", "getPrevious", "addItem", "", "item", "(Ljava/lang/String;Ljava/lang/Object;)V", "removeCycles", "stateName", "hasHistoryItems", "", "clearHistoryById", "interpreterId", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HistoryManager<K, T> {
    void addItem(String id, T item);

    void clearHistoryById(String interpreterId);

    K getHistory();

    T getPrevious(String id);

    boolean hasHistoryItems();

    T popToBeginning(String id);

    void removeCycles(String stateName, String id);
}
