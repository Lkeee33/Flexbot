package com.amazon.rabbit.android.onroad.core.avd.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline;
import com.amazon.rabbit.android.data.stops.model.Address;
import com.amazon.rabbit.android.data.stops.model.Substop;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import com.amazon.rabbit.android.scanner.CameraScanMetricsHelper;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k.Y$$ExternalSyntheticLambda29;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public class AVDDataCollectionConfiguration {
    public static final AVDDataCollectionConfiguration EMPTY;
    private static final String TAG = "AVDDataCollectionConfiguration";
    private static final ImmutableMap<String, String> US_STATES_ABBREVIATION_MAP_HACK;
    private final List<String> canRecordDOB;
    private final List<String> canRecordIdDetails;
    private final List<String> canRecordName;

    static {
        List list = Collections.EMPTY_LIST;
        EMPTY = new AVDDataCollectionConfiguration(list, list, list);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        builder.put("alabama", "AL");
        builder.put("alaska", "AK");
        builder.put("arizona", "AZ");
        builder.put("arkansas", CameraScanMetricsHelper.SCANNER_TYPE_AR);
        builder.put("california", "CA");
        builder.put("colorado", "CO");
        builder.put("connecticut", "CT");
        builder.put("delaware", "DE");
        builder.put("florida", "FL");
        builder.put("georgia", "GA");
        builder.put("hawaii", "HI");
        builder.put("idaho", "ID");
        builder.put("illinois", "IL");
        builder.put("indiana", IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE);
        builder.put("iowa", "IA");
        builder.put("kansas", "KS");
        builder.put("kentucky", "KY");
        builder.put("louisiana", "LA");
        builder.put("maine", "ME");
        builder.put("maryland", "MD");
        builder.put("massachusetts", "MA");
        builder.put("michigan", "MI");
        builder.put("minnesota", "MN");
        builder.put("mississippi", "MS");
        builder.put("missouri", "MO");
        builder.put("montana", "MT");
        builder.put("nebraska", "NE");
        builder.put("nevada", "NV");
        builder.put("new hampshire", "NH");
        builder.put("new jersey", "NJ");
        builder.put("new mexico", "NM");
        builder.put("new york", "NY");
        builder.put("north carolina", "NC");
        builder.put("north dakota", "ND");
        builder.put("ohio", "OH");
        builder.put("oklahoma", "OK");
        builder.put("oregon", "OR");
        builder.put("pennsylvania", "PA");
        builder.put("rhode island", "RI");
        builder.put("south carolina", CitiboxBleTimeline.SCAN_STARTED);
        builder.put("south dakota", "SD");
        builder.put("tennessee", "TN");
        builder.put("texas", "TX");
        builder.put("utah", "UT");
        builder.put("vermont", "VT");
        builder.put("virginia", "VA");
        builder.put("washington", "WA");
        builder.put("west virginia", "WV");
        builder.put("wisconsin", "WI");
        builder.put("wyoming", "WY");
        US_STATES_ABBREVIATION_MAP_HACK = builder.buildOrThrow();
    }

    public AVDDataCollectionConfiguration(List<String> list, List<String> list2, List<String> list3) {
        this.canRecordName = list;
        this.canRecordDOB = list2;
        this.canRecordIdDetails = list3;
    }

    private boolean canRecordDetailsByAddress(@Nullable List<String> list, @NonNull Address address) {
        return containsIgnoreCase(list, address.getCountry()) || containsIgnoreCase(list, normalizeState(address.getState()));
    }

    private boolean containsIgnoreCase(@Nullable List<String> list, @NonNull String str) {
        if (list == null) {
            RLog.wtf(TAG, "AVD configuration is null");
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    private Address getAddressFromSubstops(List<Substop> list) {
        Address location = null;
        String country = null;
        String strNormalizeState = null;
        for (Substop substop : list) {
            if (location == null) {
                location = substop.getLocation();
            }
            if (country == null && strNormalizeState == null) {
                country = location.getCountry();
                strNormalizeState = normalizeState(location.getState());
            } else {
                if (!location.getCountry().equalsIgnoreCase(country)) {
                    RLog.wtf(TAG, "Found two different countries in substop %s", substop.getSubstopKey());
                }
                if (location.getState() != null && !normalizeState(location.getState()).equals(strNormalizeState)) {
                    RLog.wtf(TAG, "Found two different states in substop %s", substop.getSubstopKey());
                }
            }
        }
        if (location != null) {
            return location;
        }
        throw new IllegalStateException("No address found for substop: " + CollectionsKt___CollectionsKt.map(list, new Y$$ExternalSyntheticLambda29(5)));
    }

    private String normalizeState(String str) {
        String lowerCase = str.toLowerCase();
        ImmutableMap<String, String> immutableMap = US_STATES_ABBREVIATION_MAP_HACK;
        return immutableMap.containsKey(lowerCase) ? immutableMap.get(lowerCase) : str.toUpperCase();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AVDDataCollectionConfiguration;
    }

    public boolean canRecordDOB(@NonNull List<Substop> list) {
        return canRecordDetailsByAddress(this.canRecordDOB, getAddressFromSubstops(list));
    }

    public boolean canRecordIdDetails(@NonNull Address address) {
        return canRecordDetailsByAddress(this.canRecordIdDetails, address);
    }

    public boolean canRecordIdDetails(@NonNull List<Substop> list) {
        return canRecordDetailsByAddress(this.canRecordIdDetails, getAddressFromSubstops(list));
    }

    public boolean canRecordName(@NonNull Address address) {
        return canRecordDetailsByAddress(this.canRecordName, address);
    }

    public boolean canRecordName(@NonNull List<Substop> list) {
        return canRecordDetailsByAddress(this.canRecordName, getAddressFromSubstops(list));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AVDDataCollectionConfiguration)) {
            return false;
        }
        AVDDataCollectionConfiguration aVDDataCollectionConfiguration = (AVDDataCollectionConfiguration) obj;
        if (!aVDDataCollectionConfiguration.canEqual(this)) {
            return false;
        }
        List<String> list = this.canRecordName;
        List<String> list2 = aVDDataCollectionConfiguration.canRecordName;
        if (list != null ? !list.equals(list2) : list2 != null) {
            return false;
        }
        List<String> list3 = this.canRecordDOB;
        List<String> list4 = aVDDataCollectionConfiguration.canRecordDOB;
        if (list3 != null ? !list3.equals(list4) : list4 != null) {
            return false;
        }
        List<String> list5 = this.canRecordIdDetails;
        List<String> list6 = aVDDataCollectionConfiguration.canRecordIdDetails;
        return list5 != null ? list5.equals(list6) : list6 == null;
    }

    public int hashCode() {
        List<String> list = this.canRecordName;
        int iHashCode = list == null ? 43 : list.hashCode();
        List<String> list2 = this.canRecordDOB;
        int i2 = (iHashCode + 59) * 59;
        int iHashCode2 = list2 == null ? 43 : list2.hashCode();
        List<String> list3 = this.canRecordIdDetails;
        return ((i2 + iHashCode2) * 59) + (list3 != null ? list3.hashCode() : 43);
    }
}
