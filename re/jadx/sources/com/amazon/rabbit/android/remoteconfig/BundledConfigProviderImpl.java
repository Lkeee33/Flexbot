package com.amazon.rabbit.android.remoteconfig;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.remoteconfig.api.BundledConfigProvider;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BundledConfigProviderImpl.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/remoteconfig/BundledConfigProviderImpl;", "Lcom/amazon/rabbit/remoteconfig/api/BundledConfigProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "getBundledConfigBytes", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BundledConfigProviderImpl implements BundledConfigProvider {
    private static final String BUNDLED_CONFIG_PATH = "config/remoteConfiguration.json";
    private static final String TAG = "BundledConfigProvider";
    private final Context appContext;
    public static final int $stable = 8;

    public BundledConfigProviderImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    @Override // com.amazon.rabbit.remoteconfig.api.BundledConfigProvider
    public byte[] getBundledConfigBytes() {
        try {
            InputStream inputStreamOpen = this.appContext.getAssets().open(BUNDLED_CONFIG_PATH);
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                CloseableKt.closeFinally(inputStreamOpen, null);
                Log.i(TAG, "Read bundled config: " + bytes.length + " bytes");
                return bytes;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (IOException e2) {
            MotionLayout$$ExternalSyntheticOutline0.m("Failed to read bundled config: ", e2.getMessage(), TAG);
            return null;
        }
    }
}
