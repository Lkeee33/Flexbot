package com.amazon.identity.auth.device.storage;

import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.b7;
import com.amazon.identity.auth.device.pa;
import com.amazon.identity.auth.device.x5;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class h<T> implements pa<h<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f2474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Date f2475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2477d;

    public h(T t2, Date date, boolean z2, boolean z3) {
        b7.a(date, "dateTime");
        this.f2474a = t2;
        this.f2475b = (Date) date.clone();
        this.f2476c = z2;
        this.f2477d = z3;
    }

    @Override // com.amazon.identity.auth.device.pa
    public final pa a() {
        try {
            return new h(x5.a(this.f2474a), (Date) this.f2475b.clone(), this.f2476c, this.f2477d);
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final boolean a(Date date) {
        if (date == null) {
            return true;
        }
        return this.f2475b.after(date);
    }

    public final Date b() {
        return (Date) this.f2475b.clone();
    }

    public final void b(Date date) {
        if (this.f2475b.equals(date)) {
            this.f2476c = false;
        }
    }

    public final T c() {
        return this.f2474a;
    }

    public final void c(Date date) {
        if (this.f2475b.after(date)) {
            return;
        }
        this.f2476c = false;
    }

    public final boolean d() {
        return this.f2477d;
    }

    public final boolean e() {
        return this.f2476c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (this.f2477d == hVar.f2477d && this.f2476c == hVar.f2476c && b().equals(b()) && x5.a(this.f2474a, hVar.f2474a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Date date = this.f2475b;
        int iHashCode = ((((((date == null ? 0 : date.hashCode()) + 31) * 31) + (this.f2477d ? 1231 : 1237)) * 31) + (this.f2476c ? 1231 : 1237)) * 31;
        T t2 = this.f2474a;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        Locale locale = Locale.US;
        T t2 = this.f2474a;
        String string = t2 != null ? t2.toString() : StandardDeliveryMetrics.NONE;
        long time = this.f2475b.getTime();
        boolean z2 = this.f2477d;
        boolean z3 = this.f2476c;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(time, "Value: ", string, ", TimeStamp: ");
        sbM.append(", Deleted: ");
        sbM.append(z2);
        sbM.append(", Dirty: ");
        sbM.append(z3);
        return sbM.toString();
    }
}
