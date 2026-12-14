package com.google.firebase.encoders.json;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.amazonaws.util.DateUtils;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.EncoderConfig;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureList;
import com.scandit.datacapture.barcode.internal.module.spark.internal.SparkScanInternal;
import com.scandit.datacapture.barcode.internal.module.spark.ui.C3046d;
import com.scandit.datacapture.barcode.spark.internal.module.ui.NativeSparkScanOverlay;
import com.scandit.datacapture.barcode.spark.internal.module.ui.NativeSparkScanOverlayStyle;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.core.source.Camera;
import com.scandit.datacapture.core.ui.control.CameraSwitchControl;
import com.scandit.datacapture.core.ui.overlay.DataCaptureOverlay;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class JsonDataEncoderBuilder implements EncoderConfig<JsonDataEncoderBuilder> {
    public final ObjectEncoder<Object> fallbackEncoder;
    public boolean ignoreNullValues;
    public final HashMap objectEncoders;
    public final HashMap valueEncoders;
    private static final ObjectEncoder<Object> DEFAULT_FALLBACK_ENCODER = new JsonDataEncoderBuilder$$ExternalSyntheticLambda0();
    private static final ValueEncoder<String> STRING_ENCODER = new JsonDataEncoderBuilder$$ExternalSyntheticLambda1();
    private static final ValueEncoder<Boolean> BOOLEAN_ENCODER = new JsonDataEncoderBuilder$$ExternalSyntheticLambda2();
    private static final TimestampEncoder TIMESTAMP_ENCODER = new TimestampEncoder(0);

    /* JADX INFO: renamed from: com.google.firebase.encoders.json.JsonDataEncoderBuilder$1, reason: invalid class name */
    public final class AnonymousClass1 implements DataEncoder, DataCaptureOverlay {
        public final Object this$0;

        public AnonymousClass1(NativeBarcodeCountCaptureList _NativeBarcodeCountCaptureList) {
            GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
            Intrinsics.checkNotNullParameter(_NativeBarcodeCountCaptureList, "_NativeBarcodeCountCaptureList");
            Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
            this.this$0 = _NativeBarcodeCountCaptureList;
        }

        public AnonymousClass1(SparkScanInternal sparkScanInternal, NativeSparkScanOverlayStyle nativeSparkScanOverlayStyle) {
            NativeSparkScanOverlay impl = NativeSparkScanOverlay.create(sparkScanInternal.f5200a.f5215a, nativeSparkScanOverlayStyle);
            Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
            Intrinsics.checkNotNullParameter(impl, "impl");
            this.this$0 = new C3046d(impl);
        }

        public /* synthetic */ AnonymousClass1(Object obj) {
            this.this$0 = obj;
        }

        @Override // com.scandit.datacapture.core.ui.overlay.DataCaptureOverlay
        public NativeDataCaptureOverlay _dataCaptureOverlayImpl() {
            return (NativeDataCaptureOverlay) ((C3046d) this.this$0).f5339b;
        }

        public void onIconsChanged(Camera camera, Bitmap image, boolean z2) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            Intrinsics.checkNotNullParameter(image, "image");
            if (Intrinsics.areEqual(((CameraSwitchControl) this.this$0).f7461d, camera) && ((CameraSwitchControl) this.this$0).f7459b.f6787a == z2) {
                ((CameraSwitchControl) this.this$0).a();
            }
        }
    }

    public static final class TimestampEncoder implements ValueEncoder<Date> {
        private static final DateFormat rfc339;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtils.ISO8601_DATE_PATTERN, Locale.US);
            rfc339 = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private TimestampEncoder() {
        }

        public /* synthetic */ TimestampEncoder(int i2) {
            this();
        }

        @Override // com.google.firebase.encoders.Encoder
        public final void encode(@NonNull Object obj, @NonNull ValueEncoderContext valueEncoderContext) throws IOException {
            valueEncoderContext.add(rfc339.format((Date) obj));
        }
    }

    public JsonDataEncoderBuilder() {
        HashMap map = new HashMap();
        this.objectEncoders = map;
        HashMap map2 = new HashMap();
        this.valueEncoders = map2;
        this.fallbackEncoder = DEFAULT_FALLBACK_ENCODER;
        this.ignoreNullValues = false;
        map2.put(String.class, STRING_ENCODER);
        map.remove(String.class);
        map2.put(Boolean.class, BOOLEAN_ENCODER);
        map.remove(Boolean.class);
        map2.put(Date.class, TIMESTAMP_ENCODER);
        map.remove(Date.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$0(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$2(Boolean bool, ValueEncoderContext valueEncoderContext) throws IOException {
        valueEncoderContext.add(bool.booleanValue());
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    @NonNull
    public final EncoderConfig registerEncoder(@NonNull Class cls, @NonNull ObjectEncoder objectEncoder) {
        this.objectEncoders.put(cls, objectEncoder);
        this.valueEncoders.remove(cls);
        return this;
    }
}
