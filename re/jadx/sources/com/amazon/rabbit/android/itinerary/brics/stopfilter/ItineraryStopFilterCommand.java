package com.amazon.rabbit.android.itinerary.brics.stopfilter;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryStopFilterCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand;", "", "<init>", "()V", "ShowFilterBar", "HideFilterBar", "RecordRestore", "FilterApplied", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$FilterApplied;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$HideFilterBar;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$RecordRestore;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$ShowFilterBar;", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ItineraryStopFilterCommand {

    /* JADX INFO: compiled from: ItineraryStopFilterCommand.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\r\u001a\u00020\u0006H\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$FilterApplied;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand;", "category", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCategory;", "matchingStopKeys", "", "", "<init>", "(Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCategory;Ljava/util/Set;)V", "getCategory", "()Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCategory;", "getMatchingStopKeys", "()Ljava/util/Set;", "toString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FilterApplied extends ItineraryStopFilterCommand {
        private final ItineraryStopFilterCategory category;
        private final Set<String> matchingStopKeys;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterApplied(ItineraryStopFilterCategory category, Set<String> matchingStopKeys) {
            super(null);
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(matchingStopKeys, "matchingStopKeys");
            this.category = category;
            this.matchingStopKeys = matchingStopKeys;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FilterApplied copy$default(FilterApplied filterApplied, ItineraryStopFilterCategory itineraryStopFilterCategory, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                itineraryStopFilterCategory = filterApplied.category;
            }
            if ((i2 & 2) != 0) {
                set = filterApplied.matchingStopKeys;
            }
            return filterApplied.copy(itineraryStopFilterCategory, set);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryStopFilterCategory getCategory() {
            return this.category;
        }

        public final Set<String> component2() {
            return this.matchingStopKeys;
        }

        public final FilterApplied copy(ItineraryStopFilterCategory category, Set<String> matchingStopKeys) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(matchingStopKeys, "matchingStopKeys");
            return new FilterApplied(category, matchingStopKeys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilterApplied)) {
                return false;
            }
            FilterApplied filterApplied = (FilterApplied) other;
            return this.category == filterApplied.category && Intrinsics.areEqual(this.matchingStopKeys, filterApplied.matchingStopKeys);
        }

        public final ItineraryStopFilterCategory getCategory() {
            return this.category;
        }

        public final Set<String> getMatchingStopKeys() {
            return this.matchingStopKeys;
        }

        public int hashCode() {
            return this.matchingStopKeys.hashCode() + (this.category.hashCode() * 31);
        }

        public String toString() {
            return "FilterApplied(category=" + this.category + ", matchCount=" + this.matchingStopKeys.size() + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ItineraryStopFilterCommand.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$HideFilterBar;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand;", "<init>", "()V", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideFilterBar extends ItineraryStopFilterCommand {
        public static final HideFilterBar INSTANCE = new HideFilterBar();

        private HideFilterBar() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ItineraryStopFilterCommand.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$RecordRestore;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand;", "<init>", "()V", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecordRestore extends ItineraryStopFilterCommand {
        public static final RecordRestore INSTANCE = new RecordRestore();

        private RecordRestore() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ItineraryStopFilterCommand.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand$ShowFilterBar;", "Lcom/amazon/rabbit/android/itinerary/brics/stopfilter/ItineraryStopFilterCommand;", "<init>", "()V", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowFilterBar extends ItineraryStopFilterCommand {
        public static final ShowFilterBar INSTANCE = new ShowFilterBar();

        private ShowFilterBar() {
            super(null);
        }
    }

    private ItineraryStopFilterCommand() {
    }

    public /* synthetic */ ItineraryStopFilterCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
