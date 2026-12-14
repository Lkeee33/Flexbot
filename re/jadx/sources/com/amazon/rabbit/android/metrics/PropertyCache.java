package com.amazon.rabbit.android.metrics;

import androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda4;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.geo.mapsv2.util.AmazonMapsModule$$ExternalSyntheticLambda10;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PropertyCache.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u001aB-\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nB\u001f\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u000f\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u0013H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/metrics/PropertyCache;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/android/metrics/Property;", DeeplinkManagerKt.VALID_HOST, "Lcom/amazon/rabbit/android/metrics/PropertyCache$Callbacks;", "listenTimeoutMillis", "", "elapsedTimeMillis", "Lkotlin/Function0;", "<init>", "(Lcom/amazon/rabbit/android/metrics/PropertyCache$Callbacks;JLkotlin/jvm/functions/Function0;)V", "(Lcom/amazon/rabbit/android/metrics/PropertyCache$Callbacks;J)V", "TAG", "", "kotlin.jvm.PlatformType", "lastReadTimeMillis", "value", "Ljava/lang/Object;", "isListening", "", "get", "()Ljava/lang/Object;", "set", "", "(Ljava/lang/Object;)V", "shouldStopListening", "Callbacks", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PropertyCache<T> implements Property<T> {
    public static final int $stable = 8;
    private final String TAG;
    private final Callbacks<T> callbacks;
    private final Function0<Long> elapsedTimeMillis;
    private boolean isListening;
    private long lastReadTimeMillis;
    private final long listenTimeoutMillis;
    private T value;

    /* JADX INFO: compiled from: PropertyCache.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/metrics/PropertyCache$Callbacks;", ExifInterface.GPS_DIRECTION_TRUE, "", "startListening", "lastCachedValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "stopListening", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Callbacks<T> {
        T startListening(T lastCachedValue);

        void stopListening();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PropertyCache(Callbacks<T> callbacks, long j2) {
        this(callbacks, j2, new AmazonMapsModule$$ExternalSyntheticLambda10(5));
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
    }

    public PropertyCache(Callbacks<T> callbacks, long j2, Function0<Long> elapsedTimeMillis) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(elapsedTimeMillis, "elapsedTimeMillis");
        this.callbacks = callbacks;
        this.listenTimeoutMillis = j2;
        this.elapsedTimeMillis = elapsedTimeMillis;
        this.TAG = "PropertyCache";
    }

    public /* synthetic */ PropertyCache(Callbacks callbacks, long j2, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(callbacks, j2, (i2 & 4) != 0 ? new NavigationRailKt$$ExternalSyntheticLambda4(7) : function0);
    }

    private final boolean shouldStopListening() {
        return this.isListening && this.elapsedTimeMillis.invoke().longValue() - this.lastReadTimeMillis > this.listenTimeoutMillis;
    }

    @Override // com.amazon.rabbit.android.metrics.Property
    public T get() {
        this.lastReadTimeMillis = this.elapsedTimeMillis.invoke().longValue();
        if (!this.isListening) {
            try {
                this.value = this.callbacks.startListening(this.value);
                this.isListening = true;
            } catch (Exception e2) {
                RLog.e(this.TAG, "Error when start Listening for metric attribute event updates", e2);
            }
        }
        return this.value;
    }

    @Override // com.amazon.rabbit.android.metrics.Property
    public void set(T value) {
        if (shouldStopListening()) {
            try {
                this.callbacks.stopListening();
                this.isListening = false;
            } catch (Exception e2) {
                RLog.e(this.TAG, "Error when stop Listening for metric attribute event updates", e2);
            }
        }
        this.value = value;
    }
}
