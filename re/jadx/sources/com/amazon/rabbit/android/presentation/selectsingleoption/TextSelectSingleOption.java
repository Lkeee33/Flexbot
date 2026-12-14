package com.amazon.rabbit.android.presentation.selectsingleoption;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import androidx.core.util.Pair;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.widget.RadioListSubtextType;
import com.amazon.rabbit.android.presentation.widget.TextRadioListItem;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSingleOptionContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010 \u001a\u00020!H\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003Jw\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007HÆ\u0001J\u0014\u0010-\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u0003HÖ\u0083\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/TextSelectSingleOption;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "option", "", "title", "", "isVisible", "", "pauseOnSelection", "subtitle", "showDrawable", "selectionMessage", "showOnSelectionSet", "", "Lcom/amazon/rabbit/android/presentation/widget/RadioListSubtextType;", "showContactCustomerDialog", "shouldShowAccessCodeDialog", "<init>", "(Ljava/lang/Object;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/util/Set;ZZ)V", "getOption", "()Ljava/lang/Object;", "getTitle", "()Ljava/lang/String;", "()Z", "getPauseOnSelection", "getSubtitle", "getShowDrawable", "getSelectionMessage", "getShowOnSelectionSet", "()Ljava/util/Set;", "getShowContactCustomerDialog", "getShouldShowAccessCodeDialog", "toRadioListItem", "Lcom/amazon/rabbit/android/presentation/widget/TextRadioListItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextSelectSingleOption implements SelectSingleOption {
    public static final int $stable = 8;
    private final boolean isVisible;
    private final Object option;
    private final boolean pauseOnSelection;
    private final String selectionMessage;
    private final boolean shouldShowAccessCodeDialog;
    private final boolean showContactCustomerDialog;
    private final boolean showDrawable;
    private final Set<RadioListSubtextType> showOnSelectionSet;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public TextSelectSingleOption(Object option, String title, boolean z2, boolean z3, String str, boolean z4, String str2, Set<? extends RadioListSubtextType> showOnSelectionSet, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(showOnSelectionSet, "showOnSelectionSet");
        this.option = option;
        this.title = title;
        this.isVisible = z2;
        this.pauseOnSelection = z3;
        this.subtitle = str;
        this.showDrawable = z4;
        this.selectionMessage = str2;
        this.showOnSelectionSet = showOnSelectionSet;
        this.showContactCustomerDialog = z5;
        this.shouldShowAccessCodeDialog = z6;
    }

    public /* synthetic */ TextSelectSingleOption(Object obj, String str, boolean z2, boolean z3, String str2, boolean z4, String str3, Set set, boolean z5, boolean z6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? SetsKt__SetsKt.emptySet() : set, (i2 & 256) != 0 ? false : z5, (i2 & 512) != 0 ? false : z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextSelectSingleOption copy$default(TextSelectSingleOption textSelectSingleOption, Object obj, String str, boolean z2, boolean z3, String str2, boolean z4, String str3, Set set, boolean z5, boolean z6, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = textSelectSingleOption.option;
        }
        if ((i2 & 2) != 0) {
            str = textSelectSingleOption.title;
        }
        if ((i2 & 4) != 0) {
            z2 = textSelectSingleOption.isVisible;
        }
        if ((i2 & 8) != 0) {
            z3 = textSelectSingleOption.pauseOnSelection;
        }
        if ((i2 & 16) != 0) {
            str2 = textSelectSingleOption.subtitle;
        }
        if ((i2 & 32) != 0) {
            z4 = textSelectSingleOption.showDrawable;
        }
        if ((i2 & 64) != 0) {
            str3 = textSelectSingleOption.selectionMessage;
        }
        if ((i2 & 128) != 0) {
            set = textSelectSingleOption.showOnSelectionSet;
        }
        if ((i2 & 256) != 0) {
            z5 = textSelectSingleOption.showContactCustomerDialog;
        }
        if ((i2 & 512) != 0) {
            z6 = textSelectSingleOption.shouldShowAccessCodeDialog;
        }
        boolean z7 = z5;
        boolean z8 = z6;
        String str4 = str3;
        Set set2 = set;
        String str5 = str2;
        boolean z9 = z4;
        return textSelectSingleOption.copy(obj, str, z2, z3, str5, z9, str4, set2, z7, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getOption() {
        return this.option;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShouldShowAccessCodeDialog() {
        return this.shouldShowAccessCodeDialog;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPauseOnSelection() {
        return this.pauseOnSelection;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShowDrawable() {
        return this.showDrawable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSelectionMessage() {
        return this.selectionMessage;
    }

    public final Set<RadioListSubtextType> component8() {
        return this.showOnSelectionSet;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShowContactCustomerDialog() {
        return this.showContactCustomerDialog;
    }

    public final TextSelectSingleOption copy(Object option, String title, boolean isVisible, boolean pauseOnSelection, String subtitle, boolean showDrawable, String selectionMessage, Set<? extends RadioListSubtextType> showOnSelectionSet, boolean showContactCustomerDialog, boolean shouldShowAccessCodeDialog) {
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(showOnSelectionSet, "showOnSelectionSet");
        return new TextSelectSingleOption(option, title, isVisible, pauseOnSelection, subtitle, showDrawable, selectionMessage, showOnSelectionSet, showContactCustomerDialog, shouldShowAccessCodeDialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextSelectSingleOption)) {
            return false;
        }
        TextSelectSingleOption textSelectSingleOption = (TextSelectSingleOption) other;
        return Intrinsics.areEqual(this.option, textSelectSingleOption.option) && Intrinsics.areEqual(this.title, textSelectSingleOption.title) && this.isVisible == textSelectSingleOption.isVisible && this.pauseOnSelection == textSelectSingleOption.pauseOnSelection && Intrinsics.areEqual(this.subtitle, textSelectSingleOption.subtitle) && this.showDrawable == textSelectSingleOption.showDrawable && Intrinsics.areEqual(this.selectionMessage, textSelectSingleOption.selectionMessage) && Intrinsics.areEqual(this.showOnSelectionSet, textSelectSingleOption.showOnSelectionSet) && this.showContactCustomerDialog == textSelectSingleOption.showContactCustomerDialog && this.shouldShowAccessCodeDialog == textSelectSingleOption.shouldShowAccessCodeDialog;
    }

    @Override // com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption
    public Object getOption() {
        return this.option;
    }

    @Override // com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption
    public boolean getPauseOnSelection() {
        return this.pauseOnSelection;
    }

    public final String getSelectionMessage() {
        return this.selectionMessage;
    }

    public final boolean getShouldShowAccessCodeDialog() {
        return this.shouldShowAccessCodeDialog;
    }

    public final boolean getShowContactCustomerDialog() {
        return this.showContactCustomerDialog;
    }

    public final boolean getShowDrawable() {
        return this.showDrawable;
    }

    public final Set<RadioListSubtextType> getShowOnSelectionSet() {
        return this.showOnSelectionSet;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    @Override // com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.option.hashCode() * 31, 31, this.title), 31, this.isVisible), 31, this.pauseOnSelection);
        String str = this.subtitle;
        int iM2 = J$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.showDrawable);
        String str2 = this.selectionMessage;
        return Boolean.hashCode(this.shouldShowAccessCodeDialog) + J$$ExternalSyntheticOutline0.m(FtsTableInfo$$ExternalSyntheticOutline0.m(this.showOnSelectionSet, (iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.showContactCustomerDialog);
    }

    @Override // com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption
    public boolean isVisible() {
        return this.isVisible;
    }

    @Override // com.amazon.rabbit.android.presentation.selectsingleoption.SelectSingleOption
    public TextRadioListItem toRadioListItem() {
        String title = getTitle();
        String str = this.subtitle;
        if (str == null) {
            str = "";
        }
        Pair pair = new Pair(title, str);
        boolean z2 = this.showDrawable;
        String str2 = this.selectionMessage;
        return new TextRadioListItem((Pair<String, String>) pair, z2, false, str2 != null ? str2 : "", (Set<? extends RadioListSubtextType>) this.showOnSelectionSet);
    }

    public String toString() {
        Object obj = this.option;
        String str = this.title;
        boolean z2 = this.isVisible;
        boolean z3 = this.pauseOnSelection;
        String str2 = this.subtitle;
        boolean z4 = this.showDrawable;
        String str3 = this.selectionMessage;
        Set<RadioListSubtextType> set = this.showOnSelectionSet;
        boolean z5 = this.showContactCustomerDialog;
        boolean z6 = this.shouldShowAccessCodeDialog;
        StringBuilder sb = new StringBuilder("TextSelectSingleOption(option=");
        sb.append(obj);
        sb.append(", title=");
        sb.append(str);
        sb.append(", isVisible=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z2, ", pauseOnSelection=", z3, ", subtitle=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str2, ", showDrawable=", ", selectionMessage=", sb, z4);
        sb.append(str3);
        sb.append(", showOnSelectionSet=");
        sb.append(set);
        sb.append(", showContactCustomerDialog=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sb, z5, ", shouldShowAccessCodeDialog=", z6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
