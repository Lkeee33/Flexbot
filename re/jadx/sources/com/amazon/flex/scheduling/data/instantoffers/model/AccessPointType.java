package com.amazon.flex.scheduling.data.instantoffers.model;

import com.amazon.flex.scheduling.R;
import com.amazon.rabbit.android.itinerary.models.translator.TRModelTranslator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MapOverlay.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tj\u0002\b\u0004j\u0002\b\u0005¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/data/instantoffers/model/AccessPointType;", "", "<init>", "(Ljava/lang/String;I)V", TRModelTranslator.AMAZON_NOW, TRModelTranslator.FRESH, "radiusInMinutes", "", "getRadiusInMinutes", "()I", "arrivalTypeResource", "getArrivalTypeResource", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AccessPointType {
    AMAZON_NOW,
    FRESH;

    public static final int DEFAULT_RADIUS_IN_MINUTES = 15;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: MapOverlay.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccessPointType.values().length];
            try {
                iArr[AccessPointType.AMAZON_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccessPointType.FRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<AccessPointType> getEntries() {
        return $ENTRIES;
    }

    public final int getArrivalTypeResource() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return R.string.instant_offers_station_details_information_body_2_checkin;
        }
        if (i2 == 2) {
            return R.string.instant_offers_station_details_information_body_2_pickup;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getRadiusInMinutes() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return 5;
        }
        if (i2 == 2) {
            return 15;
        }
        throw new NoWhenBranchMatchedException();
    }
}
