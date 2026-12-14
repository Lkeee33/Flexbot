package kotlinx.datetime.format;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.internal.format.AppendableFormatStructure;

/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LocalDateTimeFormatKt {
    private static final Lazy ISO_DATETIME$delegate = LazyKt.lazy(new Function0<LocalDateTimeFormat>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(DateTimeFormatBuilder.WithDateTime withDateTime) {
                DateTimeFormatBuilder.WithDateTime build = withDateTime;
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.date(LocalDateFormatKt.getISO_DATE());
                DateTimeFormatBuilderKt.alternativeParsing(build, new Function1[]{new Function1<DateTimeFormatBuilder.WithDateTime, Unit>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt.ISO_DATETIME.2.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DateTimeFormatBuilder.WithDateTime withDateTime2) {
                        DateTimeFormatBuilder.WithDateTime alternativeParsing = withDateTime2;
                        Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                        DateTimeFormatBuilderKt.m22954char(alternativeParsing, 't');
                        return Unit.INSTANCE;
                    }
                }}, new Function1<DateTimeFormatBuilder.WithDateTime, Unit>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt.ISO_DATETIME.2.1.2
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DateTimeFormatBuilder.WithDateTime withDateTime2) {
                        DateTimeFormatBuilder.WithDateTime alternativeParsing = withDateTime2;
                        Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                        DateTimeFormatBuilderKt.m22954char(alternativeParsing, 'T');
                        return Unit.INSTANCE;
                    }
                });
                build.time(LocalTimeFormatKt.getISO_TIME());
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final LocalDateTimeFormat invoke() {
            LocalDateTimeFormat.Companion companion = LocalDateTimeFormat.Companion;
            AnonymousClass1 block = AnonymousClass1.INSTANCE;
            companion.getClass();
            Intrinsics.checkNotNullParameter(block, "block");
            LocalDateTimeFormat.Builder builder = new LocalDateTimeFormat.Builder(new AppendableFormatStructure());
            block.invoke(builder);
            return new LocalDateTimeFormat(AbstractDateTimeFormatBuilder.DefaultImpls.build(builder));
        }
    });
    private static final IncompleteLocalDateTime emptyIncompleteLocalDateTime = new IncompleteLocalDateTime(0);

    public static final LocalDateTimeFormat getISO_DATETIME() {
        return (LocalDateTimeFormat) ISO_DATETIME$delegate.getValue();
    }
}
