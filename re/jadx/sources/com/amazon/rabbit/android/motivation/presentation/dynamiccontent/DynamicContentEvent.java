package com.amazon.rabbit.android.motivation.presentation.dynamiccontent;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DynamicContentInteractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent;", "", "<init>", "()V", "Setup", "Dismiss", "Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent$Dismiss;", "Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent$Setup;", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DynamicContentEvent {

    /* JADX INFO: compiled from: DynamicContentInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent$Dismiss;", "Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Dismiss extends DynamicContentEvent {
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Dismiss);
        }

        public int hashCode() {
            return -1898924582;
        }

        public String toString() {
            return "Dismiss";
        }
    }

    /* JADX INFO: compiled from: DynamicContentInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent$Setup;", "Lcom/amazon/rabbit/android/motivation/presentation/dynamiccontent/DynamicContentEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DynamicContentEvent {
        public static final Setup INSTANCE = new Setup();

        private Setup() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Setup);
        }

        public int hashCode() {
            return -390475315;
        }

        public String toString() {
            return "Setup";
        }
    }

    private DynamicContentEvent() {
    }

    public /* synthetic */ DynamicContentEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
