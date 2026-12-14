package com.amazon.flex.scheduling.offers.common.data;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: FlexOfferMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/data/FlexOfferMapper;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "map", "flexOffer", "(Ljava/lang/Object;)Ljava/lang/Object;", "filter", "Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "(Ljava/lang/Object;)Lcom/amazon/flex/scheduling/offers/common/data/SchedulingValidationError;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FlexOfferMapper<T, R> {
    SchedulingValidationError filter(T flexOffer);

    R map(T flexOffer);
}
