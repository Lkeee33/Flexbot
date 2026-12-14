package com.amazon.rabbit.platform.presentation;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformHelpExtension.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/presentation/PlatformHelpOptionExtension;", "", "bindHelpOptions", "", "Lcom/amazon/rabbit/platform/presentation/PlatformHelpOption;", "onHelpOptionClicked", "", "tag", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlatformHelpOptionExtension {
    List<PlatformHelpOption> bindHelpOptions();

    void onHelpOptionClicked(String tag);
}
