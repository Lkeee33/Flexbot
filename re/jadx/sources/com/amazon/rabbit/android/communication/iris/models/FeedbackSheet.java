package com.amazon.rabbit.android.communication.iris.models;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0011\u0010\u0013B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0014B;\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0015J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jr\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;", "", "identifier", "", "type", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;", "widgets", "", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackWidget;", "accumulatedResponses", "Lcom/amazon/rabbit/android/communication/iris/models/FeedbackComponentContent;", "optional", "", "title", "bottomSheetEnabled", "secondaryButtonConfiguration", "Lcom/amazon/rabbit/android/communication/iris/models/SecondaryButtonConfiguration;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/Boolean;Lcom/amazon/rabbit/android/communication/iris/models/SecondaryButtonConfiguration;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;Ljava/util/List;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;Ljava/util/List;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;Ljava/util/List;ZLjava/lang/String;)V", "getIdentifier", "()Ljava/lang/String;", "getType", "()Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;", "getWidgets", "()Ljava/util/List;", "getAccumulatedResponses", "getOptional", "()Z", "getTitle", "getBottomSheetEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSecondaryButtonConfiguration", "()Lcom/amazon/rabbit/android/communication/iris/models/SecondaryButtonConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/android/communication/iris/models/FeedbackType;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/Boolean;Lcom/amazon/rabbit/android/communication/iris/models/SecondaryButtonConfiguration;)Lcom/amazon/rabbit/android/communication/iris/models/FeedbackSheet;", "equals", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FeedbackSheet {

    @SerializedName("accumulatedResponses")
    private final List<FeedbackComponentContent> accumulatedResponses;

    @SerializedName("bottomSheetEnabled")
    private final Boolean bottomSheetEnabled;

    @SerializedName("identifier")
    private final String identifier;

    @SerializedName("optional")
    private final boolean optional;

    @SerializedName("secondaryButtonConfiguration")
    private final SecondaryButtonConfiguration secondaryButtonConfiguration;

    @SerializedName("title")
    private final String title;

    @SerializedName("type")
    private final FeedbackType type;

    @SerializedName("widgets")
    private final List<FeedbackWidget> widgets;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackSheet(String identifier, FeedbackType type, List<FeedbackWidget> widgets) {
        this(identifier, type, widgets, null, false, null, null, null, 16, null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackSheet(String identifier, FeedbackType type, List<FeedbackWidget> widgets, String str) {
        this(identifier, type, widgets, null, false, str, null, null, 16, null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
    }

    public /* synthetic */ FeedbackSheet(String str, FeedbackType feedbackType, List list, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, feedbackType, list, (i2 & 8) != 0 ? null : str2);
    }

    public FeedbackSheet(String identifier, FeedbackType type, List<FeedbackWidget> widgets, List<FeedbackComponentContent> list, boolean z2, String str, Boolean bool, SecondaryButtonConfiguration secondaryButtonConfiguration) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        this.identifier = identifier;
        this.type = type;
        this.widgets = widgets;
        this.accumulatedResponses = list;
        this.optional = z2;
        this.title = str;
        this.bottomSheetEnabled = bool;
        this.secondaryButtonConfiguration = secondaryButtonConfiguration;
    }

    public /* synthetic */ FeedbackSheet(String str, FeedbackType feedbackType, List list, List list2, boolean z2, String str2, Boolean bool, SecondaryButtonConfiguration secondaryButtonConfiguration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, feedbackType, list, (i2 & 8) != 0 ? null : list2, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : str2, bool, secondaryButtonConfiguration);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackSheet(String identifier, FeedbackType type, List<FeedbackWidget> widgets, boolean z2, String str) {
        this(identifier, type, widgets, null, z2, str, null, null);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
    }

    public /* synthetic */ FeedbackSheet(String str, FeedbackType feedbackType, List list, boolean z2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, feedbackType, list, z2, (i2 & 16) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackSheet copy$default(FeedbackSheet feedbackSheet, String str, FeedbackType feedbackType, List list, List list2, boolean z2, String str2, Boolean bool, SecondaryButtonConfiguration secondaryButtonConfiguration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = feedbackSheet.identifier;
        }
        if ((i2 & 2) != 0) {
            feedbackType = feedbackSheet.type;
        }
        if ((i2 & 4) != 0) {
            list = feedbackSheet.widgets;
        }
        if ((i2 & 8) != 0) {
            list2 = feedbackSheet.accumulatedResponses;
        }
        if ((i2 & 16) != 0) {
            z2 = feedbackSheet.optional;
        }
        if ((i2 & 32) != 0) {
            str2 = feedbackSheet.title;
        }
        if ((i2 & 64) != 0) {
            bool = feedbackSheet.bottomSheetEnabled;
        }
        if ((i2 & 128) != 0) {
            secondaryButtonConfiguration = feedbackSheet.secondaryButtonConfiguration;
        }
        Boolean bool2 = bool;
        SecondaryButtonConfiguration secondaryButtonConfiguration2 = secondaryButtonConfiguration;
        boolean z3 = z2;
        String str3 = str2;
        return feedbackSheet.copy(str, feedbackType, list, list2, z3, str3, bool2, secondaryButtonConfiguration2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeedbackType getType() {
        return this.type;
    }

    public final List<FeedbackWidget> component3() {
        return this.widgets;
    }

    public final List<FeedbackComponentContent> component4() {
        return this.accumulatedResponses;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOptional() {
        return this.optional;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getBottomSheetEnabled() {
        return this.bottomSheetEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SecondaryButtonConfiguration getSecondaryButtonConfiguration() {
        return this.secondaryButtonConfiguration;
    }

    public final FeedbackSheet copy(String identifier, FeedbackType type, List<FeedbackWidget> widgets, List<FeedbackComponentContent> accumulatedResponses, boolean optional, String title, Boolean bottomSheetEnabled, SecondaryButtonConfiguration secondaryButtonConfiguration) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        return new FeedbackSheet(identifier, type, widgets, accumulatedResponses, optional, title, bottomSheetEnabled, secondaryButtonConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackSheet)) {
            return false;
        }
        FeedbackSheet feedbackSheet = (FeedbackSheet) other;
        return Intrinsics.areEqual(this.identifier, feedbackSheet.identifier) && this.type == feedbackSheet.type && Intrinsics.areEqual(this.widgets, feedbackSheet.widgets) && Intrinsics.areEqual(this.accumulatedResponses, feedbackSheet.accumulatedResponses) && this.optional == feedbackSheet.optional && Intrinsics.areEqual(this.title, feedbackSheet.title) && Intrinsics.areEqual(this.bottomSheetEnabled, feedbackSheet.bottomSheetEnabled) && Intrinsics.areEqual(this.secondaryButtonConfiguration, feedbackSheet.secondaryButtonConfiguration);
    }

    public final List<FeedbackComponentContent> getAccumulatedResponses() {
        return this.accumulatedResponses;
    }

    public final Boolean getBottomSheetEnabled() {
        return this.bottomSheetEnabled;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getOptional() {
        return this.optional;
    }

    public final SecondaryButtonConfiguration getSecondaryButtonConfiguration() {
        return this.secondaryButtonConfiguration;
    }

    public final String getTitle() {
        return this.title;
    }

    public final FeedbackType getType() {
        return this.type;
    }

    public final List<FeedbackWidget> getWidgets() {
        return this.widgets;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m((this.type.hashCode() + (this.identifier.hashCode() * 31)) * 31, 31, this.widgets);
        List<FeedbackComponentContent> list = this.accumulatedResponses;
        int iM2 = J$$ExternalSyntheticOutline0.m((iM + (list == null ? 0 : list.hashCode())) * 31, 31, this.optional);
        String str = this.title;
        int iHashCode = (iM2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.bottomSheetEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        SecondaryButtonConfiguration secondaryButtonConfiguration = this.secondaryButtonConfiguration;
        return iHashCode2 + (secondaryButtonConfiguration != null ? secondaryButtonConfiguration.hashCode() : 0);
    }

    public String toString() {
        String str = this.identifier;
        FeedbackType feedbackType = this.type;
        List<FeedbackWidget> list = this.widgets;
        List<FeedbackComponentContent> list2 = this.accumulatedResponses;
        boolean z2 = this.optional;
        String str2 = this.title;
        Boolean bool = this.bottomSheetEnabled;
        SecondaryButtonConfiguration secondaryButtonConfiguration = this.secondaryButtonConfiguration;
        StringBuilder sb = new StringBuilder("FeedbackSheet(identifier=");
        sb.append(str);
        sb.append(", type=");
        sb.append(feedbackType);
        sb.append(", widgets=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list, ", accumulatedResponses=", list2, ", optional=");
        CanvasKt$$ExternalSyntheticOutline0.m(", title=", str2, ", bottomSheetEnabled=", sb, z2);
        sb.append(bool);
        sb.append(", secondaryButtonConfiguration=");
        sb.append(secondaryButtonConfiguration);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
