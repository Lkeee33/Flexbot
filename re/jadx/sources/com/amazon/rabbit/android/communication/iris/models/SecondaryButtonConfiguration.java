package com.amazon.rabbit.android.communication.iris.models;

import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/SecondaryButtonConfiguration;", "", "title", "", "buttonType", "Lcom/amazon/meridian/button/MeridianButton$Type;", "<init>", "(Ljava/lang/String;Lcom/amazon/meridian/button/MeridianButton$Type;)V", "getTitle", "()Ljava/lang/String;", "getButtonType", "()Lcom/amazon/meridian/button/MeridianButton$Type;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecondaryButtonConfiguration {
    private final MeridianButton.Type buttonType;
    private final String title;

    public SecondaryButtonConfiguration(String title, MeridianButton.Type type) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.buttonType = type;
    }

    public /* synthetic */ SecondaryButtonConfiguration(String str, MeridianButton.Type type, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? MeridianButton.Type.SECONDARY : type);
    }

    public static /* synthetic */ SecondaryButtonConfiguration copy$default(SecondaryButtonConfiguration secondaryButtonConfiguration, String str, MeridianButton.Type type, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = secondaryButtonConfiguration.title;
        }
        if ((i2 & 2) != 0) {
            type = secondaryButtonConfiguration.buttonType;
        }
        return secondaryButtonConfiguration.copy(str, type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MeridianButton.Type getButtonType() {
        return this.buttonType;
    }

    public final SecondaryButtonConfiguration copy(String title, MeridianButton.Type buttonType) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new SecondaryButtonConfiguration(title, buttonType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecondaryButtonConfiguration)) {
            return false;
        }
        SecondaryButtonConfiguration secondaryButtonConfiguration = (SecondaryButtonConfiguration) other;
        return Intrinsics.areEqual(this.title, secondaryButtonConfiguration.title) && this.buttonType == secondaryButtonConfiguration.buttonType;
    }

    public final MeridianButton.Type getButtonType() {
        return this.buttonType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        MeridianButton.Type type = this.buttonType;
        return iHashCode + (type == null ? 0 : type.hashCode());
    }

    public String toString() {
        return "SecondaryButtonConfiguration(title=" + this.title + ", buttonType=" + this.buttonType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
