package com.amazon.rabbit.android.presentation.toolbarlayout;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.platform.presentation.PlatformHelpClient;
import com.amazon.rabbit.platform.presentation.PlatformHelpListenerAction;
import com.amazon.rabbit.platform.presentation.PlatformHelpOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformToolbarLayoutRouter.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J3\u0010\u0019\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001b\u0010\u0003R$\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R$\u00101\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/presentation/toolbarlayout/PlatformClientDelegate;", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpClient;", "<init>", "()V", "helpClient", "Lkotlin/Function1;", "", "", "bindCallback", "initHelpClient$RabbitAndroidCommon_release", "(Lcom/amazon/rabbit/platform/presentation/PlatformHelpClient;Lkotlin/jvm/functions/Function1;)V", "initHelpClient", "Landroid/content/Context;", "helpContext", "()Landroid/content/Context;", "hasHelpItems", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction;", "listener", "bindToPlatform", "(ZLkotlin/jvm/functions/Function1;)V", "unbindFromPlatform", "", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpOption;", "helpOptions", "", "showHelpDialog", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "disconnectClient$RabbitAndroidCommon_release", "disconnectClient", "platformHelpClient", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpClient;", "getPlatformHelpClient", "()Lcom/amazon/rabbit/platform/presentation/PlatformHelpClient;", "setPlatformHelpClient", "(Lcom/amazon/rabbit/platform/presentation/PlatformHelpClient;)V", "onBindCallback", "Lkotlin/jvm/functions/Function1;", "getOnBindCallback", "()Lkotlin/jvm/functions/Function1;", "setOnBindCallback", "(Lkotlin/jvm/functions/Function1;)V", "platformListener", "getPlatformListener", "setPlatformListener", "value", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlatformClientDelegate implements PlatformHelpClient {
    public static final int $stable = 8;
    private Function1<? super Boolean, Unit> onBindCallback;
    private PlatformHelpClient platformHelpClient;
    private Function1<? super PlatformHelpListenerAction, Boolean> platformListener;

    @Override // com.amazon.rabbit.platform.presentation.PlatformHelpClient
    public void bindToPlatform(boolean hasHelpItems, Function1<? super PlatformHelpListenerAction, Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.platformListener = listener;
        Function1<? super Boolean, Unit> function1 = this.onBindCallback;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(hasHelpItems));
        }
        PlatformHelpClient platformHelpClient = this.platformHelpClient;
        if (platformHelpClient != null) {
            platformHelpClient.bindToPlatform(hasHelpItems, listener);
        }
    }

    public final void disconnectClient$RabbitAndroidCommon_release() {
        Function1<? super PlatformHelpListenerAction, Boolean> function1 = this.platformListener;
        if (function1 != null) {
            function1.invoke(PlatformHelpListenerAction.Disconnected.INSTANCE);
        }
    }

    public final Function1<Boolean, Unit> getOnBindCallback() {
        return this.onBindCallback;
    }

    public final PlatformHelpClient getPlatformHelpClient() {
        return this.platformHelpClient;
    }

    public final Function1<PlatformHelpListenerAction, Boolean> getPlatformListener() {
        return this.platformListener;
    }

    @Override // com.amazon.rabbit.platform.presentation.PlatformHelpClient
    public String getTitle() {
        String title;
        PlatformHelpClient platformHelpClient = this.platformHelpClient;
        return (platformHelpClient == null || (title = platformHelpClient.getTitle()) == null) ? "" : title;
    }

    @Override // com.amazon.rabbit.platform.presentation.PlatformHelpClient
    public Context helpContext() {
        PlatformHelpClient platformHelpClient = this.platformHelpClient;
        if (platformHelpClient != null) {
            return platformHelpClient.helpContext();
        }
        return null;
    }

    public final void initHelpClient$RabbitAndroidCommon_release(PlatformHelpClient helpClient, Function1<? super Boolean, Unit> bindCallback) {
        Intrinsics.checkNotNullParameter(bindCallback, "bindCallback");
        this.platformHelpClient = helpClient;
        this.onBindCallback = bindCallback;
    }

    public final void setOnBindCallback(Function1<? super Boolean, Unit> function1) {
        this.onBindCallback = function1;
    }

    public final void setPlatformHelpClient(PlatformHelpClient platformHelpClient) {
        this.platformHelpClient = platformHelpClient;
    }

    public final void setPlatformListener(Function1<? super PlatformHelpListenerAction, Boolean> function1) {
        this.platformListener = function1;
    }

    @Override // com.amazon.rabbit.platform.presentation.PlatformHelpClient
    public void setTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        PlatformHelpClient platformHelpClient = this.platformHelpClient;
        if (platformHelpClient != null) {
            platformHelpClient.setTitle(value);
        }
    }

    @Override // com.amazon.rabbit.platform.presentation.PlatformHelpClient
    public void showHelpDialog(List<PlatformHelpOption> helpOptions, Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(helpOptions, "helpOptions");
        PlatformHelpClient platformHelpClient = this.platformHelpClient;
        if (platformHelpClient != null) {
            platformHelpClient.showHelpDialog(helpOptions, listener);
        }
    }

    @Override // com.amazon.rabbit.platform.presentation.PlatformHelpClient
    public void unbindFromPlatform() {
        PlatformHelpClient platformHelpClient = this.platformHelpClient;
        if (platformHelpClient != null) {
            platformHelpClient.unbindFromPlatform();
        }
    }
}
