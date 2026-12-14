package com.amazon.rabbit.android.raus;

import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000f\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/raus/Updater;", "", "specifier", "Lcom/amazon/rabbit/android/raus/Specifier;", "getSpecifier", "()Lcom/amazon/rabbit/android/raus/Specifier;", "getTimeSinceLastUpdate", "", "()Ljava/lang/Long;", "trigger", "", "listen", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/rabbit/android/raus/AssetSource;", "latest", "stop", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Updater {
    Specifier getSpecifier();

    Long getTimeSinceLastUpdate();

    AssetSource latest();

    Flow<AssetSource> listen();

    void stop();

    void trigger();
}
