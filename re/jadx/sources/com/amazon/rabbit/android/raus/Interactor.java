package com.amazon.rabbit.android.raus;

import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Interactor.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/raus/Interactor;", "", "triggerUpdate", "", "specifier", "Lcom/amazon/rabbit/android/raus/Specifier;", "listen", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/rabbit/android/raus/Info;", "start", "stop", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Interactor {
    Flow<Info> listen(Specifier specifier);

    void start();

    void stop();

    void triggerUpdate(Specifier specifier);
}
