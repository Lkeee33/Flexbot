package com.amazon.rabbit.android.presentation.indigo;

import kotlin.Metadata;

/* JADX INFO: compiled from: IndigoTabHost.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/indigo/IndigoTabHost;", "", "isIndigoHomeActive", "", "()Z", "switchToTab", "tab", "Lcom/amazon/rabbit/android/presentation/indigo/IndigoTab;", "onIndigoTabSelected", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IndigoTabHost {
    boolean isIndigoHomeActive();

    void onIndigoTabSelected(IndigoTab tab);

    boolean switchToTab(IndigoTab tab);
}
