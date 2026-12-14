package com.amazon.rabbit.chrome;

import android.app.Activity;
import com.amazon.rabbit.android.shared.view.Toolbar;
import kotlin.Metadata;

/* JADX INFO: compiled from: HelpOptionProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chrome/HelpOptionProvider;", "", "tag", "", "getTag", "()Ljava/lang/String;", "createHelpOption", "Lcom/amazon/rabbit/android/shared/view/Toolbar$HelpOption;", "onSelected", "", "activity", "Landroid/app/Activity;", "RabbitAndroidChrome-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HelpOptionProvider {
    Toolbar.HelpOption createHelpOption();

    String getTag();

    boolean onSelected(Activity activity);
}
