package com.amazon.weblab.mobile.experimental;

import android.util.Log;
import com.amazon.weblab.mobile.model.TreatmentAssignment;
import com.amazon.weblab.mobile.utils.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes18.dex */
public class PlatformWeblabsGlobalState {
    private static final long MIN_TRIGGER_INTERVAL_MILLIS = 600000;
    private static final ConcurrentHashMap<PlatformWeblabs, TreatmentAssignment> mInternalWeblabs = new ConcurrentHashMap<>();
    static final ConcurrentHashMap<PlatformWeblabs, TreatmentAssignment> mUpdatedOnlyOnStartupWeblabs = new ConcurrentHashMap<>();
    private static long lastTriggeredTime = 0;

    private static boolean canTrigger(TreatmentAssignment treatmentAssignment) {
        return (treatmentAssignment == null || !treatmentAssignment.canTrigger() || treatmentAssignment.isLocked()) ? false : true;
    }

    public static void clear() {
        mInternalWeblabs.clear();
    }

    private static TreatmentAssignment createDefaultTreatment(String str, String str2) {
        TreatmentAssignment treatmentAssignment = new TreatmentAssignment(str, str2, TreatmentAssignment.DEFAULT_ALLOCATION_VERSION, 0L, 0L, false, System.currentTimeMillis());
        treatmentAssignment.setLocked(false);
        return treatmentAssignment;
    }

    public static String getClientGatingWeblabTreatment() {
        return getWeblabTreatment(PlatformWeblabs.MBM_V2_CLIENT).getTreatment();
    }

    public static List<TreatmentAssignment> getTreatmentsToTrigger() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - lastTriggeredTime) < 600000) {
            return null;
        }
        lastTriggeredTime = jCurrentTimeMillis;
        Collection<TreatmentAssignment> collectionValues = mInternalWeblabs.values();
        ArrayList arrayList = new ArrayList();
        for (TreatmentAssignment treatmentAssignment : collectionValues) {
            if (canTrigger(treatmentAssignment)) {
                arrayList.add(treatmentAssignment);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static TreatmentAssignment getWeblabTreatment(PlatformWeblabs platformWeblabs) {
        if (platformWeblabs.isUpdateOnlyOnce()) {
            ConcurrentHashMap<PlatformWeblabs, TreatmentAssignment> concurrentHashMap = mUpdatedOnlyOnStartupWeblabs;
            TreatmentAssignment treatmentAssignment = concurrentHashMap.get(platformWeblabs);
            if (treatmentAssignment == null) {
                platformWeblabs.toString();
                concurrentHashMap.putIfAbsent(platformWeblabs, createDefaultTreatment(platformWeblabs.getWeblabName(), platformWeblabs.getDefaultTreatment()));
                treatmentAssignment = concurrentHashMap.get(platformWeblabs);
            }
            StringBuilder sb = new StringBuilder("getWeblabTreatment (isUpdateOnlyOnce): ");
            sb.append(platformWeblabs);
            sb.append("/");
            sb.append(treatmentAssignment != null ? treatmentAssignment.getTreatment() : "null");
            Log.i(Constants.TAG, sb.toString());
            return treatmentAssignment;
        }
        TreatmentAssignment treatmentAssignment2 = mInternalWeblabs.get(platformWeblabs);
        if (treatmentAssignment2 == null) {
            Log.i(Constants.TAG, "getWeblabTreatment (from default): " + platformWeblabs + "/" + platformWeblabs.getDefaultTreatment());
            return createDefaultTreatment(platformWeblabs.getWeblabName(), platformWeblabs.getDefaultTreatment());
        }
        Log.i(Constants.TAG, "getWeblabTreatment (from map): " + platformWeblabs + "/" + treatmentAssignment2.getTreatment());
        return treatmentAssignment2;
    }

    public static boolean isMinervaActive() {
        return getWeblabTreatment(PlatformWeblabs.MBM_MINERVA).getTreatment().equals("T1");
    }

    public static void resetLastTriggeredTime() {
        lastTriggeredTime = 0L;
    }

    public static void setWeblabTreatment(PlatformWeblabs platformWeblabs, TreatmentAssignment treatmentAssignment) {
        if (platformWeblabs.isUpdateOnlyOnce()) {
            mUpdatedOnlyOnStartupWeblabs.putIfAbsent(platformWeblabs, treatmentAssignment);
        }
        mInternalWeblabs.put(platformWeblabs, treatmentAssignment);
        Log.i(Constants.TAG, "setWeblabTreatment: " + platformWeblabs + "/" + treatmentAssignment.getTreatment());
    }
}
