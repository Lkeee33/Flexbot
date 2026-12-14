package coil3.network;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.annotation.RequiresApi;

/* JADX INFO: compiled from: ConnectivityChecker.kt */
/* JADX INFO: loaded from: classes22.dex */
@RequiresApi(23)
@SuppressLint({"MissingPermission"})
public final class ConnectivityCheckerApi23 implements ConnectivityChecker {
    public final ConnectivityManager connectivityManager;

    public ConnectivityCheckerApi23(ConnectivityManager connectivityManager) {
        this.connectivityManager = connectivityManager;
    }

    @Override // coil3.network.ConnectivityChecker
    public final boolean isOnline() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }
}
