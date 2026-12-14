package com.amazon.rabbit.android.geofence.bric.instructions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GeofenceInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent;", "", "<init>", "()V", "Init", "GeofenceActionPressed", "ShowGeofenceAction", "HideGeofenceAction", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$GeofenceActionPressed;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$HideGeofenceAction;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$Init;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$ShowGeofenceAction;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GeofenceInstructionsEvent {

    /* JADX INFO: compiled from: GeofenceInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$GeofenceActionPressed;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent;", "<init>", "()V", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GeofenceActionPressed extends GeofenceInstructionsEvent {
        public static final GeofenceActionPressed INSTANCE = new GeofenceActionPressed();

        private GeofenceActionPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GeofenceInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$HideGeofenceAction;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent;", "<init>", "()V", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HideGeofenceAction extends GeofenceInstructionsEvent {
        public static final HideGeofenceAction INSTANCE = new HideGeofenceAction();

        private HideGeofenceAction() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GeofenceInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$Init;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent;", "<init>", "()V", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends GeofenceInstructionsEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: GeofenceInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent$ShowGeofenceAction;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsEvent;", "<init>", "()V", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowGeofenceAction extends GeofenceInstructionsEvent {
        public static final ShowGeofenceAction INSTANCE = new ShowGeofenceAction();

        private ShowGeofenceAction() {
            super(null);
        }
    }

    private GeofenceInstructionsEvent() {
    }

    public /* synthetic */ GeofenceInstructionsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
