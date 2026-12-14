package com.amazon.accesspointdxcore.modules.odin.packagemanager.impl;

import com.amazon.accesspointdxcore.model.common.PackageStatus;
import com.amazon.accesspointdxcore.modules.odin.exceptions.MergeFailureException;
import com.amazon.accesspointdxcore.modules.odin.model.Package;
import com.amazon.accesspointdxcore.modules.odin.utils.LoggerUtil;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public final class PackageManagerHelper {
    private final LoggerUtil log;

    @Inject
    public PackageManagerHelper(LoggerUtil loggerUtil) {
        if (loggerUtil == null) {
            throw new NullPointerException("loggerUtil is marked non-null but is null");
        }
        this.log = loggerUtil;
    }

    private PackageStatus getMergeStatus(Package r1, Package r2) throws MergeFailureException {
        return r1.getPackageStatus();
    }

    private Package getMergedPackage(Package r2, Package r3) throws MergeFailureException {
        return Package.builder().packageId(r3.getPackageId()).scannableId(r3.getScannableId()).slotId(r3.getSlotId()).lastUpdatedTimeStamp(r3.getLastUpdatedTimeStamp()).slotPreference(r3.getSlotPreference()).priority(r3.getPriority()).purpose(r3.getPurpose()).packageStatus(getMergeStatus(r3, r2)).unsuccessfulHandOffReason(r3.getUnsuccessfulHandOffReason()).isStateUpdated(r3.getIsStateUpdated()).build();
    }

    public boolean isPackageStateTransitionValid(PackageStatus packageStatus, PackageStatus packageStatus2) {
        if (packageStatus == null) {
            throw new NullPointerException("currentPackageStatus is marked non-null but is null");
        }
        if (packageStatus2 != null) {
            return true;
        }
        throw new NullPointerException("newPackageStatus is marked non-null but is null");
    }

    public Map<String, Package> mergePackages(Map<String, Package> map, Map<String, Package> map2) throws MergeFailureException {
        if (map == null) {
            throw new NullPointerException("scannableIdToPersistedPackage is marked non-null but is null");
        }
        if (map2 == null) {
            throw new NullPointerException("scannableIdToNewPackage is marked non-null but is null");
        }
        HashMap map3 = new HashMap(map2);
        for (Map.Entry<String, Package> entry : map.entrySet()) {
            map3.put(entry.getKey(), getMergedPackage((Package) map3.get(entry.getKey()), entry.getValue()));
        }
        return map3;
    }
}
