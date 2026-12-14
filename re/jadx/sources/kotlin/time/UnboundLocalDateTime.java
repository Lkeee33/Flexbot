package kotlin.time;

import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class UnboundLocalDateTime {
    public static final Companion Companion = new Companion(0);
    public final int day;
    public final int hour;
    public final int minute;
    public final int month;
    public final int nanosecond;
    public final int second;
    public final int year;

    /* JADX INFO: compiled from: Instant.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/time/UnboundLocalDateTime$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public UnboundLocalDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.year = i2;
        this.month = i3;
        this.day = i4;
        this.hour = i5;
        this.minute = i6;
        this.second = i7;
        this.nanosecond = i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnboundLocalDateTime(");
        sb.append(this.year);
        sb.append('-');
        sb.append(this.month);
        sb.append('-');
        sb.append(this.day);
        sb.append(' ');
        sb.append(this.hour);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(this.minute);
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(this.second);
        sb.append('.');
        return SieveCache$$ExternalSyntheticOutline0.m(sb, this.nanosecond, ')');
    }
}
