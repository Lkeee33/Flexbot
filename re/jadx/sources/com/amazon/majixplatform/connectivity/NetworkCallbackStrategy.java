package com.amazon.majixplatform.connectivity;

import android.net.ConnectivityManager;
import android.os.Handler;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectivityMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/connectivity/NetworkCallbackStrategy;", "", "name", "", "getName", "()Ljava/lang/String;", "register", "", "connectivityManager", "Landroid/net/ConnectivityManager;", "handler", "Landroid/os/Handler;", "unregister", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NetworkCallbackStrategy {
    String getName();

    void register(ConnectivityManager connectivityManager, Handler handler);

    void unregister(ConnectivityManager connectivityManager);
}
