package com.google.firebase.messaging;

import android.util.Log;
import com.amazon.bivis.middleware.utils.Logger;
import com.google.android.datatransport.Transformer;
import com.google.android.gms.internal.mlkit_vision_text_common.zzct;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class MessagingAnalytics$$ExternalSyntheticLambda0 implements Transformer, ObjectConstructor {
    public static int m(int i2, int i3, int i4, int i5) {
        return ((i2 + i3) - i4) / i5;
    }

    public static int m(ArrayList arrayList, int i2, int i3) {
        return RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, i2)), i3);
    }

    public static FieldDescriptor.Builder m(zzct zzctVar, FieldDescriptor.Builder builder, String str) {
        builder.withProperty(zzctVar.zzb());
        builder.build();
        return FieldDescriptor.builder(str);
    }

    public static void m(String str, Logger logger, String str2, String str3) {
        Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
        Intrinsics.checkNotNullExpressionValue(clsLookupClass, str);
        Log.i(str3, logger.format(clsLookupClass, str2));
    }

    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        MessagingClientEventExtension messagingClientEventExtension = (MessagingClientEventExtension) obj;
        messagingClientEventExtension.getClass();
        return ProtoEncoderDoNotUse.encode(messagingClientEventExtension);
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$newMapConstructor$16();
    }
}
