package com.amazon.rabbit.android.flow.flags;

import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.onroad.core.transporter.OpsType;
import com.amazon.rabbit.android.util.CollectionUtils;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes4.dex */
@Singleton
public class DeliveryFlowHack implements RabbitPreferences {
    public static final String SHARED_PREFS_FILE_DELIVERY_FLOW_HACK = "delivery_flow_hack_shared_prefs_file";
    public static final String TAG = "DeliveryFlowHack";
    public static final String TRANSPORTER_PACKAGE_TYPE_CONFIG_TAG = "rabbit_transporter_package_type_config_pref_tag";
    public static final String TRANSPORTER_PACKAGE_TYPE_SET_TAG = "rabbit_transporter_package_type_set_pref_tag";
    Context mContext;

    @Inject
    public DeliveryFlowHack(Context context) {
        this.mContext = context;
    }

    private Set<OpsType> getOpsTypeSet(Set<String> set) {
        HashSet hashSetNewHashSet = Sets.newHashSet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            hashSetNewHashSet.add(PackageProgram.valueOf(it.next()).opsType);
        }
        return hashSetNewHashSet;
    }

    private Set<String> getPackageProgramNameSet(Set<String> set) {
        if (CollectionUtils.isNullOrEmpty(set)) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            PackageProgram packageProgramFromAccountId = PackageProgram.fromAccountId(it.next());
            if (!hashSet.contains(packageProgramFromAccountId.name())) {
                hashSet.add(packageProgramFromAccountId.name());
            }
        }
        return hashSet;
    }

    private SharedPreferences getSharedPrefs() {
        return this.mContext.getSharedPreferences(SHARED_PREFS_FILE_DELIVERY_FLOW_HACK, 0);
    }

    private void setConfigPackageTypeToSharedPref(String str) {
        Z$$ExternalSyntheticOutline0.m(getSharedPrefs(), TRANSPORTER_PACKAGE_TYPE_CONFIG_TAG, str);
    }

    private void setPackageTypeForConfig(Set<String> set) {
        if (CollectionUtils.isNullOrEmpty(set)) {
            setConfigPackageTypeToSharedPref(PackageProgram.UNKNOWN.name());
            return;
        }
        setConfigPackageTypeToSharedPref(set.iterator().next());
        if (getOpsTypeSet(set).size() > 1) {
            RLog.wtf(TAG, "Multiple OpsTypes! One stop contains both PN and AMZL.");
        }
    }

    private void setPackageTypeSetToSharedPref(Set<String> set) {
        Objects.toString(set);
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        editorEdit.putStringSet(TRANSPORTER_PACKAGE_TYPE_SET_TAG, set);
        editorEdit.apply();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(getSharedPrefs());
    }

    public PackageProgram getConfigPackageType() {
        return PackageProgram.valueOf(getSharedPrefs().getString(TRANSPORTER_PACKAGE_TYPE_CONFIG_TAG, PackageProgram.UNKNOWN.name()));
    }

    public Set<String> getPackageProgramSetFromSharedPref() {
        HashSet hashSet = new HashSet();
        hashSet.add(PackageProgram.UNKNOWN.name());
        Objects.toString(getSharedPrefs().getStringSet(TRANSPORTER_PACKAGE_TYPE_SET_TAG, hashSet));
        return getSharedPrefs().getStringSet(TRANSPORTER_PACKAGE_TYPE_SET_TAG, hashSet);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    public void setPackageType(Set<String> set) {
        if (CollectionUtils.isNullOrEmpty(set)) {
            return;
        }
        Set<String> packageProgramNameSet = getPackageProgramNameSet(set);
        setPackageTypeSetToSharedPref(packageProgramNameSet);
        setPackageTypeForConfig(packageProgramNameSet);
    }
}
