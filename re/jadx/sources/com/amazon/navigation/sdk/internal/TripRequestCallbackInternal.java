package com.amazon.navigation.sdk.internal;

import com.amazon.nav.triprequest.TripRequestCallback;
import com.amazon.nav.triprequest.TripRequestException;
import com.amazon.nav.triprequest.TripRequestMetadata;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripRequestCallbackInternal.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/navigation/sdk/internal/TripRequestCallbackInternal;", "", "requestMetadata", "Lcom/amazon/nav/triprequest/TripRequestMetadata;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/nav/triprequest/TripRequestCallback;", "<init>", "(Lcom/amazon/nav/triprequest/TripRequestMetadata;Lcom/amazon/nav/triprequest/TripRequestCallback;)V", "getRequestMetadata", "()Lcom/amazon/nav/triprequest/TripRequestMetadata;", "getCallback", "()Lcom/amazon/nav/triprequest/TripRequestCallback;", "onFailure", "", "ex", "Lcom/amazon/nav/triprequest/TripRequestException;", "onComplete", "onCancel", "NavigationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripRequestCallbackInternal {
    private final TripRequestCallback callback;
    private final TripRequestMetadata requestMetadata;

    public TripRequestCallbackInternal(TripRequestMetadata requestMetadata, TripRequestCallback callback) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.requestMetadata = requestMetadata;
        this.callback = callback;
    }

    public final TripRequestCallback getCallback() {
        return this.callback;
    }

    public final TripRequestMetadata getRequestMetadata() {
        return this.requestMetadata;
    }

    public final void onCancel() {
        this.callback.onCancel(this.requestMetadata);
    }

    public final void onComplete() {
        this.callback.onComplete(this.requestMetadata);
    }

    public final void onFailure(TripRequestException ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.callback.onFailure(this.requestMetadata, ex);
    }
}
