package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public final class LruCache implements Cache {
    public final LinkedHashMap<String, Bitmap> map;
    public final int maxSize;
    public int size;

    public LruCache(Context context) {
        int iCalculateMemoryCacheSize = Utils.calculateMemoryCacheSize(context);
        if (iCalculateMemoryCacheSize <= 0) {
            throw new IllegalArgumentException("Max size must be positive.");
        }
        this.maxSize = iCalculateMemoryCacheSize;
        this.map = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // com.squareup.picasso.Cache
    public final synchronized void clear() {
        trimToSize(-1);
    }

    @Override // com.squareup.picasso.Cache
    public final Bitmap get(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Bitmap bitmap = this.map.get(str);
                if (bitmap != null) {
                    return bitmap;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.squareup.picasso.Cache
    public final synchronized int maxSize() {
        return this.maxSize;
    }

    @Override // com.squareup.picasso.Cache
    public final void set(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        synchronized (this) {
            try {
                this.size += Utils.getBitmapBytes(bitmap);
                Bitmap bitmapPut = this.map.put(str, bitmap);
                if (bitmapPut != null) {
                    this.size -= Utils.getBitmapBytes(bitmapPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        trimToSize(this.maxSize);
    }

    @Override // com.squareup.picasso.Cache
    public final synchronized int size() {
        return this.size;
    }

    public final void trimToSize(int i2) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.size < 0 || (this.map.isEmpty() && this.size != 0)) {
                        break;
                    }
                    if (this.size > i2 && !this.map.isEmpty()) {
                        Map.Entry<String, Bitmap> next = this.map.entrySet().iterator().next();
                        String key = next.getKey();
                        Bitmap value = next.getValue();
                        this.map.remove(key);
                        this.size -= Utils.getBitmapBytes(value);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(LruCache.class.getName() + ".sizeOf() is reporting inconsistent results!");
    }
}
