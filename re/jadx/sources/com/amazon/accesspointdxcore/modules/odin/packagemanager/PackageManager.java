package com.amazon.accesspointdxcore.modules.odin.packagemanager;

import com.amazon.accesspointdxcore.model.common.PackageStatus;
import com.amazon.accesspointdxcore.model.common.enums.PackagePurpose;
import com.amazon.accesspointdxcore.modules.odin.exceptions.InvalidStateTransitionException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.MergeFailureException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.PersistenceException;
import com.amazon.accesspointdxcore.modules.odin.exceptions.RecordNotFoundException;
import com.amazon.accesspointdxcore.modules.odin.model.Package;
import com.amazon.accesspointdxcore.modules.odin.sessionmanager.SessionManagerException;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public interface PackageManager {
    List<Package> extractPackages(List<String> list) throws RecordNotFoundException;

    List<Package> getAllPackages(PackagePurpose packagePurpose) throws PackageManagerException;

    Package getPackageByScannableId(String str) throws RecordNotFoundException;

    void init(List<Package> list) throws MergeFailureException, PersistenceException, SessionManagerException;

    void removeAllPackages() throws PersistenceException, SessionManagerException;

    void removePackagesBeforeLastUpdatedTime(Long l2);

    void updateIsStateUpdated(String str, Boolean bool) throws RecordNotFoundException, PackageManagerException, PersistenceException;

    void updatePackageSlotAllocation(String str, String str2) throws RecordNotFoundException, PackageManagerException, PersistenceException;

    void updatePackageStatus(String str, PackageStatus packageStatus) throws RecordNotFoundException, InvalidStateTransitionException, PackageManagerException, PersistenceException;

    void updateUnsuccessfulHandoffReason(String str, String str2) throws RecordNotFoundException, PackageManagerException, PersistenceException;
}
