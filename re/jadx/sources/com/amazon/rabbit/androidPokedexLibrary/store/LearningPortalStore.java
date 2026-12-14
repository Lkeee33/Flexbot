package com.amazon.rabbit.androidPokedexLibrary.store;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalStore.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/store/LearningPortalStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "storeArticleDisplaySpotlightShown", "", "driverSeenFeedbackSpotlightFlow", "", "getArticleDisplaySpotlightShown", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "Companion", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LearningPortalStore implements RabbitPreferences {
    private static final String PREF_SHOW_ARTICLE_DISPLAY_SPOTLIGHT_FLOW = "article_display_spotlight_shown";
    private static final String SHARED_PREF_FILE = "learning_portal_prefs";
    private final SharedPreferences sharedPreferences;

    @Inject
    public LearningPortalStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREF_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    public boolean getArticleDisplaySpotlightShown() {
        return this.sharedPreferences.getBoolean(PREF_SHOW_ARTICLE_DISPLAY_SPOTLIGHT_FLOW, false);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public void storeArticleDisplaySpotlightShown(boolean driverSeenFeedbackSpotlightFlow) {
        AppLaunchChecker$$ExternalSyntheticOutline0.m(this.sharedPreferences, PREF_SHOW_ARTICLE_DISPLAY_SPOTLIGHT_FLOW, driverSeenFeedbackSpotlightFlow);
    }
}
