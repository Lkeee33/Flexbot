package com.amazon.rabbit.android.displaysummary;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent;", "", "<init>", "()V", "Initialise", "DisplaySummaryMapLoaded", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent$DisplaySummaryMapLoaded;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent$Initialise;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayRejectedItemsEvent {

    /* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent$DisplaySummaryMapLoaded;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent;", "itemValueMap", "", "", "<init>", "(Ljava/util/Map;)V", "getItemValueMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplaySummaryMapLoaded extends DisplayRejectedItemsEvent {
        private final Map<String, String> itemValueMap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplaySummaryMapLoaded(Map<String, String> itemValueMap) {
            super(null);
            Intrinsics.checkNotNullParameter(itemValueMap, "itemValueMap");
            this.itemValueMap = itemValueMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplaySummaryMapLoaded copy$default(DisplaySummaryMapLoaded displaySummaryMapLoaded, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = displaySummaryMapLoaded.itemValueMap;
            }
            return displaySummaryMapLoaded.copy(map);
        }

        public final Map<String, String> component1() {
            return this.itemValueMap;
        }

        public final DisplaySummaryMapLoaded copy(Map<String, String> itemValueMap) {
            Intrinsics.checkNotNullParameter(itemValueMap, "itemValueMap");
            return new DisplaySummaryMapLoaded(itemValueMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplaySummaryMapLoaded) && Intrinsics.areEqual(this.itemValueMap, ((DisplaySummaryMapLoaded) other).itemValueMap);
        }

        public final Map<String, String> getItemValueMap() {
            return this.itemValueMap;
        }

        public int hashCode() {
            return this.itemValueMap.hashCode();
        }

        public String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("DisplaySummaryMapLoaded(itemValueMap=", CrashDetailKeys.CLOSED_PARENTHESIS, this.itemValueMap);
        }
    }

    /* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent$Initialise;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsEvent;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialise extends DisplayRejectedItemsEvent {
        public static final Initialise INSTANCE = new Initialise();

        private Initialise() {
            super(null);
        }
    }

    private DisplayRejectedItemsEvent() {
    }

    public /* synthetic */ DisplayRejectedItemsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
