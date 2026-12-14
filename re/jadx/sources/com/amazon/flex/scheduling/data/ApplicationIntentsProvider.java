package com.amazon.flex.scheduling.data;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationIntentsProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\tH&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\tH&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/ApplicationIntentsProvider;", "", "logOutIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "getSubstitutionFaqIntent", "helpFaqIntent", "deepLinkSection", "", "emailSupportIntent", "offersActivityIntent", "startedFrom", "activityHubIntent", "offerFiltersActivityIntent", "homeIntent", "startLocationService", "", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ApplicationIntentsProvider {

    /* JADX INFO: compiled from: ApplicationIntentsProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Intent homeIntent(ApplicationIntentsProvider applicationIntentsProvider, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ApplicationIntentsProvider.super.homeIntent(context);
        }

        @Deprecated
        public static Intent offerFiltersActivityIntent(ApplicationIntentsProvider applicationIntentsProvider, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ApplicationIntentsProvider.super.offerFiltersActivityIntent(context);
        }

        @Deprecated
        public static void startLocationService(ApplicationIntentsProvider applicationIntentsProvider) {
            ApplicationIntentsProvider.super.startLocationService();
        }
    }

    Intent activityHubIntent(Context context, String startedFrom);

    Intent emailSupportIntent(Context context);

    Intent getSubstitutionFaqIntent(Context context);

    Intent helpFaqIntent(Context context, String deepLinkSection);

    default Intent homeIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        throw new IllegalStateException("Intent not implemented");
    }

    Intent logOutIntent(Context context);

    default Intent offerFiltersActivityIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        throw new IllegalStateException("Intent not implemented");
    }

    Intent offersActivityIntent(Context context, String startedFrom);

    default void startLocationService() {
    }
}
