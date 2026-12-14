package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist;

import a.Q$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplenishmentsChecklistRowEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent;", "", "<init>", "()V", "asin", "", "getAsin$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "CheckBoxClickEvent", "TextBoxEditEvent", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent$CheckBoxClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent$TextBoxEditEvent;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReplenishmentsChecklistRowEvent {

    /* JADX INFO: compiled from: ReplenishmentsChecklistRowEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\rJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent$CheckBoxClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent;", "asin", "", "checked", "", "<init>", "(Ljava/lang/String;Z)V", "getAsin$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "getChecked", "()Z", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckBoxClickEvent extends ReplenishmentsChecklistRowEvent {
        private final String asin;
        private final boolean checked;

        public CheckBoxClickEvent(String str, boolean z2) {
            super(null);
            this.asin = str;
            this.checked = z2;
        }

        public static /* synthetic */ CheckBoxClickEvent copy$default(CheckBoxClickEvent checkBoxClickEvent, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = checkBoxClickEvent.asin;
            }
            if ((i2 & 2) != 0) {
                z2 = checkBoxClickEvent.checked;
            }
            return checkBoxClickEvent.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getAsin() {
            return this.asin;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        public final CheckBoxClickEvent copy(String asin, boolean checked) {
            return new CheckBoxClickEvent(asin, checked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckBoxClickEvent)) {
                return false;
            }
            CheckBoxClickEvent checkBoxClickEvent = (CheckBoxClickEvent) other;
            return Intrinsics.areEqual(this.asin, checkBoxClickEvent.asin) && this.checked == checkBoxClickEvent.checked;
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistRowEvent
        public String getAsin$RabbitAMXLOnroad_Kotlin_release() {
            return this.asin;
        }

        public final boolean getChecked() {
            return this.checked;
        }

        public int hashCode() {
            String str = this.asin;
            return Boolean.hashCode(this.checked) + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("CheckBoxClickEvent(asin=", this.asin, ", checked=", CrashDetailKeys.CLOSED_PARENTHESIS, this.checked);
        }
    }

    /* JADX INFO: compiled from: ReplenishmentsChecklistRowEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent$TextBoxEditEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistRowEvent;", "asin", "", HistoryManagerImpl.INPUT_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAsin$RabbitAMXLOnroad_Kotlin_release", "()Ljava/lang/String;", "getInput", "component1", "component1$RabbitAMXLOnroad_Kotlin_release", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TextBoxEditEvent extends ReplenishmentsChecklistRowEvent {
        private final String asin;
        private final String input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextBoxEditEvent(String str, String input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.asin = str;
            this.input = input;
        }

        public static /* synthetic */ TextBoxEditEvent copy$default(TextBoxEditEvent textBoxEditEvent, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = textBoxEditEvent.asin;
            }
            if ((i2 & 2) != 0) {
                str2 = textBoxEditEvent.input;
            }
            return textBoxEditEvent.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAMXLOnroad_Kotlin_release, reason: from getter */
        public final String getAsin() {
            return this.asin;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        public final TextBoxEditEvent copy(String asin, String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new TextBoxEditEvent(asin, input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextBoxEditEvent)) {
                return false;
            }
            TextBoxEditEvent textBoxEditEvent = (TextBoxEditEvent) other;
            return Intrinsics.areEqual(this.asin, textBoxEditEvent.asin) && Intrinsics.areEqual(this.input, textBoxEditEvent.input);
        }

        @Override // com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist.ReplenishmentsChecklistRowEvent
        public String getAsin$RabbitAMXLOnroad_Kotlin_release() {
            return this.asin;
        }

        public final String getInput() {
            return this.input;
        }

        public int hashCode() {
            String str = this.asin;
            return this.input.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("TextBoxEditEvent(asin=", this.asin, ", input=", this.input, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ReplenishmentsChecklistRowEvent() {
    }

    public /* synthetic */ ReplenishmentsChecklistRowEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getAsin$RabbitAMXLOnroad_Kotlin_release();
}
