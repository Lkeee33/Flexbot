package com.amazon.rabbit.android.app.platform.template;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.template.Template;

/* JADX INFO: compiled from: RabbitTemplate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/template/RabbitTemplate;", "Lsoftware/amazon/app/platform/presenter/template/Template;", "FullScreenTemplate", "Lcom/amazon/rabbit/android/app/platform/template/RabbitTemplate$FullScreenTemplate;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitTemplate extends Template {

    /* JADX INFO: compiled from: RabbitTemplate.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/template/RabbitTemplate$FullScreenTemplate;", "Lcom/amazon/rabbit/android/app/platform/template/RabbitTemplate;", "model", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "<init>", "(Lsoftware/amazon/app/platform/presenter/BaseModel;)V", "getModel", "()Lsoftware/amazon/app/platform/presenter/BaseModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FullScreenTemplate implements RabbitTemplate {
        public static final int $stable = 8;
        private final BaseModel model;

        public FullScreenTemplate(BaseModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }

        public static /* synthetic */ FullScreenTemplate copy$default(FullScreenTemplate fullScreenTemplate, BaseModel baseModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                baseModel = fullScreenTemplate.model;
            }
            return fullScreenTemplate.copy(baseModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BaseModel getModel() {
            return this.model;
        }

        public final FullScreenTemplate copy(BaseModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new FullScreenTemplate(model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FullScreenTemplate) && Intrinsics.areEqual(this.model, ((FullScreenTemplate) other).model);
        }

        public final BaseModel getModel() {
            return this.model;
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "FullScreenTemplate(model=" + this.model + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
