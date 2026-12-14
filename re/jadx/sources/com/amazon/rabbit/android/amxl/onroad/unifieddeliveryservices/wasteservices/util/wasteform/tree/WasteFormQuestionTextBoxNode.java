package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree;

import a.F$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import android.text.Spanned;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.WasteTextBoxValidationHelper;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormEditingStatus;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormProgressErrors;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormProgressStatus;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormQuestion;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormSectionQuestionIdentifier;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.resources.StringsProvider;
import com.google.gson.JsonSyntaxException;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.kotlinx.multik.api.ConstructorsKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: WasteFormQuestionTextBoxNode.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u00039:;BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u000bH\u0016J\b\u00100\u001a\u000201H\u0014J\n\u00102\u001a\u0004\u0018\u00010#H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020#H\u0016J\u0010\u00106\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u00010#J\u000e\u00108\u001a\u0002012\u0006\u00107\u001a\u00020#R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormTreeQuestionNode;", "sectionQuestionIdentifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;", "stringsProvider", "Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "question", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "sectionNode", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormSectionNode;", "required", "", "inputType", "", "conditional", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditional;", "wasteFormProgressErrors", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressErrors;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;Lcom/amazon/rabbit/android/shared/resources/StringsProvider;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormSectionNode;ZILcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditional;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressErrors;)V", "getQuestion", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getSectionNode", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormSectionNode;", "getRequired", "()Z", "setRequired", "(Z)V", "getInputType", "()I", "getConditional", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormConditional;", "getWasteFormProgressErrors", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressErrors;", "inputText", "", "getInputText", "()Ljava/lang/String;", "setInputText", "(Ljava/lang/String;)V", "resources", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$StringResources;", "isSameItemAs", "other", "", "getDisplayData", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$DisplayData;", "isDisabled", "getProgressStatus", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "getSaveData", "loadSaveData", "", "data", "setText", "text", "validateTextAndGetProgress", "SaveData", "StringResources", "DisplayData", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WasteFormQuestionTextBoxNode extends WasteFormTreeQuestionNode {
    private final WasteFormConditional conditional;
    private String inputText;
    private final int inputType;
    private final WasteFormQuestion question;
    private boolean required;
    private final StringResources resources;
    private final WasteFormSectionNode sectionNode;
    private final WasteFormProgressErrors wasteFormProgressErrors;

    /* JADX INFO: compiled from: WasteFormQuestionTextBoxNode.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$DisplayData;", "", "resources", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$StringResources;", "inputText", "", "inputType", "", "errorMessage", "editingStatus", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormEditingStatus;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$StringResources;Ljava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormEditingStatus;)V", "getResources", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$StringResources;", "getInputText", "()Ljava/lang/String;", "getInputType", "()I", "getErrorMessage", "getEditingStatus", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormEditingStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayData {
        private final WasteFormEditingStatus editingStatus;
        private final String errorMessage;
        private final String inputText;
        private final int inputType;
        private final StringResources resources;

        public DisplayData(StringResources resources, String str, int i2, String str2, WasteFormEditingStatus editingStatus) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(editingStatus, "editingStatus");
            this.resources = resources;
            this.inputText = str;
            this.inputType = i2;
            this.errorMessage = str2;
            this.editingStatus = editingStatus;
        }

        public static /* synthetic */ DisplayData copy$default(DisplayData displayData, StringResources stringResources, String str, int i2, String str2, WasteFormEditingStatus wasteFormEditingStatus, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                stringResources = displayData.resources;
            }
            if ((i3 & 2) != 0) {
                str = displayData.inputText;
            }
            if ((i3 & 4) != 0) {
                i2 = displayData.inputType;
            }
            if ((i3 & 8) != 0) {
                str2 = displayData.errorMessage;
            }
            if ((i3 & 16) != 0) {
                wasteFormEditingStatus = displayData.editingStatus;
            }
            WasteFormEditingStatus wasteFormEditingStatus2 = wasteFormEditingStatus;
            int i4 = i2;
            return displayData.copy(stringResources, str, i4, str2, wasteFormEditingStatus2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StringResources getResources() {
            return this.resources;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInputText() {
            return this.inputText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getInputType() {
            return this.inputType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final WasteFormEditingStatus getEditingStatus() {
            return this.editingStatus;
        }

        public final DisplayData copy(StringResources resources, String inputText, int inputType, String errorMessage, WasteFormEditingStatus editingStatus) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(editingStatus, "editingStatus");
            return new DisplayData(resources, inputText, inputType, errorMessage, editingStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayData)) {
                return false;
            }
            DisplayData displayData = (DisplayData) other;
            return Intrinsics.areEqual(this.resources, displayData.resources) && Intrinsics.areEqual(this.inputText, displayData.inputText) && this.inputType == displayData.inputType && Intrinsics.areEqual(this.errorMessage, displayData.errorMessage) && this.editingStatus == displayData.editingStatus;
        }

        public final WasteFormEditingStatus getEditingStatus() {
            return this.editingStatus;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getInputText() {
            return this.inputText;
        }

        public final int getInputType() {
            return this.inputType;
        }

        public final StringResources getResources() {
            return this.resources;
        }

        public int hashCode() {
            int iHashCode = this.resources.hashCode() * 31;
            String str = this.inputText;
            int iM = F$$ExternalSyntheticOutline0.m(this.inputType, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
            String str2 = this.errorMessage;
            return this.editingStatus.hashCode() + ((iM + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            StringResources stringResources = this.resources;
            String str = this.inputText;
            int i2 = this.inputType;
            String str2 = this.errorMessage;
            WasteFormEditingStatus wasteFormEditingStatus = this.editingStatus;
            StringBuilder sb = new StringBuilder("DisplayData(resources=");
            sb.append(stringResources);
            sb.append(", inputText=");
            sb.append(str);
            sb.append(", inputType=");
            g$$ExternalSyntheticOutline1.m(i2, ", errorMessage=", str2, ", editingStatus=", sb);
            sb.append(wasteFormEditingStatus);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: WasteFormQuestionTextBoxNode.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$SaveData;", "", "inputText", "", "<init>", "(Ljava/lang/String;)V", "getInputText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SaveData {
        private final String inputText;

        public SaveData(String inputText) {
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            this.inputText = inputText;
        }

        public static /* synthetic */ SaveData copy$default(SaveData saveData, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = saveData.inputText;
            }
            return saveData.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInputText() {
            return this.inputText;
        }

        public final SaveData copy(String inputText) {
            Intrinsics.checkNotNullParameter(inputText, "inputText");
            return new SaveData(inputText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveData) && Intrinsics.areEqual(this.inputText, ((SaveData) other).inputText);
        }

        public final String getInputText() {
            return this.inputText;
        }

        public int hashCode() {
            return this.inputText.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SaveData(inputText=", this.inputText, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteFormQuestionTextBoxNode.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/tree/WasteFormQuestionTextBoxNode$StringResources;", "", "required", "", "sectionQuestionIdentifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;", "question", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "stringsProvider", "Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "<init>", "(ZLcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionQuestionIdentifier;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Lcom/amazon/rabbit/android/shared/resources/StringsProvider;)V", "prompt", "Landroid/text/Spanned;", "getPrompt", "()Landroid/text/Spanned;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StringResources {
        private final Spanned prompt;

        public StringResources(boolean z2, WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier, WasteFormQuestion question, StringsProvider stringsProvider) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
            this.prompt = WasteFormTreeQuestionNode.INSTANCE.getQuestionPrompt(z2, wasteFormSectionQuestionIdentifier, question.getPrompt(), stringsProvider);
        }

        public final Spanned getPrompt() {
            return this.prompt;
        }
    }

    /* JADX INFO: compiled from: WasteFormQuestionTextBoxNode.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WasteFormQuestion.values().length];
            try {
                iArr[WasteFormQuestion.CUSTOMER_EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WasteFormQuestion.DSP_EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WasteFormQuestion.DS_EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WasteFormQuestionTextBoxNode(WasteFormSectionQuestionIdentifier wasteFormSectionQuestionIdentifier, StringsProvider stringsProvider, WasteFormQuestion question, WasteFormSectionNode sectionNode, boolean z2, int i2, WasteFormConditional wasteFormConditional, WasteFormProgressErrors wasteFormProgressErrors) {
        Intrinsics.checkNotNullParameter(stringsProvider, "stringsProvider");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(sectionNode, "sectionNode");
        Intrinsics.checkNotNullParameter(wasteFormProgressErrors, "wasteFormProgressErrors");
        this.question = question;
        this.sectionNode = sectionNode;
        this.required = z2;
        this.inputType = i2;
        this.conditional = wasteFormConditional;
        this.wasteFormProgressErrors = wasteFormProgressErrors;
        initialize();
        this.resources = new StringResources(getRequired(), wasteFormSectionQuestionIdentifier, getQuestion(), stringsProvider);
    }

    public final WasteFormConditional getConditional() {
        return this.conditional;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormNode
    public DisplayData getDisplayData() {
        return new DisplayData(this.resources, this.inputText, this.inputType, getErrorMessage(), getEditingStatus());
    }

    public final String getInputText() {
        return this.inputText;
    }

    public final int getInputType() {
        return this.inputType;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public WasteFormProgressStatus getProgressStatus() {
        String str = this.inputText;
        if (str == null) {
            return WasteFormProgressStatus.InProgress.INSTANCE;
        }
        Intrinsics.checkNotNull(str);
        if (StringsKt__StringsKt.isBlank(str)) {
            return this.wasteFormProgressErrors.getEmptyField();
        }
        String str2 = this.inputText;
        Intrinsics.checkNotNull(str2);
        return validateTextAndGetProgress(str2);
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public WasteFormQuestion getQuestion() {
        return this.question;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public boolean getRequired() {
        return this.required;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public String getSaveData() {
        String str = this.inputText;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        return WasteFormTreeQuestionNode.INSTANCE.getGson().toJson(new SaveData(str));
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public WasteFormSectionNode getSectionNode() {
        return this.sectionNode;
    }

    public final WasteFormProgressErrors getWasteFormProgressErrors() {
        return this.wasteFormProgressErrors;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public boolean isDisabled() {
        if (getManualDisable()) {
            return true;
        }
        WasteFormConditional wasteFormConditional = this.conditional;
        return (wasteFormConditional == null || wasteFormConditional.evaluate()) ? false : true;
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof WasteFormQuestionTextBoxNode) && getQuestion() == ((WasteFormQuestionTextBoxNode) other).getQuestion();
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public void loadSaveData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this.inputText = ((SaveData) WasteFormTreeQuestionNode.INSTANCE.getGson().fromJson(SaveData.class, data)).getInputText();
            updateProgressStatus();
        } catch (JsonSyntaxException e2) {
            ConstructorsKt$$ExternalSyntheticOutline0.m("Cannot load data ", data, "WasteFormQuestionTextBoxNode", e2);
        }
    }

    public final void setInputText(String str) {
        this.inputText = str;
    }

    @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.tree.WasteFormTreeQuestionNode
    public void setRequired(boolean z2) {
        this.required = z2;
    }

    public final boolean setText(String text) {
        String str = this.inputText;
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(text, str)) {
            return false;
        }
        this.inputText = text;
        updateProgressStatus();
        return true;
    }

    public final WasteFormProgressStatus validateTextAndGetProgress(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int i2 = WhenMappings.$EnumSwitchMapping$0[getQuestion().ordinal()];
        if ((i2 == 1 || i2 == 2 || i2 == 3) && !WasteTextBoxValidationHelper.INSTANCE.isValidEmailAddress(text)) {
            return this.wasteFormProgressErrors.getInvalidEmailAddress();
        }
        return WasteFormProgressStatus.Complete.INSTANCE;
    }
}
