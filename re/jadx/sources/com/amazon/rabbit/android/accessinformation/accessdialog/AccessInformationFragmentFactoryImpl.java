package com.amazon.rabbit.android.accessinformation.accessdialog;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationFragmentFactory;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessConfig;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.DropPointAccessConfig;
import com.amazon.rabbit.android.integration.presentation.core.InitializeMposInterstitialActivity;
import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.google.crypto.tink.aead.AesGcmProtoSerialization$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessInformationFragmentFactoryImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessInformationFragmentFactoryImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AccessInformationFragmentFactory;", "<init>", "()V", "create", "Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessInformationFragment;", "primaryStopKey", "", "substopKeys", "", "accessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/DropPointAccessConfig;", "amazonAccessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", InitializeMposInterstitialActivity.NEXT_INTENT, "Landroid/content/Intent;", "nextIntentRequestCode", "", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/DropPointAccessConfig;Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;Landroid/content/Intent;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/accessinformation/accessdialog/AccessInformationFragment;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessInformationFragmentFactoryImpl implements AccessInformationFragmentFactory {
    public static final int $stable = 0;

    @Inject
    public AccessInformationFragmentFactoryImpl() {
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationFragmentFactory
    public /* bridge */ /* synthetic */ Fragment create(String str, List list, DropPointAccessConfig dropPointAccessConfig, AmazonAccessConfig amazonAccessConfig, Intent intent, Integer num) {
        return create(str, (List<String>) list, dropPointAccessConfig, amazonAccessConfig, intent, num);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AccessInformationFragmentFactory
    public AccessInformationFragment create(String primaryStopKey, List<String> substopKeys, DropPointAccessConfig accessConfig, AmazonAccessConfig amazonAccessConfig, Intent nextIntent, Integer nextIntentRequestCode) {
        Intrinsics.checkNotNullParameter(primaryStopKey, "primaryStopKey");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        Intrinsics.checkNotNullParameter(accessConfig, "accessConfig");
        Intrinsics.checkNotNullParameter(amazonAccessConfig, "amazonAccessConfig");
        AccessInformationFragment accessInformationFragment = new AccessInformationFragment();
        Bundle bundleM = AesGcmProtoSerialization$$ExternalSyntheticLambda0.m("com.amazon.rabbit.intent.extra.STOP_ID", primaryStopKey);
        bundleM.putStringArrayList(OnRoadExtras.SUBSTOP_KEYS, new ArrayList<>(substopKeys));
        bundleM.putParcelable("drop_point_mode", accessConfig);
        bundleM.putParcelable("amazon_access_config", amazonAccessConfig);
        bundleM.putParcelable("next_screen_intent", nextIntent);
        if (nextIntentRequestCode != null) {
            bundleM.putInt("next_screen_request_code", nextIntentRequestCode.intValue());
        }
        accessInformationFragment.setArguments(bundleM);
        return accessInformationFragment;
    }
}
