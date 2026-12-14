package com.amazon.rabbit.android.dvic.business.photostore;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;

/* JADX INFO: compiled from: PhotoFileSystem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\bJ5\u0010\t\u001a\u00020\n\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00030\f2\u0006\u0010\r\u001a\u0002H\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H&J\b\u0010\u0017\u001a\u00020\u0013H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoFileSystem;", "", "readJson", ExifInterface.GPS_DIRECTION_TRUE, "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "filename", "", "(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;", "writeJson", "", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "item", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;Ljava/lang/String;)V", "readBytes", "", "writeBytes", "exists", "", "remove", "contentsOfDirectory", "", "directoryExists", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoFileSystem {
    List<String> contentsOfDirectory();

    boolean directoryExists();

    boolean exists(String filename);

    byte[] readBytes(String filename);

    <T> T readJson(DeserializationStrategy<? extends T> deserializer, String filename);

    void remove(String filename);

    void writeBytes(byte[] item, String filename);

    <T> void writeJson(SerializationStrategy<? super T> serializer, T item, String filename);
}
