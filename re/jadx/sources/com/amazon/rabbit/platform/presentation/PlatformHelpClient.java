package com.amazon.rabbit.platform.presentation;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PlatformHelpExtension.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0013\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H&¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/presentation/PlatformHelpClient;", "", "Landroid/content/Context;", "helpContext", "()Landroid/content/Context;", "", "hasHelpItems", "Lkotlin/Function1;", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpListenerAction;", "listener", "", "bindToPlatform", "(ZLkotlin/jvm/functions/Function1;)V", "unbindFromPlatform", "()V", "", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpOption;", "helpOptions", "", "showHelpDialog", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlatformHelpClient {
    void bindToPlatform(boolean hasHelpItems, Function1<? super PlatformHelpListenerAction, Boolean> listener);

    String getTitle();

    Context helpContext();

    void setTitle(String str);

    void showHelpDialog(List<PlatformHelpOption> helpOptions, Function1<? super String, Unit> listener);

    void unbindFromPlatform();
}
