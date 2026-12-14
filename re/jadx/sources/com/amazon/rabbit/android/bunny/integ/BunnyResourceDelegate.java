package com.amazon.rabbit.android.bunny.integ;

import androidx.annotation.DrawableRes;
import com.amazon.rabbit.android.bunny.R;
import com.amazon.rabbit.android.bunny.data.ResourceDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: BunnyResourceDelegate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0017J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/bunny/integ/BunnyResourceDelegate;", "Lcom/amazon/rabbit/android/bunny/data/ResourceDelegate;", "<init>", "()V", "getNotificationSmallIcon", "", "getNotificationDisconnectIcon", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BunnyResourceDelegate implements ResourceDelegate {
    @Override // com.amazon.rabbit.android.bunny.data.ResourceDelegate
    public int getNotificationDisconnectIcon() {
        return R.drawable.close;
    }

    @Override // com.amazon.rabbit.android.bunny.data.ResourceDelegate
    @DrawableRes
    public int getNotificationSmallIcon() {
        return R.drawable.bluetooth_icon_orange;
    }
}
