package com.amazon.rabbit.business.nfcscan;

import com.amazon.meridian.alert.MeridianAlert;
import kotlin.Metadata;

/* JADX INFO: compiled from: NFCScanAlertData.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/NFCScanAlertData;", "", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "type", "Lcom/amazon/meridian/alert/MeridianAlert$Type;", "getType", "()Lcom/amazon/meridian/alert/MeridianAlert$Type;", "primaryButtonTitle", "getPrimaryButtonTitle", "shouldShowPrimaryActionButton", "", "getShouldShowPrimaryActionButton", "()Z", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NFCScanAlertData {
    String getMessage();

    String getPrimaryButtonTitle();

    boolean getShouldShowPrimaryActionButton();

    String getTitle();

    MeridianAlert.Type getType();
}
