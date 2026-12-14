package org.maplibre.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import java.io.File;
import org.maplibre.android.constants.MapLibreConstants;
import org.maplibre.android.log.Logger;
import org.maplibre.android.storage.FileSource;

/* JADX INFO: loaded from: classes21.dex */
public class FileUtils {
    private static final String TAG = "Mbgl-FileUtils";

    public static class CheckFileWritePermissionTask extends AsyncTask<File, Void, Boolean> {

        @NonNull
        public final FileSource.AnonymousClass1 listener;

        public CheckFileWritePermissionTask(@NonNull FileSource.AnonymousClass1 anonymousClass1) {
            this.listener = anonymousClass1;
        }

        @Override // android.os.AsyncTask
        public final Boolean doInBackground(File[] fileArr) {
            try {
                return Boolean.valueOf(fileArr[0].canWrite());
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            FileSource.AnonymousClass1 anonymousClass1 = this.listener;
            String strConcat = "Path is not writable: ".concat(anonymousClass1.val$path);
            Logger.e("Mbgl-FileSource", strConcat);
            anonymousClass1.val$callback.onError(strConcat);
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            FileSource.AnonymousClass1 anonymousClass1 = this.listener;
            if (!zBooleanValue) {
                String strConcat = "Path is not writable: ".concat(anonymousClass1.val$path);
                Logger.e("Mbgl-FileSource", strConcat);
                anonymousClass1.val$callback.onError(strConcat);
            } else {
                Context context = anonymousClass1.val$applicationContext;
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(MapLibreConstants.MAPLIBRE_SHARED_PREFERENCES, 0).edit();
                String str = anonymousClass1.val$path;
                editorEdit.putString("fileSourceResourcesCachePath", str);
                editorEdit.apply();
                FileSource.internalSetResourcesCachePath(context, str, anonymousClass1.val$callback);
            }
        }
    }

    public static void deleteFile(@NonNull final String str) {
        new Thread(new Runnable() { // from class: org.maplibre.android.utils.FileUtils.1
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                try {
                    File file = new File(str2);
                    if (file.exists()) {
                        if (file.delete()) {
                            Logger.d(FileUtils.TAG, "File deleted to save space: " + str2);
                        } else {
                            Logger.e(FileUtils.TAG, "Failed to delete file: " + str2);
                        }
                    }
                } catch (Exception e2) {
                    Logger.e(FileUtils.TAG, "Failed to delete file: ", e2);
                }
            }
        }).start();
    }
}
