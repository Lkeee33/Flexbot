package com.amazon.rabbit.android.util;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.google.common.io.ByteStreams;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleFileStorage.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/util/SimpleFileStorage;", "", "mContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "readBytes", "", "filename", "", "writeBytes", "", "encodedBytes", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimpleFileStorage {
    private final Context mContext;
    public static final int $stable = 8;
    private static final String TAG = "SimpleFileStorage";

    @Inject
    public SimpleFileStorage(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
    }

    public final byte[] readBytes(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        try {
            FileInputStream fileInputStreamOpenFileInput = this.mContext.openFileInput(filename);
            byte[] byteArray = ByteStreams.toByteArray(fileInputStreamOpenFileInput);
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            fileInputStreamOpenFileInput.close();
            return byteArray;
        } catch (IOException e2) {
            RLog.e(TAG, "Failed to read file", e2);
            return null;
        }
    }

    public final boolean writeBytes(String filename, byte[] encodedBytes) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(encodedBytes, "encodedBytes");
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = this.mContext.openFileOutput(filename, 0);
            fileOutputStreamOpenFileOutput.write(encodedBytes);
            fileOutputStreamOpenFileOutput.close();
            return true;
        } catch (IOException e2) {
            RLog.e(TAG, "Failed to write file", e2);
            return false;
        }
    }
}
