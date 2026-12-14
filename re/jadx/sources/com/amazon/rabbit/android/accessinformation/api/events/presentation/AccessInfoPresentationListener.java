package com.amazon.rabbit.android.accessinformation.api.events.presentation;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AccessInfoPresentationListener.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/events/presentation/AccessInfoPresentationListener;", "", "setOnAccessInfoAppearedCallback", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lkotlin/Function0;", "clearCallback", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessInfoPresentationListener {
    void clearCallback(Function0<Unit> callback);

    void setOnAccessInfoAppearedCallback(Function0<Unit> callback);
}
