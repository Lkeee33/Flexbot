package com.amazon.rabbit.android.presentation.pickup.fsm;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: FSMPickupInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/fsm/FSMConstants;", "", "<init>", "()V", "ORDER_ID", "", "DIRECTED_ID", "SNOW_APP_SCHEME", "SNOW_APP_HOST", "FSM_CALLBACK", "SNOW_DOWNLOAD_LINK", "DIALOG_TYPE_ATTRIBUTE_VALUE", "SERVICE_NAME_SNOW", "FLEX_SOURCE", "DEEPLINK_SOURCE", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FSMConstants {
    public static final int $stable = 0;
    public static final String DEEPLINK_SOURCE = "source";
    public static final String DIALOG_TYPE_ATTRIBUTE_VALUE = "FullServiceShopDialog";
    public static final String DIRECTED_ID = "directedId";
    public static final String FLEX_SOURCE = "com.amazon.flex";
    public static final String FSM_CALLBACK = "fsm";
    public static final FSMConstants INSTANCE = new FSMConstants();
    public static final String ORDER_ID = "orderId";
    public static final String SERVICE_NAME_SNOW = "SNOW";
    public static final String SNOW_APP_HOST = "open";
    public static final String SNOW_APP_SCHEME = "com.amazon.pnsa";
    public static final String SNOW_DOWNLOAD_LINK = "https://www.amazon.com/getshopperandroid";

    private FSMConstants() {
    }
}
