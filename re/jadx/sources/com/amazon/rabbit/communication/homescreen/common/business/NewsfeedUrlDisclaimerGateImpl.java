package com.amazon.rabbit.communication.homescreen.common.business;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewsfeedUrlDisclaimerGateImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/common/business/NewsfeedUrlDisclaimerGateImpl;", "Lcom/amazon/rabbit/communication/homescreen/common/business/NewsfeedUrlDisclaimerGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEnabled", "", "RabbitAndroidHomescreenCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedUrlDisclaimerGateImpl implements NewsfeedUrlDisclaimerGate {
    private final WeblabManager weblabManager;

    @Inject
    public NewsfeedUrlDisclaimerGateImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.communication.homescreen.common.business.NewsfeedUrlDisclaimerGate
    public boolean isEnabled() {
        return this.weblabManager.isTreatment(NewsfeedWeblab.NEWSFEED_NON_AMAZON_URL_DISCLAIMER, new String[0]);
    }
}
