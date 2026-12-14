package com.amazon.driversafety.rabbit.enforcement.atstopsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent;", "", "<init>", "()V", "Acknowledge", "Unacknowledge", "ReadAllEnforcements", "Continue", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$Acknowledge;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$Continue;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$ReadAllEnforcements;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$Unacknowledge;", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AtStopSummaryEvent {

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$Acknowledge;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent;", "<init>", "()V", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Acknowledge extends AtStopSummaryEvent {
        public static final Acknowledge INSTANCE = new Acknowledge();

        private Acknowledge() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$Continue;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent;", "<init>", "()V", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends AtStopSummaryEvent {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$ReadAllEnforcements;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent;", "<init>", "()V", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReadAllEnforcements extends AtStopSummaryEvent {
        public static final ReadAllEnforcements INSTANCE = new ReadAllEnforcements();

        private ReadAllEnforcements() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AtStopSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent$Unacknowledge;", "Lcom/amazon/driversafety/rabbit/enforcement/atstopsummary/AtStopSummaryEvent;", "<init>", "()V", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unacknowledge extends AtStopSummaryEvent {
        public static final Unacknowledge INSTANCE = new Unacknowledge();

        private Unacknowledge() {
            super(null);
        }
    }

    private AtStopSummaryEvent() {
    }

    public /* synthetic */ AtStopSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
