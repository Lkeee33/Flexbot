package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.adapter;

import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormSectionIdentifier;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WasteFormRowEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormRowEvent;", "", "<init>", "()V", "SectionToggleClickEvent", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormQuestionRowEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormRowEvent$SectionToggleClickEvent;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteFormRowEvent {

    /* JADX INFO: compiled from: WasteFormRowEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormRowEvent$SectionToggleClickEvent;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/adapter/WasteFormRowEvent;", "identifier", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;", "<init>", "(Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;)V", "getIdentifier", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSectionIdentifier;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SectionToggleClickEvent extends WasteFormRowEvent {
        private final WasteFormSectionIdentifier identifier;

        public SectionToggleClickEvent(WasteFormSectionIdentifier wasteFormSectionIdentifier) {
            super(null);
            this.identifier = wasteFormSectionIdentifier;
        }

        public static /* synthetic */ SectionToggleClickEvent copy$default(SectionToggleClickEvent sectionToggleClickEvent, WasteFormSectionIdentifier wasteFormSectionIdentifier, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                wasteFormSectionIdentifier = sectionToggleClickEvent.identifier;
            }
            return sectionToggleClickEvent.copy(wasteFormSectionIdentifier);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WasteFormSectionIdentifier getIdentifier() {
            return this.identifier;
        }

        public final SectionToggleClickEvent copy(WasteFormSectionIdentifier identifier) {
            return new SectionToggleClickEvent(identifier);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SectionToggleClickEvent) && this.identifier == ((SectionToggleClickEvent) other).identifier;
        }

        public final WasteFormSectionIdentifier getIdentifier() {
            return this.identifier;
        }

        public int hashCode() {
            WasteFormSectionIdentifier wasteFormSectionIdentifier = this.identifier;
            if (wasteFormSectionIdentifier == null) {
                return 0;
            }
            return wasteFormSectionIdentifier.hashCode();
        }

        public String toString() {
            return "SectionToggleClickEvent(identifier=" + this.identifier + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private WasteFormRowEvent() {
    }

    public /* synthetic */ WasteFormRowEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
