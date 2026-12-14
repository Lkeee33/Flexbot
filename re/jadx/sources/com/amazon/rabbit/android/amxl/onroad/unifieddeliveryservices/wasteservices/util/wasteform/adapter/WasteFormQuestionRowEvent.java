package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormQuestion;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormRowEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormRowEvent;", "<init>", "()V", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "TextBoxEditEvent", "SelectionListClickEvent", "SelectionListOptionalEditEvent", "CheckboxListClickEvent", "CheckboxListOptionalEditEvent", "SignatureClickEvent", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$CheckboxListClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$CheckboxListOptionalEditEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$SelectionListClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$SelectionListOptionalEditEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$SignatureClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$TextBoxEditEvent;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteFormQuestionRowEvent extends WasteFormRowEvent {

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$CheckboxListClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "index", "", "value", "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;IZ)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getIndex", "()I", "getValue", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckboxListClickEvent extends WasteFormQuestionRowEvent {
        private final WasteFormQuestion identifier;
        private final int index;
        private final boolean value;

        public CheckboxListClickEvent(WasteFormQuestion wasteFormQuestion, int i2, boolean z2) {
            super(null);
            this.identifier = wasteFormQuestion;
            this.index = i2;
            this.value = z2;
        }

        public static /* synthetic */ CheckboxListClickEvent copy$default(CheckboxListClickEvent checkboxListClickEvent, WasteFormQuestion wasteFormQuestion, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                wasteFormQuestion = checkboxListClickEvent.identifier;
            }
            if ((i3 & 2) != 0) {
                i2 = checkboxListClickEvent.index;
            }
            if ((i3 & 4) != 0) {
                z2 = checkboxListClickEvent.value;
            }
            return checkboxListClickEvent.copy(wasteFormQuestion, i2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final CheckboxListClickEvent copy(WasteFormQuestion identifier, int index, boolean value) {
            return new CheckboxListClickEvent(identifier, index, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckboxListClickEvent)) {
                return false;
            }
            CheckboxListClickEvent checkboxListClickEvent = (CheckboxListClickEvent) other;
            return this.identifier == checkboxListClickEvent.identifier && this.index == checkboxListClickEvent.index && this.value == checkboxListClickEvent.value;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter.WasteFormQuestionRowEvent
        public WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public final int getIndex() {
            return this.index;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            return Boolean.hashCode(this.value) + F$$ExternalSyntheticOutline0.m(this.index, (wasteFormQuestion == null ? 0 : wasteFormQuestion.hashCode()) * 31, 31);
        }

        public String toString() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            int i2 = this.index;
            boolean z2 = this.value;
            StringBuilder sb = new StringBuilder("CheckboxListClickEvent(identifier=");
            sb.append(wasteFormQuestion);
            sb.append(", index=");
            sb.append(i2);
            sb.append(", value=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$CheckboxListOptionalEditEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", HistoryManagerImpl.INPUT_KEY, "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Ljava/lang/String;)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getInput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckboxListOptionalEditEvent extends WasteFormQuestionRowEvent {
        private final WasteFormQuestion identifier;
        private final String input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckboxListOptionalEditEvent(WasteFormQuestion wasteFormQuestion, String input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.identifier = wasteFormQuestion;
            this.input = input;
        }

        public static /* synthetic */ CheckboxListOptionalEditEvent copy$default(CheckboxListOptionalEditEvent checkboxListOptionalEditEvent, WasteFormQuestion wasteFormQuestion, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteFormQuestion = checkboxListOptionalEditEvent.identifier;
            }
            if ((i2 & 2) != 0) {
                str = checkboxListOptionalEditEvent.input;
            }
            return checkboxListOptionalEditEvent.copy(wasteFormQuestion, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        public final CheckboxListOptionalEditEvent copy(WasteFormQuestion identifier, String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new CheckboxListOptionalEditEvent(identifier, input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckboxListOptionalEditEvent)) {
                return false;
            }
            CheckboxListOptionalEditEvent checkboxListOptionalEditEvent = (CheckboxListOptionalEditEvent) other;
            return this.identifier == checkboxListOptionalEditEvent.identifier && Intrinsics.areEqual(this.input, checkboxListOptionalEditEvent.input);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter.WasteFormQuestionRowEvent
        public WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public final String getInput() {
            return this.input;
        }

        public int hashCode() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            return this.input.hashCode() + ((wasteFormQuestion == null ? 0 : wasteFormQuestion.hashCode()) * 31);
        }

        public String toString() {
            return "CheckboxListOptionalEditEvent(identifier=" + this.identifier + ", input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$SelectionListClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "index", "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;I)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectionListClickEvent extends WasteFormQuestionRowEvent {
        private final WasteFormQuestion identifier;
        private final int index;

        public SelectionListClickEvent(WasteFormQuestion wasteFormQuestion, int i2) {
            super(null);
            this.identifier = wasteFormQuestion;
            this.index = i2;
        }

        public static /* synthetic */ SelectionListClickEvent copy$default(SelectionListClickEvent selectionListClickEvent, WasteFormQuestion wasteFormQuestion, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                wasteFormQuestion = selectionListClickEvent.identifier;
            }
            if ((i3 & 2) != 0) {
                i2 = selectionListClickEvent.index;
            }
            return selectionListClickEvent.copy(wasteFormQuestion, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final SelectionListClickEvent copy(WasteFormQuestion identifier, int index) {
            return new SelectionListClickEvent(identifier, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectionListClickEvent)) {
                return false;
            }
            SelectionListClickEvent selectionListClickEvent = (SelectionListClickEvent) other;
            return this.identifier == selectionListClickEvent.identifier && this.index == selectionListClickEvent.index;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter.WasteFormQuestionRowEvent
        public WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public final int getIndex() {
            return this.index;
        }

        public int hashCode() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            return Integer.hashCode(this.index) + ((wasteFormQuestion == null ? 0 : wasteFormQuestion.hashCode()) * 31);
        }

        public String toString() {
            return "SelectionListClickEvent(identifier=" + this.identifier + ", index=" + this.index + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$SelectionListOptionalEditEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", HistoryManagerImpl.INPUT_KEY, "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Ljava/lang/String;)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getInput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectionListOptionalEditEvent extends WasteFormQuestionRowEvent {
        private final WasteFormQuestion identifier;
        private final String input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectionListOptionalEditEvent(WasteFormQuestion wasteFormQuestion, String input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.identifier = wasteFormQuestion;
            this.input = input;
        }

        public static /* synthetic */ SelectionListOptionalEditEvent copy$default(SelectionListOptionalEditEvent selectionListOptionalEditEvent, WasteFormQuestion wasteFormQuestion, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteFormQuestion = selectionListOptionalEditEvent.identifier;
            }
            if ((i2 & 2) != 0) {
                str = selectionListOptionalEditEvent.input;
            }
            return selectionListOptionalEditEvent.copy(wasteFormQuestion, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        public final SelectionListOptionalEditEvent copy(WasteFormQuestion identifier, String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new SelectionListOptionalEditEvent(identifier, input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectionListOptionalEditEvent)) {
                return false;
            }
            SelectionListOptionalEditEvent selectionListOptionalEditEvent = (SelectionListOptionalEditEvent) other;
            return this.identifier == selectionListOptionalEditEvent.identifier && Intrinsics.areEqual(this.input, selectionListOptionalEditEvent.input);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter.WasteFormQuestionRowEvent
        public WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public final String getInput() {
            return this.input;
        }

        public int hashCode() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            return this.input.hashCode() + ((wasteFormQuestion == null ? 0 : wasteFormQuestion.hashCode()) * 31);
        }

        public String toString() {
            return "SelectionListOptionalEditEvent(identifier=" + this.identifier + ", input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$SignatureClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SignatureClickEvent extends WasteFormQuestionRowEvent {
        private final WasteFormQuestion identifier;

        public SignatureClickEvent(WasteFormQuestion wasteFormQuestion) {
            super(null);
            this.identifier = wasteFormQuestion;
        }

        public static /* synthetic */ SignatureClickEvent copy$default(SignatureClickEvent signatureClickEvent, WasteFormQuestion wasteFormQuestion, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteFormQuestion = signatureClickEvent.identifier;
            }
            return signatureClickEvent.copy(wasteFormQuestion);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public final SignatureClickEvent copy(WasteFormQuestion identifier) {
            return new SignatureClickEvent(identifier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignatureClickEvent) && this.identifier == ((SignatureClickEvent) other).identifier;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter.WasteFormQuestionRowEvent
        public WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public int hashCode() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            if (wasteFormQuestion == null) {
                return 0;
            }
            return wasteFormQuestion.hashCode();
        }

        public String toString() {
            return "SignatureClickEvent(identifier=" + this.identifier + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent$TextBoxEditEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", HistoryManagerImpl.INPUT_KEY, "", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;Ljava/lang/String;)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormQuestion;", "getInput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TextBoxEditEvent extends WasteFormQuestionRowEvent {
        private final WasteFormQuestion identifier;
        private final String input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextBoxEditEvent(WasteFormQuestion wasteFormQuestion, String input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.identifier = wasteFormQuestion;
            this.input = input;
        }

        public static /* synthetic */ TextBoxEditEvent copy$default(TextBoxEditEvent textBoxEditEvent, WasteFormQuestion wasteFormQuestion, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteFormQuestion = textBoxEditEvent.identifier;
            }
            if ((i2 & 2) != 0) {
                str = textBoxEditEvent.input;
            }
            return textBoxEditEvent.copy(wasteFormQuestion, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        public final TextBoxEditEvent copy(WasteFormQuestion identifier, String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new TextBoxEditEvent(identifier, input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextBoxEditEvent)) {
                return false;
            }
            TextBoxEditEvent textBoxEditEvent = (TextBoxEditEvent) other;
            return this.identifier == textBoxEditEvent.identifier && Intrinsics.areEqual(this.input, textBoxEditEvent.input);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter.WasteFormQuestionRowEvent
        public WasteFormQuestion getIdentifier() {
            return this.identifier;
        }

        public final String getInput() {
            return this.input;
        }

        public int hashCode() {
            WasteFormQuestion wasteFormQuestion = this.identifier;
            return this.input.hashCode() + ((wasteFormQuestion == null ? 0 : wasteFormQuestion.hashCode()) * 31);
        }

        public String toString() {
            return "TextBoxEditEvent(identifier=" + this.identifier + ", input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private WasteFormQuestionRowEvent() {
        super(null);
    }

    public /* synthetic */ WasteFormQuestionRowEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract WasteFormQuestion getIdentifier();
}
