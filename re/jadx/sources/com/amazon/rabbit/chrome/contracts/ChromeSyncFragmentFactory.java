package com.amazon.rabbit.chrome.contracts;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChromeSyncFragmentFactory.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chrome/contracts/ChromeSyncFragmentFactory;", "", "create", "Landroidx/fragment/app/Fragment;", "syncOperation", "", "retryOnFail", "", "fragmentTag", "", "getFragmentTag", "()Ljava/lang/String;", "containerViewId", "getContainerViewId", "()I", "RabbitAndroidChrome-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ChromeSyncFragmentFactory {
    Fragment create(int syncOperation, boolean retryOnFail);

    int getContainerViewId();

    String getFragmentTag();
}
