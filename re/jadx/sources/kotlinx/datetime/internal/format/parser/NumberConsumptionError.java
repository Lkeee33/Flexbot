package kotlinx.datetime.internal.format.parser;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface NumberConsumptionError {

    /* JADX INFO: compiled from: NumberConsumer.kt */
    public static final class Conflicting implements NumberConsumptionError {
        public final Object conflicting;

        public Conflicting(Object conflicting) {
            Intrinsics.checkNotNullParameter(conflicting, "conflicting");
            this.conflicting = conflicting;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumptionError
        public final String errorMessage() {
            return MinervaWrapper$$ExternalSyntheticLambda4.m(new StringBuilder("attempted to overwrite the existing value '"), this.conflicting, '\'');
        }
    }

    /* JADX INFO: compiled from: NumberConsumer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/datetime/internal/format/parser/NumberConsumptionError$ExpectedInt;", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "<init>", "()V", "kotlinx-datetime"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ExpectedInt implements NumberConsumptionError {
        public static final ExpectedInt INSTANCE = new ExpectedInt();

        private ExpectedInt() {
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumptionError
        public final String errorMessage() {
            return "expected an Int value";
        }
    }

    /* JADX INFO: compiled from: NumberConsumer.kt */
    public static final class TooFewDigits implements NumberConsumptionError {
        public final int minDigits;

        public TooFewDigits(int i2) {
            this.minDigits = i2;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumptionError
        public final String errorMessage() {
            return ExifInterface$$ExternalSyntheticOutline0.m(" digits", this.minDigits, new StringBuilder("expected at least "));
        }
    }

    /* JADX INFO: compiled from: NumberConsumer.kt */
    public static final class TooManyDigits implements NumberConsumptionError {
        public final int maxDigits;

        public TooManyDigits(int i2) {
            this.maxDigits = i2;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumptionError
        public final String errorMessage() {
            return ExifInterface$$ExternalSyntheticOutline0.m(" digits", this.maxDigits, new StringBuilder("expected at most "));
        }
    }

    /* JADX INFO: compiled from: NumberConsumer.kt */
    public static final class WrongConstant implements NumberConsumptionError {
        public final String expected;

        public WrongConstant(String expected) {
            Intrinsics.checkNotNullParameter(expected, "expected");
            this.expected = expected;
        }

        @Override // kotlinx.datetime.internal.format.parser.NumberConsumptionError
        public final String errorMessage() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m('\'', this.expected, new StringBuilder("expected '"));
        }
    }

    String errorMessage();
}
