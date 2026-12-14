package com.amazon.flex.scheduling.data;

import com.amazon.flex.offer.commonmodel.OfferExperienceVersion;
import com.amazon.flex.scheduling.data.offer.OfferTabs;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SchedulingOptionsManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/SchedulingOptionsManager;", "", "getOffersExperienceSupportedTabs", "", "Lcom/amazon/flex/scheduling/data/offer/OfferTabs;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOffersExperienceSupportedTabs", "", "tabs", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOffersExperienceVersion", "Lcom/amazon/flex/offer/commonmodel/OfferExperienceVersion;", "saveOffersExperienceVersion", "version", "(Lcom/amazon/flex/offer/commonmodel/OfferExperienceVersion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isV7OfferExperience", "", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingOptionsManager {
    Object clear(Continuation<? super Unit> continuation);

    Object getOffersExperienceSupportedTabs(Continuation<? super List<? extends OfferTabs>> continuation);

    Object getOffersExperienceVersion(Continuation<? super OfferExperienceVersion> continuation);

    Scope getScope();

    Object isV7OfferExperience(Continuation<? super Boolean> continuation);

    Object saveOffersExperienceSupportedTabs(List<? extends OfferTabs> list, Continuation<? super Unit> continuation);

    Object saveOffersExperienceVersion(OfferExperienceVersion offerExperienceVersion, Continuation<? super Unit> continuation);
}
