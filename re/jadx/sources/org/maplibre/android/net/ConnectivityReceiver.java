package org.maplibre.android.net;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.maplibre.android.log.Logger;

/* JADX INFO: loaded from: classes21.dex */
public class ConnectivityReceiver extends BroadcastReceiver {

    @SuppressLint({"StaticFieldLeak"})
    private static ConnectivityReceiver INSTANCE = null;
    private static final String LOG_CONNECTED = "connected - true";
    private static final String LOG_NOT_CONNECTED = "connected - false";
    private static final String TAG = "Mbgl-ConnectivityReceiver";
    public int activationCounter;

    @Nullable
    public Boolean connected;
    public Context context;

    @NonNull
    public CopyOnWriteArrayList listeners;

    public static synchronized ConnectivityReceiver instance(@NonNull Context context) {
        try {
            if (INSTANCE == null) {
                Context applicationContext = context.getApplicationContext();
                ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                connectivityReceiver.listeners = copyOnWriteArrayList;
                connectivityReceiver.context = applicationContext;
                INSTANCE = connectivityReceiver;
                copyOnWriteArrayList.add(new NativeConnectivityListener());
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    @UiThread
    public final void deactivate() {
        int i2 = this.activationCounter - 1;
        this.activationCounter = i2;
        if (i2 == 0) {
            this.context.unregisterReceiver(INSTANCE);
        }
    }

    public final boolean isNetworkActive() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY)).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void notifyListeners(boolean z2) {
        Logger.v(TAG, z2 ? LOG_CONNECTED : LOG_NOT_CONNECTED);
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ConnectivityListener) it.next()).onNetworkStateChanged(z2);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, Intent intent) {
        if (this.connected != null) {
            return;
        }
        notifyListeners(isNetworkActive());
    }
}
