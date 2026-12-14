package com.amazon.rabbit.android.onroad.core.substops;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubstopIndexerStore.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0011\u001a\u00020\u0012H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/substops/SubstopIndexerStore;", "", "primaryStopKey", "", "getPrimaryStopKey", "()Ljava/lang/String;", "setPrimaryStopKey", "(Ljava/lang/String;)V", "primaryStopSubstopKeys", "", "getPrimaryStopSubstopKeys", "()Ljava/util/Set;", "setPrimaryStopSubstopKeys", "(Ljava/util/Set;)V", "manuallyGroupedSubstopKeys", "getManuallyGroupedSubstopKeys", "setManuallyGroupedSubstopKeys", "clear", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SubstopIndexerStore {
    void clear();

    Set<String> getManuallyGroupedSubstopKeys();

    String getPrimaryStopKey();

    Set<String> getPrimaryStopSubstopKeys();

    void setManuallyGroupedSubstopKeys(Set<String> set);

    void setPrimaryStopKey(String str);

    void setPrimaryStopSubstopKeys(Set<String> set);
}
