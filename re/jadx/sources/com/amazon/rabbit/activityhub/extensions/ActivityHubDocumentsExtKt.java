package com.amazon.rabbit.activityhub.extensions;

import com.amazon.rabbit.activityhub.statemachine.ActivityHubDocuments;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityHubDocumentsExt.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"countryCodeOrDefault", "", "Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;", "getCountryCodeOrDefault", "(Lcom/amazon/rabbit/activityhub/statemachine/ActivityHubDocuments;)Ljava/lang/String;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ActivityHubDocumentsExtKt {
    public static final String getCountryCodeOrDefault(ActivityHubDocuments activityHubDocuments) {
        String countryCode;
        return (activityHubDocuments == null || (countryCode = activityHubDocuments.getCountryCode()) == null) ? TakePhotoTaskHandlerContractKt.DEFAULT : countryCode;
    }
}
