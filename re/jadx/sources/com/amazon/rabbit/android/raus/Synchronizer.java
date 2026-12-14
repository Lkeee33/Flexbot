package com.amazon.rabbit.android.raus;

import kotlin.Result;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/raus/Synchronizer;", "Lcom/amazon/rabbit/android/raus/Updater;", "synchronize", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "Lcom/amazon/rabbit/android/raus/AssetSource;", "timeout", "", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Synchronizer extends Updater {
    Deferred<Result<AssetSource>> synchronize(long timeout);
}
