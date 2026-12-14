package org.maplibre.android.style.sources;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.amazon.mobile.attestation.AttestationMetricValue;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnknownSource.kt */
/* JADX INFO: loaded from: classes21.dex */
@Keep
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0084 J\t\u0010\b\u001a\u00020\u0007H\u0084 ¨\u0006\t"}, d2 = {"Lorg/maplibre/android/style/sources/UnknownSource;", "Lorg/maplibre/android/style/sources/Source;", "nativePtr", "", "<init>", "(J)V", "initialize", "", AttestationMetricValue.STAGE_FINALIZE, "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@UiThread
public final class UnknownSource extends Source {
    public UnknownSource(long j2) {
        super(j2);
    }

    public final native void finalize() throws Throwable;

    public final native void initialize();
}
