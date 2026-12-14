package com.amazon.rabbit.android.itinerary.routesequencedialog;

import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteSequenceDialogStoreImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/routesequencedialog/RouteSequenceDialogStoreImpl;", "Lcom/amazon/rabbit/android/itinerary/routesequencedialog/RouteSequenceDialogStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "getDoNotShowAgainTransporterId", "", "setDoNotShowAgainTransporterId", "", "transporterId", "getDialogShownForSessionId", "setDialogShownForSessionId", "sessionId", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteSequenceDialogStoreImpl implements RouteSequenceDialogStore, RabbitPreferences {
    private static final String DIALOG_SHOWN_FOR_SESSION_ID = "DIALOG_SHOWN_FOR_SESSION_ID";
    private static final String DO_NOT_SHOW_AGAIN_TO_TRANSPORTER_ID = "DO_NOT_SHOW_AGAIN_TO_TRANSPORTER_ID";
    private static final String ROUTE_SEQUENCE_DIALOG_PREFS = "RouteSequenceDialogPrefs";
    private final SharedPreferences sharedPreferences;

    @Inject
    public RouteSequenceDialogStoreImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(ROUTE_SEQUENCE_DIALOG_PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogStore
    public String getDialogShownForSessionId() {
        return this.sharedPreferences.getString(DIALOG_SHOWN_FOR_SESSION_ID, null);
    }

    @Override // com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogStore
    public String getDoNotShowAgainTransporterId() {
        return this.sharedPreferences.getString(DO_NOT_SHOW_AGAIN_TO_TRANSPORTER_ID, null);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.DEVICE;
    }

    @Override // com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogStore
    public void setDialogShownForSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Z$$ExternalSyntheticOutline0.m(this.sharedPreferences, DIALOG_SHOWN_FOR_SESSION_ID, sessionId);
    }

    @Override // com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogStore
    public void setDoNotShowAgainTransporterId(String transporterId) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Z$$ExternalSyntheticOutline0.m(this.sharedPreferences, DO_NOT_SHOW_AGAIN_TO_TRANSPORTER_ID, transporterId);
    }
}
