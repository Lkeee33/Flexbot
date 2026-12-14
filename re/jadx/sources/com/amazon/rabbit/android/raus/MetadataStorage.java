package com.amazon.rabbit.android.raus;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetadataStorage.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eJ\u001e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/raus/MetadataStorage;", "", "context", "Landroid/content/Context;", "featureName", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "get", "Lcom/amazon/rabbit/android/raus/Metadata;", "name", "majorVersion", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "metadata", "saveLastUpdateTimestamp", "timestampMillis", "", "getLastUpdateTimestamp", "clear", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetadataStorage {
    private final Context context;
    private final SharedPreferences sharedPreferences;

    public MetadataStorage(Context context, String featureName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences("raus-" + featureName, 0);
    }

    public final void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    public final Metadata get(String name, int majorVersion) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i2 = this.sharedPreferences.getInt(name + "-" + majorVersion, -1);
        if (i2 == -1) {
            return null;
        }
        return new Metadata(name, new CompleteVersion(majorVersion, i2));
    }

    public final Context getContext() {
        return this.context;
    }

    public final long getLastUpdateTimestamp(String name, int majorVersion) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.sharedPreferences.getLong(name + "-" + majorVersion + "-lastUpdateTs", -1L);
    }

    public final void save(Metadata metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        String strM = CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(metadata.getCompleteVersion().getMajor(), metadata.getName(), "-");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putInt(strM, metadata.getCompleteVersion().getMinor());
        editorEdit.apply();
    }

    public final void saveLastUpdateTimestamp(String name, int majorVersion, long timestampMillis) {
        Intrinsics.checkNotNullParameter(name, "name");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(name + "-" + majorVersion + "-lastUpdateTs", timestampMillis);
        editorEdit.apply();
    }
}
