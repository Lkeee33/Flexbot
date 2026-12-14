package com.amazon.rabbit.android.reasonselection.autoreasonselection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand;", "", "<init>", "()V", "PerformGuidanceImageClicked", "PerformNotesIconClicked", "PerformEditReasonSelectionIconClicked", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand$PerformEditReasonSelectionIconClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand$PerformGuidanceImageClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand$PerformNotesIconClicked;", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoReasonSelectionCommand {

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand$PerformEditReasonSelectionIconClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PerformEditReasonSelectionIconClicked extends AutoReasonSelectionCommand {
        public static final PerformEditReasonSelectionIconClicked INSTANCE = new PerformEditReasonSelectionIconClicked();

        private PerformEditReasonSelectionIconClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PerformEditReasonSelectionIconClicked);
        }

        public int hashCode() {
            return -282746170;
        }

        public String toString() {
            return "PerformEditReasonSelectionIconClicked";
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand$PerformGuidanceImageClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PerformGuidanceImageClicked extends AutoReasonSelectionCommand {
        public static final PerformGuidanceImageClicked INSTANCE = new PerformGuidanceImageClicked();

        private PerformGuidanceImageClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PerformGuidanceImageClicked);
        }

        public int hashCode() {
            return -1026550342;
        }

        public String toString() {
            return "PerformGuidanceImageClicked";
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand$PerformNotesIconClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PerformNotesIconClicked extends AutoReasonSelectionCommand {
        public static final PerformNotesIconClicked INSTANCE = new PerformNotesIconClicked();

        private PerformNotesIconClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PerformNotesIconClicked);
        }

        public int hashCode() {
            return -736290077;
        }

        public String toString() {
            return "PerformNotesIconClicked";
        }
    }

    private AutoReasonSelectionCommand() {
    }

    public /* synthetic */ AutoReasonSelectionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
