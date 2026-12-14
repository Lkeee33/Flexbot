package org.maplibre.android.style.sources;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: CustomVectorSource.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\u000bJ(\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0083 ¢\u0006\u0004\b\u0011\u0010\u0012J8\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0083 ¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\rH\u0083 ¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0083 ¢\u0006\u0004\b\u001b\u0010\bJ\u0010\u0010\u001c\u001a\u00020\u0006H\u0085 ¢\u0006\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lorg/maplibre/android/style/sources/CustomVectorSource;", "Lorg/maplibre/android/style/sources/Source;", "", "z", "x", "y", "", "fetchTile", "(III)V", "cancelTile", "onAddedToMap", "()V", "onRemovedFromMap", "", "sourceId", "minZoom", "maxZoom", "initialize", "(Ljava/lang/String;II)V", "", "data", "format", "nativeSetTileData", "(III[BI)V", "message", "nativeSetTileError", "(IIILjava/lang/String;)V", "nativeInvalidateTile", AttestationMetricValue.STAGE_FINALIZE, "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@UiThread
public final class CustomVectorSource extends Source {
    public static final /* synthetic */ ConcurrentHashMap access$getActiveJobs$p(CustomVectorSource customVectorSource) {
        customVectorSource.getClass();
        return null;
    }

    public static final /* synthetic */ CustomVectorTileProvider access$getProvider$p(CustomVectorSource customVectorSource) {
        customVectorSource.getClass();
        return null;
    }

    @Keep
    private final void cancelTile(int z2, int x2, int y2) {
        throw null;
    }

    @Keep
    private final void fetchTile(int z2, int x2, int y2) {
        throw null;
    }

    @Keep
    private final native void initialize(String sourceId, int minZoom, int maxZoom);

    @Keep
    private final native void nativeInvalidateTile(int z2, int x2, int y2);

    /* JADX INFO: Access modifiers changed from: private */
    @Keep
    public final native void nativeSetTileData(int z2, int x2, int y2, byte[] data, int format);

    /* JADX INFO: Access modifiers changed from: private */
    @Keep
    public final native void nativeSetTileError(int z2, int x2, int y2, String message);

    @Keep
    private final void onAddedToMap() {
    }

    @Keep
    private final void onRemovedFromMap() {
        throw null;
    }

    @Keep
    public final native void finalize() throws Throwable;
}
