package com.amazon.lastmile.mobile.notification;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;

/* JADX INFO: compiled from: Notification.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0011\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0000H\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/Notification;", "", "title", "", "text", "severity", "Lcom/amazon/lastmile/mobile/notification/Severity;", "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/lastmile/mobile/notification/Severity;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getText", "getSeverity", "()Lcom/amazon/lastmile/mobile/notification/Severity;", "getCta", "id", "", "getId", "()I", "equals", "", "other", "", "hashCode", "toString", "compareTo", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Notification implements Comparable<Notification> {
    private final String cta;
    private final int id;
    private final Severity severity;
    private final String text;
    private final String title;
    private static final Companion Companion = new Companion(null);
    private static final AtomicInt sequenceId = AtomicFU.atomic(0);
    private static final Comparator<Notification> COMPARATOR = new Comparator() { // from class: com.amazon.lastmile.mobile.notification.Notification$special$$inlined$compareBy$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Notification) t2).getSeverity().getPriority()), Integer.valueOf(((Notification) t3).getSeverity().getPriority()));
        }
    };

    /* JADX INFO: compiled from: Notification.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/notification/Notification$Companion;", "", "<init>", "()V", ExecutionEventDaoConstants.COLUMN_SEQUENCE_ID, "Lkotlinx/atomicfu/AtomicInt;", "COMPARATOR", "Ljava/util/Comparator;", "Lcom/amazon/lastmile/mobile/notification/Notification;", "Lkotlin/Comparator;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Notification(String title, String text, Severity severity, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.title = title;
        this.text = text;
        this.severity = severity;
        this.cta = str;
        this.id = sequenceId.incrementAndGet();
    }

    public /* synthetic */ Notification(String str, String str2, Severity severity, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, severity, (i2 & 8) != 0 ? null : str3);
    }

    @Override // java.lang.Comparable
    public int compareTo(Notification other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return COMPARATOR.compare(this, other);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && Notification.class == other.getClass() && this.id == ((Notification) other).id;
    }

    public final String getCta() {
        return this.cta;
    }

    public final int getId() {
        return this.id;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.id;
    }

    public String toString() {
        int i2 = this.id;
        String str = this.title;
        String str2 = this.text;
        Severity severity = this.severity;
        String str3 = this.cta;
        StringBuilder sbM = ReactInstance$$ExternalSyntheticLambda1.m(i2, "Notification(id=", ", title='", str, "', text='");
        sbM.append(str2);
        sbM.append("', severity=");
        sbM.append(severity);
        sbM.append(", cta=");
        return G$$ExternalSyntheticOutline0.m(sbM, str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
