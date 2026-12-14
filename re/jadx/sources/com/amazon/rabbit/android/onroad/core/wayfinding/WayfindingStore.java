package com.amazon.rabbit.android.onroad.core.wayfinding;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: WayfindingStore.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010%\u001a\u00020&H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\rR\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\tX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR\u0018\u0010 \u001a\u00020!X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/wayfinding/WayfindingStore;", "", "primaryStopKey", "", "getPrimaryStopKey", "()Ljava/lang/String;", "setPrimaryStopKey", "(Ljava/lang/String;)V", "stopKeys", "", "getStopKeys", "()Ljava/util/Set;", "setStopKeys", "(Ljava/util/Set;)V", "substopKeys", "getSubstopKeys", "setSubstopKeys", "collectedSubstopKeys", "getCollectedSubstopKeys", "setCollectedSubstopKeys", "collectedTrIds", "getCollectedTrIds", "setCollectedTrIds", "finishedSubstopKeys", "getFinishedSubstopKeys", "setFinishedSubstopKeys", "reattemptableSubstopKeys", "getReattemptableSubstopKeys", "setReattemptableSubstopKeys", "selectedReattemptableSubstopKeys", "getSelectedReattemptableSubstopKeys", "setSelectedReattemptableSubstopKeys", "isScanV2Enabled", "", "()Z", "setScanV2Enabled", "(Z)V", "clear", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WayfindingStore {
    void clear();

    Set<String> getCollectedSubstopKeys();

    Set<String> getCollectedTrIds();

    Set<String> getFinishedSubstopKeys();

    String getPrimaryStopKey();

    Set<String> getReattemptableSubstopKeys();

    Set<String> getSelectedReattemptableSubstopKeys();

    Set<String> getStopKeys();

    Set<String> getSubstopKeys();

    boolean isScanV2Enabled();

    void setCollectedSubstopKeys(Set<String> set);

    void setCollectedTrIds(Set<String> set);

    void setFinishedSubstopKeys(Set<String> set);

    void setPrimaryStopKey(String str);

    void setReattemptableSubstopKeys(Set<String> set);

    void setScanV2Enabled(boolean z2);

    void setSelectedReattemptableSubstopKeys(Set<String> set);

    void setStopKeys(Set<String> set);

    void setSubstopKeys(Set<String> set);
}
