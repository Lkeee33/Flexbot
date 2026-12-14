package com.honeywell.aidc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.honeywell.IExecutor;
import java.util.EventListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class AidcManager {
    public static final int BARCODE_DEVICE_CONNECTED = 1;
    public static final int BARCODE_DEVICE_DISCONNECTED = 0;
    public AnonymousClass2 mConnection;
    public Context mContext;
    public IExecutor mService;
    private static Map<Class<?>, Map<Object, IExecutor>> sListeners = new HashMap();
    private static Map<Class<?>, Map<Object, Integer>> sListenerCounts = new HashMap();

    public interface BarcodeDeviceListener extends EventListener {
    }

    public interface CreatedCallback {
        void onCreated(AidcManager aidcManager);
    }

    static {
        sListeners.put(BarcodeDeviceListener.class, new HashMap());
        sListenerCounts.put(BarcodeDeviceListener.class, new HashMap());
    }

    public static void create(Context context, final CreatedCallback createdCallback) {
        DebugLog.d("Enter AidcManager.create()");
        if (context == null || createdCallback == null) {
            throw new IllegalArgumentException("The parameters cannot be null.");
        }
        final Context applicationContext = context.getApplicationContext();
        applicationContext.bindService(new Intent("com.honeywell.decode.DecodeService").setComponent(new ComponentName("com.intermec.datacollectionservice", "com.intermec.datacollectionservice.DataCollectionService")), new ServiceConnection() { // from class: com.honeywell.aidc.AidcManager.2
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                DebugLog.d("Enter onServiceConnected");
                IExecutor iExecutorAsInterface = IExecutor.Stub.asInterface(iBinder);
                AidcManager aidcManager = new AidcManager();
                DebugLog.d("Enter AidcManager constructor");
                aidcManager.mContext = applicationContext;
                aidcManager.mConnection = this;
                aidcManager.mService = iExecutorAsInterface;
                DebugLog.d("Exit AidcManager constructor");
                createdCallback.onCreated(aidcManager);
                DebugLog.d("Exit onServiceConnected");
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                DebugLog.d("Enter onServiceDisconnected");
                DebugLog.d("Exit onServiceDisconnected");
            }
        }, 1);
        DebugLog.d("Exit AidcManager constructor");
    }

    public final void finalize() throws Throwable {
        super.finalize();
        DebugLog.d("Enter AidcManager.close()");
        AnonymousClass2 anonymousClass2 = this.mConnection;
        if (anonymousClass2 != null) {
            this.mContext.unbindService(anonymousClass2);
            this.mConnection = null;
        }
        DebugLog.d("Exit AidcManager.close()");
    }
}
