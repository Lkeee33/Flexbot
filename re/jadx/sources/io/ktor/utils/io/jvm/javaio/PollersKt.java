package io.ktor.utils.io.jvm.javaio;

/* JADX INFO: compiled from: Pollers.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PollersKt {
    private static final ThreadLocal<Parking<Thread>> parkingImplLocal = new ThreadLocal<>();

    public static final Parking<Thread> getParkingImpl() {
        Parking<Thread> parking = parkingImplLocal.get();
        return parking == null ? DefaultParking.INSTANCE : parking;
    }

    public static final boolean isParkingAllowed() {
        return getParkingImpl() != ProhibitParking.INSTANCE;
    }

    public static final void prohibitParking() {
        parkingImplLocal.set(ProhibitParking.INSTANCE);
    }
}
