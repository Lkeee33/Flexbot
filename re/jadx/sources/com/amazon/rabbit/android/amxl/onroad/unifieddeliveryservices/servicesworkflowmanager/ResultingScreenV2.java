package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.servicesworkflowmanager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ServicesWorkflowManagerV2Interactor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/servicesworkflowmanager/ResultingScreenV2;", "", "<init>", "(Ljava/lang/String;I)V", "SERVICES_CHECKLIST", "REVIEW_ORDER", "WASTE_LAUNCH", "WASTE_SELECT_EWC_FORM", "WASTE_FORM_REVIEW", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
enum ResultingScreenV2 {
    SERVICES_CHECKLIST,
    REVIEW_ORDER,
    WASTE_LAUNCH,
    WASTE_SELECT_EWC_FORM,
    WASTE_FORM_REVIEW;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ResultingScreenV2> getEntries() {
        return $ENTRIES;
    }
}
