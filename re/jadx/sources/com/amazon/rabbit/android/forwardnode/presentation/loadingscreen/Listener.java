package com.amazon.rabbit.android.forwardnode.presentation.loadingscreen;

import com.amazon.rabbit.android.presentation.loadingscreen.LoadingScreenContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: WaitForItineraryRefreshTaskHandlerRouter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/loadingscreen/Listener;", "", "addLoadingScreenRouter", "", "childContract", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenContract;", "callTSMS", "forwardNodeId", "", "removeLoadingScreenRouter", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Listener {
    void addLoadingScreenRouter(LoadingScreenContract childContract);

    void callTSMS(String forwardNodeId);

    void removeLoadingScreenRouter();
}
