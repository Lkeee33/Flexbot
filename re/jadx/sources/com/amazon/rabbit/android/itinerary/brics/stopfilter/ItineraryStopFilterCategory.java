package com.amazon.rabbit.android.itinerary.brics.stopfilter;

import com.amazon.rabbit.android.itinerary.R;
import com.amazon.transportstops.model.StopType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ItineraryStopFilterCategory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCategory;", "", "labelResId", "", "<init>", "(Ljava/lang/String;II)V", "getLabelResId", "()I", "ALL", StopType.BULK_DELIVERY, "APARTMENTS", "TIMED_DELIVERY", "BUSINESSES", "LOCKERS", "ATTENDED_DELIVERY", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ItineraryStopFilterCategory {
    ALL(R.string.stop_filter_all),
    BULK_DELIVERY(R.string.stop_filter_bulk_drop_offs),
    APARTMENTS(R.string.stop_filter_apartments),
    TIMED_DELIVERY(R.string.stop_filter_timed_delivery),
    BUSINESSES(R.string.stop_filter_businesses),
    LOCKERS(R.string.stop_filter_lockers),
    ATTENDED_DELIVERY(R.string.stop_filter_attended_delivery);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int labelResId;

    ItineraryStopFilterCategory(int i2) {
        this.labelResId = i2;
    }

    public static EnumEntries<ItineraryStopFilterCategory> getEntries() {
        return $ENTRIES;
    }

    public final int getLabelResId() {
        return this.labelResId;
    }
}
