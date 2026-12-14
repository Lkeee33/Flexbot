package com.amazon.rabbit.communication.homescreen.deeplink;

import android.content.Context;
import android.content.Intent;
import com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder;
import com.amazon.rabbit.communication.homescreen.HomeScreenTab;
import com.amazon.rabbit.communication.homescreen.HomescreenTags;
import com.amazon.rabbit.communication.homescreen.presentation.HomescreenActivityClassProvider;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersInputBuilder.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/deeplink/OffersInputBuilder;", "Lcom/amazon/rabbit/android/deeplink/input/ActivityInputBuilder;", "activityClassProvider", "Lcom/amazon/rabbit/communication/homescreen/presentation/HomescreenActivityClassProvider;", "<init>", "(Lcom/amazon/rabbit/communication/homescreen/presentation/HomescreenActivityClassProvider;)V", "getInput", "Landroid/content/Intent;", "params", "", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "context", "Landroid/content/Context;", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OffersInputBuilder implements ActivityInputBuilder {
    private final HomescreenActivityClassProvider activityClassProvider;

    public OffersInputBuilder(HomescreenActivityClassProvider activityClassProvider) {
        Intrinsics.checkNotNullParameter(activityClassProvider, "activityClassProvider");
        this.activityClassProvider = activityClassProvider;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public /* bridge */ Intent getInput(Map<String, String> map) {
        return (Intent) super.getInput(map);
    }

    @Override // com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
    public /* bridge */ Intent getInput(Map<String, String> map, Context context) {
        return super.getInput(map, context);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public Intent getInput(Map<String, String> params, String path) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        throw new UnsupportedOperationException();
    }

    @Override // com.amazon.rabbit.android.deeplink.input.ActivityInputBuilder
    public Intent getInput(Map<String, String> params, String path, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, this.activityClassProvider.getActivityClass());
        intent.putExtra(HomescreenTags.SELECTED_TAB, HomeScreenTab.SCHEDULE.ordinal());
        return intent;
    }

    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public /* bridge */ /* synthetic */ Intent getInput(Map map) {
        return getInput((Map<String, String>) map);
    }

    @Override // com.amazon.rabbit.android.deeplink.input.DeepLinkInputBuilder
    public /* bridge */ /* synthetic */ Intent getInput(Map map, String str) {
        return getInput((Map<String, String>) map, str);
    }
}
