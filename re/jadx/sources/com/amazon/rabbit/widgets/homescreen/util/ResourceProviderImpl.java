package com.amazon.rabbit.widgets.homescreen.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.accounts.MultipleAccountsCommunication;
import com.amazon.rabbit.androidPokedexLibrary.deeplink.LearningPortalDeepLinkPaths;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.widgets.homescreen.presenters.widgets.EmergencyHelpWidgetPresenter;
import com.amazon.rabbit.widgets.widgets.impl.R;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconResourceProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/util/ResourceProviderImpl;", "Lcom/amazon/rabbit/widgets/homescreen/util/IconResourceProvider;", "<init>", "()V", "getResourceIdentifier", "", ExtendedNewsfeedRow.RESOURCE_NAME, "", MultipleAccountsCommunication.DoesAccountHaveMappingAction.KEY_ACCOUNT_MAPPING, "", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResourceProviderImpl implements IconResourceProvider {
    public static final int $stable = 8;
    private final Map<String, Integer> mapping = MapsKt__MapsKt.mapOf(TuplesKt.to(LearningPortalDeepLinkPaths.HOME, Integer.valueOf(R.drawable.home)), TuplesKt.to("star", Integer.valueOf(R.drawable.star)), TuplesKt.to("schedule", Integer.valueOf(R.drawable.schedule)), TuplesKt.to("support", Integer.valueOf(R.drawable.support)), TuplesKt.to(EmergencyHelpWidgetPresenter.TITLE_KEY, Integer.valueOf(R.drawable.emergency_help)));

    @Override // com.amazon.rabbit.widgets.homescreen.util.IconResourceProvider
    public int getResourceIdentifier(String resourceName) {
        Intrinsics.checkNotNullParameter(resourceName, "resourceName");
        Integer num = this.mapping.get(resourceName);
        return num != null ? num.intValue() : R.drawable.home;
    }
}
