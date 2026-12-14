package com.amazon.rabbitjj.jackjack.rabbit;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComponentConfig.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002%&B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig;", "Lcom/amazon/rabbitjj/jackjack/rabbit/ComponentConfig;", "componentId", "", ViewProps.VISIBLE, "", "text", "enabled", "buttonType", "Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonType;", "action", "Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonAction;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ZLcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonType;Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonAction;)V", "getComponentId", "()Ljava/lang/String;", "getVisible", "()Z", "getText", "getEnabled", "getButtonType", "()Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonType;", "getAction", "()Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonAction;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "ButtonType", "ButtonAction", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ButtonConfig extends ComponentConfig {
    public static final int $stable = 0;
    private final ButtonAction action;
    private final ButtonType buttonType;
    private final String componentId;
    private final boolean enabled;
    private final String text;
    private final boolean visible;

    /* JADX INFO: compiled from: ComponentConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonAction;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "START_PAIRING", "RESET_CONNECTION", "UNPAIR", "GO_TO_SETTINGS", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ButtonAction {
        NONE,
        START_PAIRING,
        RESET_CONNECTION,
        UNPAIR,
        GO_TO_SETTINGS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ButtonAction> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ComponentConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbitjj/jackjack/rabbit/ButtonConfig$ButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "SECONDARY", "LOADER", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ButtonType {
        PRIMARY,
        SECONDARY,
        LOADER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ButtonType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonConfig(String componentId, boolean z2, String text, boolean z3, ButtonType buttonType, ButtonAction action) {
        super(null);
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(action, "action");
        this.componentId = componentId;
        this.visible = z2;
        this.text = text;
        this.enabled = z3;
        this.buttonType = buttonType;
        this.action = action;
    }

    public /* synthetic */ ButtonConfig(String str, boolean z2, String str2, boolean z3, ButtonType buttonType, ButtonAction buttonAction, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? true : z2, str2, (i2 & 8) != 0 ? true : z3, (i2 & 16) != 0 ? ButtonType.PRIMARY : buttonType, (i2 & 32) != 0 ? ButtonAction.NONE : buttonAction);
    }

    public static /* synthetic */ ButtonConfig copy$default(ButtonConfig buttonConfig, String str, boolean z2, String str2, boolean z3, ButtonType buttonType, ButtonAction buttonAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = buttonConfig.componentId;
        }
        if ((i2 & 2) != 0) {
            z2 = buttonConfig.visible;
        }
        if ((i2 & 4) != 0) {
            str2 = buttonConfig.text;
        }
        if ((i2 & 8) != 0) {
            z3 = buttonConfig.enabled;
        }
        if ((i2 & 16) != 0) {
            buttonType = buttonConfig.buttonType;
        }
        if ((i2 & 32) != 0) {
            buttonAction = buttonConfig.action;
        }
        ButtonType buttonType2 = buttonType;
        ButtonAction buttonAction2 = buttonAction;
        return buttonConfig.copy(str, z2, str2, z3, buttonType2, buttonAction2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ButtonAction getAction() {
        return this.action;
    }

    public final ButtonConfig copy(String componentId, boolean visible, String text, boolean enabled, ButtonType buttonType, ButtonAction action) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(action, "action");
        return new ButtonConfig(componentId, visible, text, enabled, buttonType, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonConfig)) {
            return false;
        }
        ButtonConfig buttonConfig = (ButtonConfig) other;
        return Intrinsics.areEqual(this.componentId, buttonConfig.componentId) && this.visible == buttonConfig.visible && Intrinsics.areEqual(this.text, buttonConfig.text) && this.enabled == buttonConfig.enabled && this.buttonType == buttonConfig.buttonType && this.action == buttonConfig.action;
    }

    public final ButtonAction getAction() {
        return this.action;
    }

    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    @Override // com.amazon.rabbitjj.jackjack.rabbit.ComponentConfig
    public String getComponentId() {
        return this.componentId;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.amazon.rabbitjj.jackjack.rabbit.ComponentConfig
    public boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        return this.action.hashCode() + ((this.buttonType.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.componentId.hashCode() * 31, 31, this.visible), 31, this.text), 31, this.enabled)) * 31);
    }

    public String toString() {
        String str = this.componentId;
        boolean z2 = this.visible;
        String str2 = this.text;
        boolean z3 = this.enabled;
        ButtonType buttonType = this.buttonType;
        ButtonAction buttonAction = this.action;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("ButtonConfig(componentId=", str, ", visible=", ", text=", z2);
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str2, ", enabled=", ", buttonType=", sbM, z3);
        sbM.append(buttonType);
        sbM.append(", action=");
        sbM.append(buttonAction);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
