package com.amazon.rabbit.android.presentation.keyforbusiness.accessinformation;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentManager;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessConfig;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.DropPointAccessConfig;
import com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessInformationActivityNavigatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J6\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/keyforbusiness/accessinformation/AccessInformationActivityNavigatorImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/shim/AccessInformationNavigator;", "<init>", "()V", "show", "", "context", "Landroid/content/Context;", "substopKeys", "", "", "primaryStopKey", "accessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/DropPointAccessConfig;", "amazonAccessConfig", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessConfig;", "getIntent", "Landroid/content/Intent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessInformationActivityNavigatorImpl implements AccessInformationNavigator {
    public static final int $stable = 0;

    @Inject
    public AccessInformationActivityNavigatorImpl() {
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator
    public Intent getIntent(Context context, List<String> substopKeys, String primaryStopKey, DropPointAccessConfig accessConfig, AmazonAccessConfig amazonAccessConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        Intrinsics.checkNotNullParameter(primaryStopKey, "primaryStopKey");
        Intrinsics.checkNotNullParameter(accessConfig, "accessConfig");
        Intrinsics.checkNotNullParameter(amazonAccessConfig, "amazonAccessConfig");
        return AccessInformationActivity.Companion.getIntent$app_StandaloneDefaultPermProdRelease$default(AccessInformationActivity.INSTANCE, context, substopKeys, primaryStopKey, accessConfig, amazonAccessConfig, null, null, 96, null);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator
    @Deprecated
    public /* bridge */ void show(Context context, FragmentManager fragmentManager, List<String> list, String str, DropPointAccessConfig dropPointAccessConfig, AmazonAccessConfig amazonAccessConfig) {
        super.show(context, fragmentManager, list, str, dropPointAccessConfig, amazonAccessConfig);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator
    @Deprecated
    public /* bridge */ void show(Context context, FragmentManager fragmentManager, List<String> list, String str, DropPointAccessConfig dropPointAccessConfig, String str2) {
        super.show(context, fragmentManager, list, str, dropPointAccessConfig, str2);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator
    public void show(Context context, List<String> substopKeys, String primaryStopKey, DropPointAccessConfig accessConfig, AmazonAccessConfig amazonAccessConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        Intrinsics.checkNotNullParameter(primaryStopKey, "primaryStopKey");
        Intrinsics.checkNotNullParameter(accessConfig, "accessConfig");
        Intrinsics.checkNotNullParameter(amazonAccessConfig, "amazonAccessConfig");
        AccessInformationActivity.Companion.show$app_StandaloneDefaultPermProdRelease$default(AccessInformationActivity.INSTANCE, context, substopKeys, primaryStopKey, accessConfig, amazonAccessConfig, null, null, 96, null);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.shim.AccessInformationNavigator
    public /* bridge */ void show(Context context, List<String> list, String str, DropPointAccessConfig dropPointAccessConfig, String str2) {
        super.show(context, list, str, dropPointAccessConfig, str2);
    }
}
