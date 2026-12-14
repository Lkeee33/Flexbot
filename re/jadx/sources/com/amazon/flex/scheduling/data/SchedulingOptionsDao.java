package com.amazon.flex.scheduling.data;

import com.amazon.flex.offer.commonmodel.OfferExperienceVersion;
import com.amazon.flex.scheduling.data.offer.OfferTabs;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingOptionsDao.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\n\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/SchedulingOptionsDao;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "getOffersExperienceSupportedTabs", "", "Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "saveOffersExperienceSupportedTabs", "", "tabs", "getOffersExperienceVersion", "Lcom/amazon/flex/offer/commonmodel/OfferExperienceVersion;", "saveOffersExperienceVersion", "version", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingOptionsDao extends RabbitPreferences {
    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    void clear();

    List<OfferTabs> getOffersExperienceSupportedTabs();

    OfferExperienceVersion getOffersExperienceVersion();

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    Scope getScope();

    void saveOffersExperienceSupportedTabs(List<? extends OfferTabs> tabs);

    void saveOffersExperienceVersion(OfferExperienceVersion version);
}
