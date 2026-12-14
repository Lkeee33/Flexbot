package com.amazon.lastmile.mobile.workflow.migration;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.eva.core.config.secsv2.model.Keys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: JsonAdapter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 -2\u00020\u0001:\u0001-J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H&J\f\u0010\u0005\u001a\u00060\u0001j\u0002`\u0006H\u0016J\u0014\u0010\u0007\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\b\u001a\u00020\tH&J\u0014\u0010\n\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u000bH&J\u0014\u0010\f\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0004H&J$\u0010\r\u001a\u00060\u0001j\u0002`\u00062\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0001j\u0002`\u00060\u000fH&J\u001e\u0010\u0010\u001a\u00060\u0001j\u0002`\u00062\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00060\u0012H&J\u0014\u0010\u0013\u001a\u00020\u000b2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&J\u0016\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&J$\u0010\u0018\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00062\n\u0010\b\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\u0019\u001a\u00020\u0004H&J$\u0010\u0018\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00062\n\u0010\b\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\u001a\u001a\u00020\u001bH&J,\u0010\u001c\u001a\u00060\u0001j\u0002`\u00062\n\u0010\r\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\u0019\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&J,\u0010\u001c\u001a\u00060\u0001j\u0002`\u00062\n\u0010\u0010\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&J2\u0010\u001d\u001a\u00020\u001e2\n\u0010\b\u001a\u00060\u0001j\u0002`\u00062\u001c\u0010\u001f\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u0001j\u0002`\u0006\u0012\u0004\u0012\u00020\u001e0 H&J\u001e\u0010!\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00060\"2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H&J1\u0010#\u001a\u00060\u0001j\u0002`\u0006\"\b\b\u0000\u0010$*\u00020\u00012\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H$0&2\u0006\u0010\b\u001a\u0002H$H\u0016¢\u0006\u0002\u0010'J1\u0010(\u001a\u0002H$\"\b\b\u0000\u0010$*\u00020\u00012\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H$0&2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H\u0016¢\u0006\u0002\u0010'J+\u0010#\u001a\u00060\u0001j\u0002`\u0006\"\b\b\u0000\u0010$*\u00020\u00012\u0006\u0010%\u001a\u00020)2\u0006\u0010\b\u001a\u0002H$H\u0016¢\u0006\u0002\u0010*J+\u0010(\u001a\u0002H$\"\b\b\u0000\u0010$*\u00020\u00012\u0006\u0010%\u001a\u00020)2\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H\u0016¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0001j\u0002`\u0006H\u0016J\u0014\u0010,\u001a\u00060\u0001j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/JsonAdapter;", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "Lcom/amazon/lastmile/mobile/workflow/migration/JsonPath;", "", "null", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonElement;", InquiryField.FloatField.TYPE2, "value", "", Keys.BOOL, "", "string", "obj", "members", "", "array", "elements", "", "isNull", "asNumber", "asBool", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "asString", "get", "name", "index", "", "set", "forEach", "", "action", "Lkotlin/Function2;", "iterable", "", "toJsonElement", ExifInterface.GPS_DIRECTION_TRUE, "type", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "fromJsonElement", "Lkotlin/reflect/KType;", "(Lkotlin/reflect/KType;Ljava/lang/Object;)Ljava/lang/Object;", "toString", "fromString", "Companion", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface JsonAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: JsonAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/migration/JsonAdapter$Companion;", "", "<init>", "()V", "instance", "Lcom/amazon/lastmile/mobile/workflow/migration/JsonAdapter;", "getInstance", "()Lcom/amazon/lastmile/mobile/workflow/migration/JsonAdapter;", "setInstance", "(Lcom/amazon/lastmile/mobile/workflow/migration/JsonAdapter;)V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static JsonAdapter instance;

        private Companion() {
        }

        public final JsonAdapter getInstance() {
            JsonAdapter jsonAdapter = instance;
            if (jsonAdapter != null) {
                return jsonAdapter;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }

        public final void setInstance(JsonAdapter jsonAdapter) {
            Intrinsics.checkNotNullParameter(jsonAdapter, "<set-?>");
            instance = jsonAdapter;
        }
    }

    /* JADX INFO: compiled from: JsonAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T> T fromJsonElement(JsonAdapter jsonAdapter, KClass<T> type, Object value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return (T) JsonAdapter.super.fromJsonElement(type, value);
        }

        @Deprecated
        public static <T> T fromJsonElement(JsonAdapter jsonAdapter, KType type, Object value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return (T) JsonAdapter.super.fromJsonElement(type, value);
        }

        @Deprecated
        public static Object fromString(JsonAdapter jsonAdapter, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return JsonAdapter.super.fromString(value);
        }

        @Deprecated
        /* JADX INFO: renamed from: null, reason: not valid java name */
        public static Object m13607null(JsonAdapter jsonAdapter) {
            return JsonAdapter.super.mo13606null();
        }

        @Deprecated
        public static <T> Object toJsonElement(JsonAdapter jsonAdapter, KClass<T> type, T value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return JsonAdapter.super.toJsonElement(type, value);
        }

        @Deprecated
        public static <T> Object toJsonElement(JsonAdapter jsonAdapter, KType type, T value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return JsonAdapter.super.toJsonElement(type, value);
        }

        @Deprecated
        public static String toString(JsonAdapter jsonAdapter, Object value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return JsonAdapter.super.toString(value);
        }
    }

    Object array(List<? extends Object> elements);

    Boolean asBool(Object value);

    Number asNumber(Object value);

    String asString(Object value);

    Object bool(boolean value);

    void forEach(Object value, Function2<? super String, Object, Unit> action);

    default <T> T fromJsonElement(KClass<T> type, Object value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        throw new NotImplementedError(0);
    }

    default <T> T fromJsonElement(KType type, Object value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        throw new NotImplementedError(0);
    }

    default Object fromString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new NotImplementedError(0);
    }

    Object get(Object value, int index);

    Object get(Object value, String name);

    boolean isNull(Object value);

    Iterable<Object> iterable(Object value);

    /* JADX INFO: renamed from: null, reason: not valid java name */
    default Object mo13606null() {
        throw new NotImplementedError(0);
    }

    Object number(Number value);

    Object obj(Map<String, ? extends Object> members);

    JsonPath path(String path);

    Object set(Object array, int index, Object value);

    Object set(Object obj, String name, Object value);

    Object string(String value);

    default <T> Object toJsonElement(KClass<T> type, T value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        throw new NotImplementedError(0);
    }

    default <T> Object toJsonElement(KType type, T value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        throw new NotImplementedError(0);
    }

    default String toString(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new NotImplementedError(0);
    }
}
