package coil3;

import android.content.Context;

/* JADX INFO: compiled from: SingletonImageLoader.android.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SingletonImageLoader_androidKt {
    public static final SingletonImageLoader.Factory applicationImageLoaderFactory(Context context) {
        Object applicationContext = context.getApplicationContext();
        if (applicationContext instanceof SingletonImageLoader.Factory) {
            return (SingletonImageLoader.Factory) applicationContext;
        }
        return null;
    }
}
