package com.android.volley.toolbox;

import android.widget.ImageView;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.HashMap;

/* JADX INFO: loaded from: classes26.dex */
public final class ImageLoader {

    public interface ImageListener extends Response.ErrorListener {
    }

    public static /* synthetic */ HashMap access$100(ImageLoader imageLoader) {
        throw null;
    }

    public static /* synthetic */ HashMap access$200(ImageLoader imageLoader) {
        throw null;
    }

    public static /* synthetic */ Runnable access$602(ImageLoader imageLoader, Runnable runnable) {
        throw null;
    }

    private static String getCacheKey(String str, int i2, int i3, ImageView.ScaleType scaleType) {
        StringBuilder sb = new StringBuilder(str.length() + 12);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i2, i3, "#W", "#H", sb);
        sb.append("#S");
        sb.append(scaleType.ordinal());
        sb.append(str);
        return sb.toString();
    }

    public static ImageListener getImageListener(final ImageView imageView, int i2, final int i3) {
        return new ImageListener() { // from class: com.android.volley.toolbox.ImageLoader.1
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                int i4 = i3;
                if (i4 != 0) {
                    imageView.setImageResource(i4);
                }
            }
        };
    }
}
