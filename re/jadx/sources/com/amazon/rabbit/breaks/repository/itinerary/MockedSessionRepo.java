package com.amazon.rabbit.breaks.repository.itinerary;

import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.breaks.repository.SessionRepo;
import com.amazon.rabbit.tsms.Session;
import com.amazon.rabbit.tsms.TransportationMode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: MockedSessionRepo.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/breaks/repository/itinerary/MockedSessionRepo;", "Lcom/amazon/rabbit/breaks/repository/SessionRepo;", "<init>", "()V", Extras.INSTANT_OFFER_START_TIME, "Lorg/joda/time/DateTime;", "getStartTime", "()Lorg/joda/time/DateTime;", "setStartTime", "(Lorg/joda/time/DateTime;)V", "session", "Lcom/amazon/rabbit/tsms/Session;", "getSession", "()Lcom/amazon/rabbit/tsms/Session;", "setSession", "(Lcom/amazon/rabbit/tsms/Session;)V", "getTransporterSessionSynchronized", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockedSessionRepo implements SessionRepo {
    private Session session;
    private DateTime startTime;

    @Inject
    public MockedSessionRepo() {
        DateTime dateTimeNow = DateTime.now();
        Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
        this.startTime = dateTimeNow;
    }

    public final Session getSession() {
        return this.session;
    }

    public final DateTime getStartTime() {
        return this.startTime;
    }

    @Override // com.amazon.rabbit.breaks.repository.SessionRepo
    public Session getTransporterSessionSynchronized() {
        Session.Companion companion = Session.INSTANCE;
        Session.Builder builder = new Session.Builder(null);
        builder.sessionId = "sessionId";
        builder.transportationMode = TransportationMode.DRIVING;
        builder.sessionStartTime = this.startTime;
        return builder.build();
    }

    public final void setSession(Session session) {
        this.session = session;
    }

    public final void setStartTime(DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "<set-?>");
        this.startTime = dateTime;
    }
}
