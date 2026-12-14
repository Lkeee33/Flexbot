package com.amazon.rabbit.android.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.amazon.rabbit.android.business.stops.MagicStops$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.google.common.collect.Collections2;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes12.dex */
public class StopsUtils implements RabbitPreferences {
    private static final String KEY_OUT_OF_SEQ_PROCESSED_STOPS = "key_out_of_seq_processed_stops";
    private static final String SHARED_PREF_FILE = "rabbit_stop_utils_shared_pref";
    private final Context mContext;

    @Inject
    public StopsUtils(Context context) {
        this.mContext = context;
    }

    public static boolean areStopsSkipped(List<Stop> list, Stop stop) {
        return areStopsSkipped(list, stop.getStopKey());
    }

    public static boolean areStopsSkipped(List<Stop> list, String str) {
        for (Stop stop : list) {
            if (stop.getStopKey().equals(str)) {
                return false;
            }
            if (StopHelper.isAvailable(stop) && !stop.isSkipped()) {
                return true;
            }
        }
        return false;
    }

    public static Pair<Stop, Integer> getCurrentStopAndPosition(List<Stop> list) {
        Stop stop = null;
        int i2 = 0;
        Stop stop2 = null;
        int i3 = -1;
        while (true) {
            if (i2 >= list.size()) {
                i2 = -1;
                break;
            }
            if (StopHelper.isAvailable(list.get(i2))) {
                if (!list.get(i2).isSkipped()) {
                    stop = list.get(i2);
                    break;
                }
                if (i3 == -1) {
                    stop2 = list.get(i2);
                    i3 = i2;
                }
            }
            i2++;
        }
        if (i2 != -1) {
            i3 = i2;
        }
        if (stop != null) {
            stop2 = stop;
        }
        return new Pair<>(stop2, Integer.valueOf(i3));
    }

    public static String getCurrentStopKey(List<Stop> list) {
        String stopKey = null;
        String str = null;
        for (Stop stop : list) {
            String stopKey2 = stop.getStopKey();
            if (!StopHelper.isCancelled(stop) && !StopHelper.isCompleted(stop)) {
                if (stopKey == null && StopHelper.isAvailable(stop)) {
                    if (!stop.isSkipped()) {
                        stopKey = stopKey2;
                    }
                    if (str == null) {
                        str = stopKey2;
                    }
                }
                if (StopHelper.isInProgress(stop)) {
                    stopKey = stop.getStopKey();
                }
            }
        }
        return stopKey == null ? str : stopKey;
    }

    public static Stop getHighVolumeStop(List<Stop> list) {
        for (Stop stop : list) {
            if (stop.isHighVolumeStop()) {
                return stop;
            }
        }
        return null;
    }

    public static Stop getNextActiveStop(List<Stop> list, Stop stop) {
        ArrayList arrayList = new ArrayList(Collections2.filter(list, new MagicStops$$ExternalSyntheticLambda2()));
        arrayList.remove(stop);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Stop) arrayList.get(0);
    }

    private SharedPreferences getSharedPrefs() {
        return this.mContext.getSharedPreferences(SHARED_PREF_FILE, 0);
    }

    public static String getStopKey(Stop stop) {
        if (stop == null) {
            return null;
        }
        return stop.getStopKey();
    }

    public static List<String> getStopKeys(List<Stop> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Stop> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getStopKey());
        }
        return arrayList;
    }

    public static boolean isHighVolumeStopSkipped(List<Stop> list, String str) {
        for (Stop stop : list) {
            if (stop.getStopKey().equals(str)) {
                return false;
            }
            if (stop.isHighVolumeStop() && StopHelper.isAvailable(stop)) {
                return true;
            }
        }
        return false;
    }

    public void addOutOfSequenceProcessedStop(String str) {
        HashSet hashSetNewHashSet = Sets.newHashSet(getOutOfSequenceProcessedStops());
        hashSetNewHashSet.add(str);
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        editorEdit.putStringSet(KEY_OUT_OF_SEQ_PROCESSED_STOPS, hashSetNewHashSet);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(getSharedPrefs());
    }

    public Set<String> getOutOfSequenceProcessedStops() {
        return Collections.unmodifiableSet(getSharedPrefs().getStringSet(KEY_OUT_OF_SEQ_PROCESSED_STOPS, Collections.EMPTY_SET));
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public boolean isOutOfSequenceStopProcessed(String str) {
        return getOutOfSequenceProcessedStops().contains(str);
    }
}
