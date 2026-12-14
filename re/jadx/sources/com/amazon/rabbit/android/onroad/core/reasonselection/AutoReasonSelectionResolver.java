package com.amazon.rabbit.android.onroad.core.reasonselection;

import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoReasonSelectionResolver.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/reasonselection/AutoReasonSelectionResolver;", "", "resolve", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/android/onroad/core/reasonselection/AutoReasonSelectionInput;", "listener", "Lcom/amazon/rabbit/android/onroad/core/reasonselection/AutoReasonSelectionResolver$Listener;", "Listener", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AutoReasonSelectionResolver {

    /* JADX INFO: compiled from: AutoReasonSelectionResolver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/reasonselection/AutoReasonSelectionResolver$Listener;", "", "onOptionsGenerated", "", "output", "Lcom/amazon/rabbit/android/onroad/core/reasonselection/AutoReasonSelectionOutput;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onOptionsGenerated(AutoReasonSelectionOutput output);
    }

    void resolve(AutoReasonSelectionInput input, Listener listener);
}
