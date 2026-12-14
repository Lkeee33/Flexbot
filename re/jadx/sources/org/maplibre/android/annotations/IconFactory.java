package org.maplibre.android.annotations;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import org.maplibre.android.exceptions.TooManyIconsException;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public final class IconFactory {
    private static final String ICON_ID_PREFIX = "com.mapbox.icons.icon_";

    @SuppressLint({"StaticFieldLeak"})
    private static IconFactory instance;
    public final Context context;
    public int nextId = 0;

    public IconFactory(@NonNull Context context) {
        this.context = context;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        options.inTargetDensity = displayMetrics.densityDpi;
        options.inScreenDensity = displayMetrics2.densityDpi;
    }

    public static synchronized IconFactory getInstance(@NonNull Context context) {
        try {
            if (instance == null) {
                instance = new IconFactory(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static Icon recreate(@NonNull String str, @NonNull Bitmap bitmap) {
        return new Icon(str, bitmap);
    }

    public final Icon fromBitmap(@NonNull Bitmap bitmap) {
        if (this.nextId < 0) {
            throw new TooManyIconsException();
        }
        StringBuilder sb = new StringBuilder(ICON_ID_PREFIX);
        int i2 = this.nextId + 1;
        this.nextId = i2;
        sb.append(i2);
        return new Icon(sb.toString(), bitmap);
    }
}
