package com.amazon.rabbit.android.shared.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: OptionsMenuLifecycleListener.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/OptionsMenuLifecycleListener;", "", "inflateMenu", "", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "prepareMenu", "onMenuOptionSelected", "", "item", "Landroid/view/MenuItem;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OptionsMenuLifecycleListener {
    /* JADX INFO: renamed from: inflateMenu */
    void mo18707inflateMenu(Menu menu, MenuInflater inflater);

    boolean onMenuOptionSelected(MenuItem item);

    /* JADX INFO: renamed from: prepareMenu */
    void mo18708prepareMenu(Menu menu);
}
