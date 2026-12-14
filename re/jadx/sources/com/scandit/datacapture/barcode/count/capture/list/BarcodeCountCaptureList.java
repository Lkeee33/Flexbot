package com.scandit.datacapture.barcode.count.capture.list;

import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeBarcodeCountCaptureList;
import com.scandit.datacapture.barcode.count.internal.module.capture.NativeTargetBarcode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCountCaptureList {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BarcodeCountCaptureListSession f3848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JsonDataEncoderBuilder.AnonymousClass1 f3849b;

    public static final class Companion {
    }

    public BarcodeCountCaptureList(NativeBarcodeCountCaptureList impl, BarcodeCountCaptureListSession session) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(session, "session");
        this.f3848a = session;
        this.f3849b = new JsonDataEncoderBuilder.AnonymousClass1(impl);
    }

    @JvmStatic
    public static final BarcodeCountCaptureList create(BarcodeCountCaptureListListener listener, List<TargetBarcode> list) {
        HashSet hashSet;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (TargetBarcode targetBarcode : list) {
                String data = ((NativeTargetBarcode) targetBarcode.f3856a.f7484a).getData();
                Intrinsics.checkNotNull(data);
                arrayList.add(NativeTargetBarcode.create(data, ((NativeTargetBarcode) targetBarcode.f3856a.f7484a).getQuantity()));
            }
            hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
        } else {
            hashSet = null;
        }
        NativeBarcodeCountCaptureList nativeBarcodeCountCaptureListCreateForAndroid = NativeBarcodeCountCaptureList.createForAndroid(hashSet);
        Intrinsics.checkNotNull(nativeBarcodeCountCaptureListCreateForAndroid);
        BarcodeCountCaptureList barcodeCountCaptureList = new BarcodeCountCaptureList(nativeBarcodeCountCaptureListCreateForAndroid, new BarcodeCountCaptureListSession(new a(nativeBarcodeCountCaptureListCreateForAndroid)));
        ((NativeBarcodeCountCaptureList) barcodeCountCaptureList.f3849b.this$0).addListenerAsync(new BarcodeCountCaptureListListenerReversedAdapter(listener, barcodeCountCaptureList));
        return barcodeCountCaptureList;
    }
}
