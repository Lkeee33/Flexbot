package com.amazon.rabbit.avd.android.dagger;

import com.amazon.rabbit.avd.business.AVDPublicKeyManager;
import com.amazon.rabbit.avd.business.data.AVDDataViewModel;
import com.amazon.rabbit.avd.business.data.P2PDeliveryDetails;
import com.amazon.rabbit.avd.data.AVDLocalStateMachineDataSynchronizer;
import com.amazon.rabbit.avd.presentation.AgeInputDialog;
import com.amazon.rabbit.avd.presentation.ChallengeRecipientAgeFragment;
import com.amazon.rabbit.avd.presentation.challengerecipientage.ChallengeRecipientAgeBuilder;
import com.amazon.rabbit.avd.presentation.donotdeliver.DoNotDeliverBuilder;
import com.amazon.rabbit.avd.presentation.enterrecipientinformation.EnterRecipientInformationBuilder;
import com.amazon.rabbit.avd.presentation.scanid.ScanIdBuilder;
import dagger.Module;

/* JADX INFO: loaded from: classes14.dex */
@Module(complete = false, injects = {AVDLocalStateMachineDataSynchronizer.class, EnterRecipientInformationBuilder.class, DoNotDeliverBuilder.class, ScanIdBuilder.class, AVDDataViewModel.class, AgeInputDialog.class, P2PDeliveryDetails.class, ChallengeRecipientAgeBuilder.class, ChallengeRecipientAgeFragment.class, AVDPublicKeyManager.class}, library = true)
public class AgeVerifiedDeliveryModule {
}
