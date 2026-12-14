package com.amazon.coral.annotation.converters;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.coral.annotation.customtrait.IValueConverter;
import com.amazonaws.services.s3.model.InstructionFileId;

/* JADX INFO: loaded from: classes23.dex */
public abstract class AwsErrorTypeFieldConverterBase implements IValueConverter<Boolean, String> {
    private final Class<? extends Enum> _errorTypeClass;

    public AwsErrorTypeFieldConverterBase(Class<? extends Enum> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("errorTypeClass cannot be null");
        }
        this._errorTypeClass = cls;
    }

    @Override // com.amazon.coral.annotation.customtrait.IValueConverter
    public String convert(Boolean bool) {
        return Exif$$ExternalSyntheticOutline0.m(this._errorTypeClass.getName(), InstructionFileId.DOT, bool.booleanValue() ? "Sender" : "Receiver");
    }
}
