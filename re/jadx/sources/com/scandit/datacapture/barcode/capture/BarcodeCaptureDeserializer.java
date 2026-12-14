package com.scandit.datacapture.barcode.capture;

import com.scandit.datacapture.barcode.internal.module.serialization.NativeBarcodeCaptureDeserializer;
import com.scandit.datacapture.core.area.serialization.LocationSelectionDeserializer;
import com.scandit.datacapture.core.capture.serialization.DataCaptureModeDeserializer;
import com.scandit.datacapture.core.internal.module.serialization.NativeDataCaptureModeDeserializer;
import com.scandit.datacapture.core.ui.viewfinder.serialization.ViewfinderDeserializer;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/barcode/capture/BarcodeCaptureDeserializer;", "Lcom/scandit/datacapture/core/capture/serialization/DataCaptureModeDeserializer;", "", "<init>", "()V", "com/scandit/datacapture/barcode/capture/e", "com/scandit/datacapture/barcode/capture/f", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class BarcodeCaptureDeserializer implements DataCaptureModeDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationSelectionDeserializer f3763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewfinderDeserializer f3764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2963f f3765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BarcodeCaptureDeserializerProxyAdapter f3766d;

    public BarcodeCaptureDeserializer() {
        LocationSelectionDeserializer locationSelectionDeserializer = new LocationSelectionDeserializer();
        ViewfinderDeserializer viewfinderDeserializer = new ViewfinderDeserializer();
        C2963f c2963f = new C2963f();
        BarcodeCaptureDeserializerHelperReversedAdapter barcodeCaptureDeserializerHelperReversedAdapter = new BarcodeCaptureDeserializerHelperReversedAdapter(c2963f);
        NativeBarcodeCaptureDeserializer nativeBarcodeCaptureDeserializerCreate = NativeBarcodeCaptureDeserializer.create(locationSelectionDeserializer.f5811a.f5816a, viewfinderDeserializer.f7572a.f7577a, barcodeCaptureDeserializerHelperReversedAdapter);
        Intrinsics.checkNotNullExpressionValue(nativeBarcodeCaptureDeserializerCreate, "create(...)");
        this.f3763a = locationSelectionDeserializer;
        this.f3764b = viewfinderDeserializer;
        this.f3765c = c2963f;
        this.f3766d = new BarcodeCaptureDeserializerProxyAdapter(nativeBarcodeCaptureDeserializerCreate);
        ProxyCacheKt.getGlobalProxyCache().getOrPut(Reflection.getOrCreateKotlinClass(BarcodeCaptureDeserializerHelper.class), c2963f, new C2961d(barcodeCaptureDeserializerHelperReversedAdapter));
        Intrinsics.checkNotNullParameter(this, "deserializer");
        Intrinsics.checkNotNullParameter(this, "deserializer");
        nativeBarcodeCaptureDeserializerCreate.setListener(new BarcodeCaptureDeserializerListenerReversedAdapter(new C2962e(this), this));
        WeakReference weakReference = new WeakReference(this);
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        c2963f.f3802a = weakReference;
    }

    @Override // com.scandit.datacapture.core.capture.serialization.DataCaptureModeDeserializer
    public final NativeDataCaptureModeDeserializer _modeDeserializerImpl() {
        return this.f3766d.f3774c;
    }
}
