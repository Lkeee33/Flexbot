package com.amazon.rabbit.platform.registry;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extension.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\fJ\b\u0010\u0002\u001a\u00020\u0003H&J\u001b\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ)\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u0002H\tH&¢\u0006\u0002\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/registry/Extension;", "Lcom/amazon/rabbit/platform/registry/Contribution;", "getConfiguration", "Lcom/google/gson/JsonObject;", "create", "R", "property", "", "(Ljava/lang/String;)Ljava/lang/Object;", ExifInterface.GPS_DIRECTION_TRUE, "data", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Factory", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Extension extends Contribution {

    /* JADX INFO: compiled from: Extension.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <R> R create(Extension extension, String property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return (R) Extension.super.create(property);
        }
    }

    /* JADX INFO: compiled from: Extension.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u001f\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/registry/Extension$Factory;", "R", ExifInterface.GPS_DIRECTION_TRUE, "", "create", "configuration", "Lcom/google/gson/JsonObject;", "data", "(Lcom/google/gson/JsonObject;Ljava/lang/Object;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Factory<R, T> {
        R create(JsonObject configuration, T data);
    }

    default <R> R create(String property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return (R) create(property, null);
    }

    <R, T> R create(String property, T data);

    JsonObject getConfiguration();
}
