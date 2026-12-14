package org.maplibre.android.maps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.maplibre.android.MapLibre;
import org.maplibre.android.style.layers.Layer;
import org.maplibre.android.style.sources.Source;
import org.maplibre.android.util.DefaultStyle;
import org.maplibre.android.utils.BitmapUtils;

/* JADX INFO: loaded from: classes21.dex */
public final class Style {
    static final String EMPTY_JSON = "{\"version\": 8,\"sources\": {},\"layers\": []}";
    protected static final String TAG = "Style";
    public final Builder builder;
    public boolean fullyLoaded;
    public final NativeMap nativeMap;
    public final HashMap<String, Source> sources = new HashMap<>();
    public final HashMap<String, Layer> layers = new HashMap<>();
    public final HashMap<String, Bitmap> images = new HashMap<>();

    public static class BitmapImageConversionTask extends AsyncTask<Builder.ImageWrapper, Void, Image[]> {
        public final WeakReference<NativeMap> nativeMap;

        public BitmapImageConversionTask(NativeMap nativeMap) {
            this.nativeMap = new WeakReference<>(nativeMap);
        }

        @Override // android.os.AsyncTask
        @NonNull
        public final Image[] doInBackground(Builder.ImageWrapper[] imageWrapperArr) {
            ArrayList arrayList = new ArrayList();
            for (Builder.ImageWrapper imageWrapper : imageWrapperArr) {
                arrayList.add(Style.toImage(imageWrapper));
            }
            return (Image[]) arrayList.toArray(new Image[arrayList.size()]);
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(@NonNull Image[] imageArr) {
            Image[] imageArr2 = imageArr;
            super.onPostExecute(imageArr2);
            NativeMap nativeMap = this.nativeMap.get();
            if (nativeMap == null || nativeMap.isDestroyed()) {
                return;
            }
            nativeMap.addImages(imageArr2);
        }
    }

    public static class Builder {
        public String styleJson;
        public String styleUri;
        public final ArrayList sources = new ArrayList();
        public final ArrayList layers = new ArrayList();
        public final ArrayList images = new ArrayList();

        public static class ImageWrapper {
            public final Bitmap bitmap;
            public final String id;
            public final boolean sdf;
            public final List<ImageStretches> stretchX;
            public final List<ImageStretches> stretchY;

            public ImageWrapper(String str, Bitmap bitmap, boolean z2) {
                this(str, bitmap, z2, null, null);
            }

            public ImageWrapper(String str, Bitmap bitmap, boolean z2, List list, List list2) {
                this.id = str;
                this.bitmap = bitmap;
                this.sdf = z2;
                this.stretchX = list;
                this.stretchY = list2;
            }

            public static ImageWrapper[] convertToImageArray(HashMap<String, Bitmap> map, boolean z2) {
                ImageWrapper[] imageWrapperArr = new ImageWrapper[map.size()];
                ArrayList arrayList = new ArrayList(map.keySet());
                for (int i2 = 0; i2 < map.size(); i2++) {
                    String str = (String) arrayList.get(i2);
                    imageWrapperArr[i2] = new ImageWrapper(str, map.get(str), z2);
                }
                return imageWrapperArr;
            }

            public static ImageWrapper[] convertToImageArray(HashMap<String, Bitmap> map, boolean z2, List<ImageStretches> list, List<ImageStretches> list2, ImageContent imageContent) {
                ImageWrapper[] imageWrapperArr = new ImageWrapper[map.size()];
                ArrayList arrayList = new ArrayList(map.keySet());
                for (int i2 = 0; i2 < map.size(); i2++) {
                    String str = (String) arrayList.get(i2);
                    imageWrapperArr[i2] = new ImageWrapper(str, map.get(str), z2, list, list2);
                }
                return imageWrapperArr;
            }
        }

        public class LayerAboveWrapper extends LayerWrapper {
        }

        public class LayerAtWrapper extends LayerWrapper {
        }

        public class LayerBelowWrapper extends LayerWrapper {
        }

        public class LayerWrapper {
        }
    }

    public interface OnStyleLoaded {
        void onStyleLoaded(@NonNull Style style);
    }

    public Style(Builder builder, NativeMap nativeMap) {
        this.builder = builder;
        this.nativeMap = nativeMap;
    }

    @NonNull
    public static String getPredefinedStyle(String str) {
        DefaultStyle predefinedStyle = MapLibre.getPredefinedStyle(str);
        if (predefinedStyle != null) {
            return predefinedStyle.getUrl();
        }
        throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Could not find layer ", str));
    }

    public static DefaultStyle[] getPredefinedStyles() {
        return MapLibre.getPredefinedStyles();
    }

    public static Image toImage(Builder.ImageWrapper imageWrapper) {
        Bitmap bitmapCopy = imageWrapper.bitmap;
        List<ImageStretches> list = imageWrapper.stretchX;
        List<ImageStretches> list2 = imageWrapper.stretchY;
        Bitmap.Config config = bitmapCopy.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            bitmapCopy = bitmapCopy.copy(config2, false);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCopy.getByteCount());
        bitmapCopy.copyPixelsToBuffer(byteBufferAllocate);
        float density = bitmapCopy.getDensity() / 160.0f;
        if (list == null || list2 == null) {
            return new Image(byteBufferAllocate.array(), density, imageWrapper.id, bitmapCopy.getWidth(), bitmapCopy.getHeight(), imageWrapper.sdf);
        }
        float[] fArr = new float[list.size() * 2];
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = i2 * 2;
            list.get(i2).getClass();
            fArr[i3] = 0.0f;
            list.get(i2).getClass();
            fArr[i3 + 1] = 0.0f;
        }
        float[] fArr2 = new float[list2.size() * 2];
        for (int i4 = 0; i4 < list2.size(); i4++) {
            int i5 = i4 * 2;
            list2.get(i4).getClass();
            fArr2[i5] = 0.0f;
            list2.get(i4).getClass();
            fArr2[i5 + 1] = 0.0f;
        }
        return new Image(byteBufferAllocate.array(), density, imageWrapper.id, bitmapCopy.getWidth(), bitmapCopy.getHeight(), imageWrapper.sdf, fArr, fArr2, null);
    }

    public final void addImage(@NonNull String str, @NonNull Bitmap bitmap, boolean z2) {
        validateState("addImage");
        this.nativeMap.addImages(new Image[]{toImage(new Builder.ImageWrapper(str, bitmap, z2))});
    }

    public final void addImageAsync(@NonNull String str, @NonNull Drawable drawable) {
        Bitmap bitmapFromDrawable = BitmapUtils.getBitmapFromDrawable(drawable);
        if (bitmapFromDrawable == null) {
            throw new IllegalArgumentException("Provided drawable couldn't be converted to a Bitmap.");
        }
        validateState("addImage");
        new BitmapImageConversionTask(this.nativeMap).execute(new Builder.ImageWrapper(str, bitmapFromDrawable, false));
    }

    public final void addImagesAsync(@NonNull HashMap<String, Bitmap> map) {
        validateState("addImages");
        new BitmapImageConversionTask(this.nativeMap).execute(Builder.ImageWrapper.convertToImageArray(map, false));
    }

    public final void addLayer(@NonNull Layer layer) {
        validateState("addLayer");
        this.nativeMap.addLayer(layer);
        this.layers.put(layer.getId(), layer);
    }

    public final void addLayerAbove(@NonNull Layer layer, @NonNull String str) {
        validateState("addLayerAbove");
        this.nativeMap.addLayerAbove(layer, str);
        this.layers.put(layer.getId(), layer);
    }

    public final void addLayerBelow(@NonNull Layer layer, @NonNull String str) {
        validateState("addLayerBelow");
        this.nativeMap.addLayerBelow(layer, str);
        this.layers.put(layer.getId(), layer);
    }

    public final void addSource(@NonNull Source source) {
        validateState("addSource");
        this.nativeMap.addSource(source);
        this.sources.put(source.getId(), source);
    }

    public final void clear() {
        this.fullyLoaded = false;
        HashMap<String, Layer> map = this.layers;
        for (Layer layer : map.values()) {
            if (layer != null) {
                layer.detached = true;
            }
        }
        HashMap<String, Source> map2 = this.sources;
        for (Source source : map2.values()) {
            if (source != null) {
                source.setDetached();
            }
        }
        HashMap<String, Bitmap> map3 = this.images;
        for (Map.Entry<String, Bitmap> entry : map3.entrySet()) {
            this.nativeMap.removeImage(entry.getKey());
            entry.getValue().recycle();
        }
        map2.clear();
        map.clear();
        map3.clear();
    }

    @Nullable
    public final Layer getLayer(@NonNull String str) {
        validateState("getLayer");
        Layer layer = this.layers.get(str);
        return layer == null ? this.nativeMap.getLayer(str) : layer;
    }

    @NonNull
    public final List<Layer> getLayers() {
        validateState("getLayers");
        return this.nativeMap.getLayers();
    }

    @Nullable
    public final Source getSource(String str) {
        validateState("getSource");
        Source source = this.sources.get(str);
        return source == null ? this.nativeMap.getSource(str) : source;
    }

    @Nullable
    public final <T extends Source> T getSourceAs(@NonNull String str) {
        validateState("getSourceAs");
        HashMap<String, Source> map = this.sources;
        return map.containsKey(str) ? (T) map.get(str) : (T) this.nativeMap.getSource(str);
    }

    @NonNull
    public final String getUri() {
        validateState("getUri");
        return this.nativeMap.getStyleUri();
    }

    public final boolean removeLayer(@NonNull Layer layer) {
        validateState("removeLayer");
        this.layers.remove(layer.getId());
        return this.nativeMap.removeLayer(layer);
    }

    public final void validateState(String str) {
        if (!this.fullyLoaded) {
            throw new IllegalStateException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Calling ", str, " when a newer style is loading/has loaded."));
        }
    }
}
