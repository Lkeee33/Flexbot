package com.amazon.rabbit.dvic.kmp.impl.business.photostore;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlinx.datetime.Clock;
import kotlinx.datetime.Instant;

/* JADX INFO: compiled from: PhotoCurrentDateProvider.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoCurrentDateProvider;", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/PhotoDateProvider;", "<init>", "()V", "now", "Lkotlinx/datetime/Instant;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCurrentDateProvider implements PhotoDateProvider {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.dvic.kmp.impl.business.photostore.PhotoDateProvider
    public Instant now() {
        return Clock.System.INSTANCE.now();
    }
}
