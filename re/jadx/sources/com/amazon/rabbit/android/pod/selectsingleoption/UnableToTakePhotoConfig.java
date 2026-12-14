package com.amazon.rabbit.android.pod.selectsingleoption;

import com.amazon.meridian.alert.MeridianAlert;
import com.amazon.rabbit.android.delivery.R;
import com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption;
import com.amazon.rabbit.android.presentation.selectsingleoption.TextWithSubtextSelectSingleOption;
import com.amazon.rabbit.android.presentation.selectsingleoption.config.SelectSingleOptionConfig;
import com.amazon.rabbit.android.shared.resources.StringsProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnableToTakePhotoConfig.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/pod/selectsingleoption/UnableToTakePhotoConfig;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/config/SelectSingleOptionConfig;", "<init>", "()V", UnableToTakePhotoConfig.CAMERA_NOT_WORKING, "", UnableToTakePhotoConfig.CUSTOMER_REFUSED_PHOTO, UnableToTakePhotoConfig.CUSTOMER_TOOK_PACKAGE, "options", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "stringsProvider", "Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnableToTakePhotoConfig implements SelectSingleOptionConfig {
    private static final String CAMERA_NOT_WORKING = "CAMERA_NOT_WORKING";
    private static final String CUSTOMER_REFUSED_PHOTO = "CUSTOMER_REFUSED_PHOTO";
    private static final String CUSTOMER_TOOK_PACKAGE = "CUSTOMER_TOOK_PACKAGE";
    public static final UnableToTakePhotoConfig INSTANCE = new UnableToTakePhotoConfig();

    private UnableToTakePhotoConfig() {
    }

    @Override // com.amazon.rabbit.android.presentation.selectsingleoption.config.SelectSingleOptionConfig
    public List<SelectSingleOption> options(StringsProvider stringsProvider) {
        Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
        boolean z2 = false;
        boolean z3 = false;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new TextWithSubtextSelectSingleOption[]{new TextWithSubtextSelectSingleOption(CAMERA_NOT_WORKING, stringsProvider.getString(R.string.cameraNotWorkingTitle), false, z2, z3, null, null, 124, null), new TextWithSubtextSelectSingleOption(CUSTOMER_REFUSED_PHOTO, stringsProvider.getString(R.string.customerRefusedPhotoTitle), z2, z3, true, stringsProvider.getString(R.string.customerRefusedPhotoSubtitle), MeridianAlert.Type.INFORMATIONAL, 12, null), new TextWithSubtextSelectSingleOption(CUSTOMER_TOOK_PACKAGE, stringsProvider.getString(R.string.customerTookPackageTitle), z3, false, false, null, null, 124, null)});
    }
}
