package com.scandit.datacapture.core.source.serialization;

import androidx.annotation.Keep;
import com.scandit.datacapture.barcode.capture.z;
import com.scandit.datacapture.core.capture.serialization.DataCaptureModeDeserializer;
import com.scandit.datacapture.core.internal.module.serialization.NativeFrameSourceDeserializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/scandit/datacapture/core/source/serialization/FrameSourceDeserializer;", "", "", "Lcom/scandit/datacapture/core/capture/serialization/DataCaptureModeDeserializer;", "modeDeserializers", "Ljava/util/List;", "com/scandit/datacapture/core/source/serialization/a", "Helper", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class FrameSourceDeserializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameSourceDeserializerProxyAdapter f7375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Helper f7376b;

    @Keep
    private final List<DataCaptureModeDeserializer> modeDeserializers;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/core/source/serialization/FrameSourceDeserializer$Helper;", "Lcom/scandit/datacapture/core/source/serialization/FrameSourceDeserializerHelper;", "", "<init>", "()V", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
    public static final class Helper implements FrameSourceDeserializerHelper {
    }

    public FrameSourceDeserializer() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FrameSourceDeserializer(List<? extends DataCaptureModeDeserializer> modeDeserializers) {
        Intrinsics.checkNotNullParameter(modeDeserializers, "modeDeserializers");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(modeDeserializers, 10));
        Iterator it = modeDeserializers.iterator();
        while (it.hasNext()) {
            arrayList.add(((DataCaptureModeDeserializer) it.next())._modeDeserializerImpl());
        }
        NativeFrameSourceDeserializer impl = NativeFrameSourceDeserializer.create(new ArrayList(arrayList));
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(modeDeserializers, "modeDeserializers");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.modeDeserializers = modeDeserializers;
        FrameSourceDeserializerProxyAdapter frameSourceDeserializerProxyAdapter = new FrameSourceDeserializerProxyAdapter(impl);
        this.f7375a = frameSourceDeserializerProxyAdapter;
        Helper helper = new Helper();
        this.f7376b = helper;
        Intrinsics.checkNotNullParameter(this, "deserializer");
        Intrinsics.checkNotNullParameter(this, "deserializer");
        frameSourceDeserializerProxyAdapter.f7382a.setHelper((FrameSourceDeserializerHelperReversedAdapter) frameSourceDeserializerProxyAdapter.f7383b.getOrPut(Reflection.getOrCreateKotlinClass(FrameSourceDeserializerHelper.class), helper, new z(helper, 2)));
        impl.setListener(new FrameSourceDeserializerListenerReversedAdapter(new a(this), this));
    }
}
