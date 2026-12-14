package com.amazon.lastmile.mobile.settings;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: SettingsFactory.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JA\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\n\b\u0000\u0010\u0004*\u0004\u0018\u00010\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u0002H\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00040\tH&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/settings/SettingsFactory;", "", "create", "Lcom/amazon/lastmile/mobile/settings/Settings;", ExifInterface.GPS_DIRECTION_TRUE, "kClass", "Lkotlin/reflect/KClass;", "defaultValue", "kSerializer", "Lkotlinx/serialization/KSerializer;", "(Lkotlin/reflect/KClass;Ljava/lang/Object;Lkotlinx/serialization/KSerializer;)Lcom/amazon/lastmile/mobile/settings/Settings;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SettingsFactory {
    <T> Settings<T> create(KClass<?> kClass, T defaultValue, KSerializer<T> kSerializer);
}
