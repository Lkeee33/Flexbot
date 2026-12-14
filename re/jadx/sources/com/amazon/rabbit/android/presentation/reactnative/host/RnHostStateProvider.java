package com.amazon.rabbit.android.presentation.reactnative.host;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.facebook.react.ReactHost;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RnHostStateProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostStateProvider;", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "reactHost", "Lcom/facebook/react/ReactHost;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RnHostStateProvider {
    StateFlow<RnHostState> getState();

    ReactHost reactHost(Application application);
}
