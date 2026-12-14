package com.amazon.ironhide.dagger;

import com.amazon.ironhide.presentation.checkin.partner.helper.QRGeneratorBuilder;
import com.amazon.ironhide.providerdetailsdocumenttasks.GetStoredProviderDetailsDocumentTaskHandlerBuilder;
import com.amazon.ironhide.providerdetailsdocumenttasks.ValidateAndStoreProviderDetailsDocumentTaskHandlerBuilder;
import com.amazon.ironhide.synchronizer.RabbitIronhideHelperSynchronizer;
import dagger.Module;

/* JADX INFO: loaded from: classes24.dex */
@Module(complete = false, injects = {GetStoredProviderDetailsDocumentTaskHandlerBuilder.class, ValidateAndStoreProviderDetailsDocumentTaskHandlerBuilder.class, RabbitIronhideHelperSynchronizer.class, QRGeneratorBuilder.class}, library = true)
public class RabbitIronhideHelperDaggerModule {
}
