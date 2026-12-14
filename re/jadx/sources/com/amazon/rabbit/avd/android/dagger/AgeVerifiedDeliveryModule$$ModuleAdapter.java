package com.amazon.rabbit.avd.android.dagger;

import dagger.internal.ModuleAdapter;

/* JADX INFO: loaded from: classes14.dex */
public final class AgeVerifiedDeliveryModule$$ModuleAdapter extends ModuleAdapter<AgeVerifiedDeliveryModule> {
    private static final String[] INJECTS = {"members/com.amazon.rabbit.avd.data.AVDLocalStateMachineDataSynchronizer", "members/com.amazon.rabbit.avd.presentation.enterrecipientinformation.EnterRecipientInformationBuilder", "members/com.amazon.rabbit.avd.presentation.donotdeliver.DoNotDeliverBuilder", "members/com.amazon.rabbit.avd.presentation.scanid.ScanIdBuilder", "members/com.amazon.rabbit.avd.business.data.AVDDataViewModel", "members/com.amazon.rabbit.avd.presentation.AgeInputDialog", "members/com.amazon.rabbit.avd.business.data.P2PDeliveryDetails", "members/com.amazon.rabbit.avd.presentation.challengerecipientage.ChallengeRecipientAgeBuilder", "members/com.amazon.rabbit.avd.presentation.ChallengeRecipientAgeFragment", "members/com.amazon.rabbit.avd.business.AVDPublicKeyManager"};
    private static final Class<?>[] STATIC_INJECTIONS = new Class[0];
    private static final Class<?>[] INCLUDES = new Class[0];

    public AgeVerifiedDeliveryModule$$ModuleAdapter() {
        super(AgeVerifiedDeliveryModule.class, INJECTS, STATIC_INJECTIONS, false, INCLUDES, false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.ModuleAdapter
    public AgeVerifiedDeliveryModule newModule() {
        return new AgeVerifiedDeliveryModule();
    }
}
