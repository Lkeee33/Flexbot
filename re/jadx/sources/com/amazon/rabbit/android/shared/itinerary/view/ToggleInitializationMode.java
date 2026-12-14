package com.amazon.rabbit.android.shared.itinerary.view;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ItineraryTogglesView.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/shared/itinerary/view/ToggleInitializationMode;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZE_WITHOUT_MAPS", "INITIALIZE_WITH_MAPS", "INITIALIZE_WITHOUT_MAPS_IN_DELIVERY_FLOW", "INITIALIZE_WITH_MAPS_IN_DELIVERY_FLOW", "getToggles", "", "Lcom/amazon/rabbit/android/shared/itinerary/view/ToggleWorkFlowType;", "", "Lcom/amazon/rabbit/android/shared/itinerary/view/ToggleType;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ToggleInitializationMode {
    INITIALIZE_WITHOUT_MAPS { // from class: com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode.INITIALIZE_WITHOUT_MAPS
        @Override // com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode
        public Map<ToggleWorkFlowType, List<ToggleType>> getToggles() {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(ToggleWorkFlowType.ITINERARY, CollectionsKt__CollectionsKt.listOf((Object[]) new ToggleType[]{ToggleType.LIST, ToggleType.SUMMARY})));
        }
    },
    INITIALIZE_WITH_MAPS { // from class: com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode.INITIALIZE_WITH_MAPS
        @Override // com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode
        public Map<ToggleWorkFlowType, List<ToggleType>> getToggles() {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(ToggleWorkFlowType.ITINERARY, CollectionsKt__CollectionsKt.listOf((Object[]) new ToggleType[]{ToggleType.LIST, ToggleType.MAP, ToggleType.SUMMARY})));
        }
    },
    INITIALIZE_WITHOUT_MAPS_IN_DELIVERY_FLOW { // from class: com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode.INITIALIZE_WITHOUT_MAPS_IN_DELIVERY_FLOW
        @Override // com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode
        public Map<ToggleWorkFlowType, List<ToggleType>> getToggles() {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(ToggleWorkFlowType.DELIVERY, CollectionsKt__CollectionsKt.listOf((Object[]) new ToggleType[]{ToggleType.LIST, ToggleType.SUMMARY})));
        }
    },
    INITIALIZE_WITH_MAPS_IN_DELIVERY_FLOW { // from class: com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode.INITIALIZE_WITH_MAPS_IN_DELIVERY_FLOW
        @Override // com.amazon.rabbit.android.shared.itinerary.view.ToggleInitializationMode
        public Map<ToggleWorkFlowType, List<ToggleType>> getToggles() {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(ToggleWorkFlowType.DELIVERY, CollectionsKt__CollectionsKt.listOf((Object[]) new ToggleType[]{ToggleType.LIST, ToggleType.MAP, ToggleType.SUMMARY})));
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ ToggleInitializationMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static EnumEntries<ToggleInitializationMode> getEntries() {
        return $ENTRIES;
    }

    public abstract Map<ToggleWorkFlowType, List<ToggleType>> getToggles();
}
