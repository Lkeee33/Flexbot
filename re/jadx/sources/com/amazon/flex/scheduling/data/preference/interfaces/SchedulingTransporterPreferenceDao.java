package com.amazon.flex.scheduling.data.preference.interfaces;

import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingTransporterPreferenceDao.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000b\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/preference/interfaces/SchedulingTransporterPreferenceDao;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "getFirstTimeExperience", "", "key", "", "saveFirstTimeExperience", "", "getOfferGroupIdForChanceIndicator", "saveOfferGroupIdForChanceIndicator", "value", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingTransporterPreferenceDao extends RabbitPreferences {
    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    void clear();

    boolean getFirstTimeExperience(String key);

    String getOfferGroupIdForChanceIndicator();

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    Scope getScope();

    void saveFirstTimeExperience(String key);

    void saveOfferGroupIdForChanceIndicator(String value);
}
