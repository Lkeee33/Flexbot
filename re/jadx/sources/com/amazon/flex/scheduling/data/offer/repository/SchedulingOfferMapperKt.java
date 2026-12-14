package com.amazon.flex.scheduling.data.offer.repository;

import com.amazon.flex.scheduling.data.offer.model.ServiceTypeName;
import com.amazon.omwbuseyservice.types.ServiceTypeNameClassification;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingOfferMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"mapServiceTypeClassificationToName", "Lcom/amazon/flex/scheduling/data/offer/model/ServiceTypeName;", "Lcom/amazon/omwbuseyservice/types/ServiceTypeNameClassification;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SchedulingOfferMapperKt {

    /* JADX INFO: compiled from: SchedulingOfferMapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ServiceTypeNameClassification.values().length];
            try {
                iArr[ServiceTypeNameClassification.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ServiceTypeNameClassification.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ServiceTypeNameClassification.CONGESTION_ZONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ServiceTypeName mapServiceTypeClassificationToName(ServiceTypeNameClassification serviceTypeNameClassification) {
        Intrinsics.checkNotNullParameter(serviceTypeNameClassification, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[serviceTypeNameClassification.ordinal()];
        if (i2 == 1) {
            return ServiceTypeName.LARGE_VEHICLE;
        }
        if (i2 != 2) {
            return i2 != 3 ? ServiceTypeName.UNDEFINED : ServiceTypeName.CZONE_VEHICLE;
        }
        return ServiceTypeName.VEHICLE;
    }
}
