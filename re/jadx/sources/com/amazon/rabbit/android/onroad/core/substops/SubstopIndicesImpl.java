package com.amazon.rabbit.android.onroad.core.substops;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubstopIndexer.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0096\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/substops/SubstopIndicesImpl;", "Lcom/amazon/rabbit/android/onroad/core/substops/SubstopIndices;", "substopIndicesMap", "", "", "", "<init>", "(Ljava/util/Map;)V", "get", "substopKey", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class SubstopIndicesImpl implements SubstopIndices {
    private final Map<String, Integer> substopIndicesMap;

    public SubstopIndicesImpl(Map<String, Integer> substopIndicesMap) {
        Intrinsics.checkNotNullParameter(substopIndicesMap, "substopIndicesMap");
        this.substopIndicesMap = substopIndicesMap;
    }

    @Override // com.amazon.rabbit.android.onroad.core.substops.SubstopIndices
    public int get(String substopKey) {
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Integer num = this.substopIndicesMap.get(substopKey);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Substop key ", substopKey, " not found!").toString());
    }
}
