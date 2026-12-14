package com.amazon.rabbitjj.jackjack.rabbit;

import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ComponentConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ComponentConfig;", "", "<init>", "()V", ViewProps.VISIBLE, "", "getVisible", "()Z", "componentId", "", "getComponentId", "()Ljava/lang/String;", "Lcom/amazon/rabbitjj/jackjack/rabbit/AlertConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/HeaderConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/IllustrationConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/QRCodeConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/StatusConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/TrainingNoticeConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/TroubleshootingConfig;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ComponentConfig {
    public static final int $stable = 0;

    private ComponentConfig() {
    }

    public /* synthetic */ ComponentConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getComponentId();

    public abstract boolean getVisible();
}
