package com.google.androidbrowserhelper.trusted.splashscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.TrustedWebUtils;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes12.dex */
public final class SplashImageTransferTask {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String FILE_NAME = "splash_image.png";
    private static final String FOLDER_NAME = "twa_splash";
    private static final String PREFS_FILE = "splashImagePrefs";
    private static final String PREF_LAST_UPDATE_TIME = "lastUpdateTime";
    private static final String TAG = "SplashImageTransferTask";

    @SuppressLint({"StaticFieldLeak"})
    public final AnonymousClass1 mAsyncTask = new AsyncTask<Void, Void, Boolean>() { // from class: com.google.androidbrowserhelper.trusted.splashscreens.SplashImageTransferTask.1
        @Override // android.os.AsyncTask
        public final Boolean doInBackground(Void[] voidArr) {
            Boolean boolValueOf;
            if (isCancelled()) {
                return Boolean.FALSE;
            }
            SplashImageTransferTask splashImageTransferTask = SplashImageTransferTask.this;
            File file = new File(splashImageTransferTask.mContext.getFilesDir(), SplashImageTransferTask.FOLDER_NAME);
            if (!file.exists() && !file.mkdir()) {
                Log.w(SplashImageTransferTask.TAG, "Failed to create a directory for storing a splash image");
                return Boolean.FALSE;
            }
            File file2 = new File(file, SplashImageTransferTask.FILE_NAME);
            SharedPreferences sharedPreferences = splashImageTransferTask.mContext.getSharedPreferences(SplashImageTransferTask.PREFS_FILE, 0);
            try {
                long j2 = splashImageTransferTask.mContext.getPackageManager().getPackageInfo(splashImageTransferTask.mContext.getPackageName(), 0).lastUpdateTime;
                if (file2.exists() && j2 == sharedPreferences.getLong(SplashImageTransferTask.PREF_LAST_UPDATE_TIME, 0L)) {
                    return Boolean.valueOf(TrustedWebUtils.transferSplashImage(splashImageTransferTask.mContext, file2, splashImageTransferTask.mAuthority, splashImageTransferTask.mProviderPackage, splashImageTransferTask.mSession));
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        if (isCancelled()) {
                            boolValueOf = Boolean.FALSE;
                        } else {
                            splashImageTransferTask.mBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            fileOutputStream.flush();
                            sharedPreferences.edit().putLong(SplashImageTransferTask.PREF_LAST_UPDATE_TIME, j2).commit();
                            boolValueOf = isCancelled() ? Boolean.FALSE : Boolean.valueOf(TrustedWebUtils.transferSplashImage(splashImageTransferTask.mContext, file2, splashImageTransferTask.mAuthority, splashImageTransferTask.mProviderPackage, splashImageTransferTask.mSession));
                        }
                        fileOutputStream.close();
                        return boolValueOf;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            } catch (PackageManager.NameNotFoundException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Boolean bool) {
            Boolean bool2 = bool;
            SplashImageTransferTask splashImageTransferTask = SplashImageTransferTask.this;
            if (splashImageTransferTask.mCallback == null || isCancelled()) {
                return;
            }
            splashImageTransferTask.mCallback.onFinished(bool2.booleanValue());
        }
    };
    public final String mAuthority;
    public final Bitmap mBitmap;

    @Nullable
    public Callback mCallback;
    public final Context mContext;
    public final String mProviderPackage;
    public final CustomTabsSession mSession;

    public interface Callback {
        void onFinished(boolean z2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.androidbrowserhelper.trusted.splashscreens.SplashImageTransferTask$1] */
    public SplashImageTransferTask(Context context, Bitmap bitmap, String str, CustomTabsSession customTabsSession, String str2) {
        this.mContext = context.getApplicationContext();
        this.mBitmap = bitmap;
        this.mAuthority = str;
        this.mSession = customTabsSession;
        this.mProviderPackage = str2;
    }
}
