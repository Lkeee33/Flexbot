package com.scandit.datacapture.core.internal.sdk;

import com.scandit.datacapture.core.capture.DataCaptureContext;
import com.scandit.datacapture.core.common.graphic.ImageBuffer;
import com.scandit.datacapture.core.data.FrameData;
import com.scandit.datacapture.core.internal.module.source.NativeCameraSettings;
import com.scandit.datacapture.core.internal.sdk.capture.NativeDataCaptureContext;
import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;
import com.scandit.datacapture.core.internal.sdk.extensions.NativeColorExtensionsKt;
import com.scandit.datacapture.core.internal.sdk.json.NativeJsonValue;
import com.scandit.datacapture.core.internal.sdk.ui.style.NativeBrush;
import com.scandit.datacapture.core.json.JsonValue;
import com.scandit.datacapture.core.source.CameraSettings;
import com.scandit.datacapture.core.ui.style.Brush;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/scandit/datacapture/core/internal/sdk/CoreNativeTypeFactory;", "", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class CoreNativeTypeFactory {
    public static final CoreNativeTypeFactory INSTANCE = new CoreNativeTypeFactory();

    private CoreNativeTypeFactory() {
    }

    public static DataCaptureContext convert(NativeDataCaptureContext source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new DataCaptureContext(source);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.scandit.datacapture.core.internal.sdk.CoreNativeTypeFactory$convert$1] */
    public static AnonymousClass1 convert(NativeFrameData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new FrameData(source) { // from class: com.scandit.datacapture.core.internal.sdk.CoreNativeTypeFactory.convert.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final NativeFrameData f6951a;

            {
                this.f6951a = source;
            }

            @Override // com.scandit.datacapture.core.data.FrameData
            public final NativeFrameData _impl() {
                return this.f6951a;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof FrameData)) {
                    return false;
                }
                return Intrinsics.areEqual(this.f6951a, ((FrameData) obj)._impl());
            }

            @Override // com.scandit.datacapture.core.data.FrameData
            public final ImageBuffer getImageBuffer() {
                NativeImageBuffer imageBuffer = this.f6951a.getImageBuffer();
                Intrinsics.checkNotNullExpressionValue(imageBuffer, "getImageBuffer(...)");
                return new ImageBuffer(imageBuffer);
            }

            public final int hashCode() {
                return this.f6951a.hashCode();
            }
        };
    }

    public static NativeJsonValue convert(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        NativeJsonValue nativeJsonValueFromString = NativeJsonValue.fromString(source);
        Intrinsics.checkNotNullExpressionValue(nativeJsonValueFromString, "fromString(...)");
        return nativeJsonValueFromString;
    }

    public static NativeBrush convert(Brush source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new NativeBrush(NativeColorExtensionsKt.toNativeColor(source.f7557a), NativeColorExtensionsKt.toNativeColor(source.f7558b), source.f7559c);
    }

    public static JsonValue convert(NativeJsonValue source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new JsonValue(source);
    }

    public static CameraSettings convert(NativeCameraSettings impl) {
        Intrinsics.checkNotNullParameter(impl, "source");
        Intrinsics.checkNotNullParameter(impl, "impl");
        CameraSettings cameraSettings = new CameraSettings();
        cameraSettings.updateWithNativeObject$scandit_capture_core(impl);
        return cameraSettings;
    }

    public static Brush convert(NativeBrush source) {
        Intrinsics.checkNotNullParameter(source, "source");
        NativeColor fillColor = source.getFillColor();
        Intrinsics.checkNotNullExpressionValue(fillColor, "getFillColor(...)");
        int i2 = NativeColorExtensionsKt.toInt(fillColor);
        NativeColor strokeColor = source.getStrokeColor();
        Intrinsics.checkNotNullExpressionValue(strokeColor, "getStrokeColor(...)");
        return new Brush(i2, NativeColorExtensionsKt.toInt(strokeColor), source.getStrokeWidth());
    }
}
