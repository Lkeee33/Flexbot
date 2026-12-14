package com.amazon.android.dagger.application;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import dagger.Module;
import dagger.Provides;

/* JADX INFO: loaded from: classes.dex */
@Module(library = true)
public class ContextModule {
    public static final String SHARED_PREFERENCES_NAME = "default";
    private final Context baseContext;

    public ContextModule(Context context) {
        this.baseContext = context;
    }

    @Provides
    public ActivityManager provideActivityManager() {
        return (ActivityManager) this.baseContext.getSystemService("activity");
    }

    @Provides
    public Application provideApplication() {
        return (Application) this.baseContext.getApplicationContext();
    }

    @Provides
    public AssetManager provideAssetManager() {
        return this.baseContext.getApplicationContext().getAssets();
    }

    @Provides
    public ConnectivityManager provideConnectivityManager() {
        return (ConnectivityManager) this.baseContext.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
    }

    @Provides
    public Context provideContext() {
        return this.baseContext.getApplicationContext();
    }

    @Provides
    public PackageManager providePackageManager() {
        return this.baseContext.getPackageManager();
    }

    @Provides
    public SharedPreferences provideSharedPreferences() {
        return this.baseContext.getApplicationContext().getSharedPreferences("default", 0);
    }

    @Provides
    public WifiManager provideWifiManager() {
        return (WifiManager) this.baseContext.getSystemService("wifi");
    }
}
