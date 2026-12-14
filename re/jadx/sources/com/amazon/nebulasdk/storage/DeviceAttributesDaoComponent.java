package com.amazon.nebulasdk.storage;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.nebulasdk.dao.NebulaLoggedInScopeCallback;
import kotlin.Metadata;

/* JADX INFO: compiled from: KmpDaoProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/storage/DeviceAttributesDaoComponent;", "", "deviceAttributesDao", "Lcom/amazon/rabbit/nebulasdk/dao/DeviceAttributesDao;", "getDeviceAttributesDao", "()Lcom/amazon/rabbit/nebulasdk/dao/DeviceAttributesDao;", "deviceKeySetDao", "Lcom/amazon/rabbit/nebulasdk/dao/DeviceKeySetDao;", "getDeviceKeySetDao", "()Lcom/amazon/rabbit/nebulasdk/dao/DeviceKeySetDao;", "fallbackReasonDao", "Lcom/amazon/rabbit/nebulasdk/dao/FallbackReasonDao;", "getFallbackReasonDao", "()Lcom/amazon/rabbit/nebulasdk/dao/FallbackReasonDao;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/nebulasdk/dao/NebulaLoggedInScopeCallback;", "getCallback", "()Lcom/amazon/rabbit/nebulasdk/dao/NebulaLoggedInScopeCallback;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceAttributesDaoComponent {
    NebulaLoggedInScopeCallback getCallback();

    com.amazon.rabbit.nebulasdk.dao.DeviceAttributesDao getDeviceAttributesDao();

    com.amazon.rabbit.nebulasdk.dao.DeviceKeySetDao getDeviceKeySetDao();

    com.amazon.rabbit.nebulasdk.dao.FallbackReasonDao getFallbackReasonDao();
}
