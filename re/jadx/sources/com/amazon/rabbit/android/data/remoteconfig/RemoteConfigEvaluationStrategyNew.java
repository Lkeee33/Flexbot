package com.amazon.rabbit.android.data.remoteconfig;

import androidx.annotation.NonNull;
import com.amazon.rabbit.android.data.remoteconfig.model.Feature;
import com.amazon.rabbit.android.data.remoteconfig.model.RuleSet;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.util.CollectionUtils;
import com.google.common.base.Strings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteConfigEvaluationStrategyNew implements RemoteConfigEvaluationStrategy {
    private static final String LOG_TAG = "RemoteConfigEvaluationStrategyNew";
    private final RuleSet mCriteria;
    private final List<Feature> mFeatureSpecificationList;

    public RemoteConfigEvaluationStrategyNew(List<Feature> list, RuleSet ruleSet) {
        this.mFeatureSpecificationList = list;
        this.mCriteria = ruleSet;
    }

    private Pair<Boolean, Long> getIsEnabledAndPrecedencePair(Feature feature) {
        List<RuleSet> enabled = feature.getEnabled();
        List<RuleSet> disabled = feature.getDisabled();
        if (CollectionUtils.isNullOrEmpty(enabled) && CollectionUtils.isNullOrEmpty(disabled)) {
            return new ImmutablePair(Boolean.TRUE, 0L);
        }
        Long precedenceOfRulesList = getPrecedenceOfRulesList(disabled);
        boolean z2 = false;
        if (precedenceOfRulesList.longValue() == 0) {
            precedenceOfRulesList = getPrecedenceOfRulesList(enabled);
            if (precedenceOfRulesList.longValue() > 0) {
                z2 = true;
            }
        }
        return new ImmutablePair(Boolean.valueOf(z2), precedenceOfRulesList);
    }

    private long getNonNullFieldsNum(RuleSet ruleSet) {
        long j2 = ruleSet.getMinimumRAMSize() != null ? 1L : 0L;
        if (ruleSet.getDeviceManufacturer() != null) {
            j2++;
        }
        if (ruleSet.getDeviceModel() != null) {
            j2++;
        }
        if (ruleSet.getIsoCountryCode() != null) {
            j2++;
        }
        if (ruleSet.getMinimumOSVersion() != null) {
            j2++;
        }
        if (ruleSet.getServiceAreaId() != null) {
            j2++;
        }
        return ruleSet.getServiceRegionId() != null ? j2 + 1 : j2;
    }

    private Long getPrecedenceOfRulesList(List<RuleSet> list) {
        Long l2 = 0L;
        if (CollectionUtils.isNullOrEmpty(list)) {
            return l2;
        }
        Iterator<RuleSet> it = list.iterator();
        while (it.hasNext()) {
            Long rulePrecedence = getRulePrecedence(it.next());
            if (rulePrecedence.longValue() > l2.longValue()) {
                l2 = rulePrecedence;
            }
        }
        return l2;
    }

    private Long getRulePrecedence(RuleSet ruleSet) {
        if (matchRule(ruleSet, this.mCriteria)) {
            return Long.valueOf(getNonNullFieldsNum(ruleSet));
        }
        return 0L;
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
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (Feature feature : this.mFeatureSpecificationList) {
                    Pair<Boolean, Long> isEnabledAndPrecedencePair = getIsEnabledAndPrecedencePair(feature);
                    Long right = isEnabledAndPrecedencePair.getRight();
                    boolean zBooleanValue = isEnabledAndPrecedencePair.getLeft().booleanValue();
                    if (map2.containsKey(feature)) {
                        if (((Long) map2.get(feature)).longValue() < right.longValue()) {
                            map2.put(feature, right);
                            if (zBooleanValue) {
                                map.put(feature, feature.getValue());
                            } else {
                                map.remove(feature);
                            }
                        }
                    } else if (zBooleanValue) {
                        map2.put(feature, right);
                        map.put(feature, feature.getValue());
                    }
                }
                Map.Entry entry = null;
                for (Map.Entry entry2 : map2.entrySet()) {
                    if (entry == null || ((Long) entry2.getValue()).compareTo((Long) entry.getValue()) > 0) {
                        entry = entry2;
                    }
                }
                if (entry != null) {
                    return cls.cast(map.get(entry.getKey()));
                }
                return null;
            }
            Objects.toString(remoteConfigId);
            return null;
        } catch (Exception e2) {
            RLog.e(LOG_TAG, "Exception occurred while evaluating feature value from config for feature" + remoteConfigId.getId(), e2);
            return null;
        }
    }
}
