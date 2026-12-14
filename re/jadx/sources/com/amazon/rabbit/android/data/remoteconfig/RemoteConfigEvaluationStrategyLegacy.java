package com.amazon.rabbit.android.data.remoteconfig;

import androidx.annotation.NonNull;
import com.amazon.rabbit.android.data.remoteconfig.model.Feature;
import com.amazon.rabbit.android.data.remoteconfig.model.RuleSet;
import com.amazon.rabbit.android.log.RLog;
import com.google.common.base.Strings;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteConfigEvaluationStrategyLegacy implements RemoteConfigEvaluationStrategy {
    private static final String LOG_TAG = "RemoteConfigEvaluationStrategyLegacy";
    private final RuleSet mCriteria;
    private final List<Feature> mFeatureSpecificationList;

    public RemoteConfigEvaluationStrategyLegacy(List<Feature> list, RuleSet ruleSet) {
        this.mFeatureSpecificationList = list;
        this.mCriteria = ruleSet;
    }

    private boolean largerThan(Double d2, Double d3) {
        if (d2 == null) {
            return true;
        }
        if (d3 == null) {
            return false;
        }
        try {
            return d2.doubleValue() > d3.doubleValue();
        } catch (IllegalArgumentException e2) {
            RLog.wtf(LOG_TAG, "the check is not valid because the exception: %s", e2);
            return false;
        }
    }

    private boolean largerThan(String str, String str2) {
        if (Strings.isNullOrEmpty(str)) {
            return true;
        }
        if (Strings.isNullOrEmpty(str2)) {
            return false;
        }
        try {
            return ruleValueComparator(str, str2) > 0;
        } catch (IllegalArgumentException e2) {
            RLog.wtf(LOG_TAG, "the check is not valid because the exception: %s", e2);
            return false;
        }
    }

    private boolean matchRule(RuleSet ruleSet, RuleSet ruleSet2) {
        return ruleValueEqualComparator(ruleSet.getIsoCountryCode(), ruleSet2.getIsoCountryCode()) && ruleValueEqualComparator(ruleSet.getServiceRegionId(), ruleSet2.getServiceRegionId()) && ruleValueEqualComparator(ruleSet.getServiceAreaId(), ruleSet2.getServiceAreaId()) && ruleValueEqualComparator(ruleSet.getDeviceModel(), ruleSet2.getDeviceModel()) && ruleValueEqualComparator(ruleSet.getDeviceManufacturer(), ruleSet2.getDeviceManufacturer()) && largerThan(ruleSet.getMinimumOSVersion(), ruleSet2.getMinimumOSVersion()) && largerThan(ruleSet.getMinimumRAMSize(), ruleSet2.getMinimumRAMSize());
    }

    private boolean matchRuleSet(List<RuleSet> list, RuleSet ruleSet) {
        if (list != null && !list.isEmpty()) {
            Iterator<RuleSet> it = list.iterator();
            while (it.hasNext()) {
                if (matchRule(it.next(), ruleSet)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean processFeatureSpecification(Feature feature, RuleSet ruleSet) {
        List<RuleSet> enabled = feature.getEnabled();
        List<RuleSet> disabled = feature.getDisabled();
        if ((enabled == null || enabled.isEmpty()) && (disabled == null || disabled.isEmpty())) {
            return true;
        }
        return matchRuleSet(enabled, ruleSet) && !matchRuleSet(disabled, ruleSet);
    }

    private int ruleValueComparator(@NonNull String str, @NonNull String str2) throws IllegalArgumentException {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i2 = 0;
        while (i2 < strArrSplit.length && i2 < strArrSplit2.length && strArrSplit[i2].equals(strArrSplit2[i2])) {
            i2++;
        }
        if (i2 >= strArrSplit.length || i2 >= strArrSplit2.length) {
            return strArrSplit.length - strArrSplit2.length;
        }
        try {
            return Integer.valueOf(strArrSplit[i2]).compareTo(Integer.valueOf(strArrSplit2[i2]));
        } catch (NumberFormatException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    private boolean ruleValueEqualComparator(String str, String str2) {
        return Strings.isNullOrEmpty(str) || str.equalsIgnoreCase(str2);
    }

    @Override // com.amazon.rabbit.android.data.remoteconfig.RemoteConfigEvaluationStrategy
    public <T> T getFeatureValue(RemoteConfigId remoteConfigId, Class<T> cls) {
        try {
            List<Feature> list = this.mFeatureSpecificationList;
            if (list != null && !list.isEmpty()) {
                for (Feature feature : this.mFeatureSpecificationList) {
                    Object value = feature.getValue();
                    if (processFeatureSpecification(feature, this.mCriteria)) {
                        return cls.cast(value);
                    }
                }
                return null;
            }
            Objects.toString(remoteConfigId);
            return null;
        } catch (Exception e2) {
            RLog.e(LOG_TAG, "Exception occurred while evaluating feature value from config for feature" + remoteConfigId.getId(), e2);
        }
    }
}
