package com.amazon.rabbit.android.presentation.modalmessage;

import com.amazon.rabbit.android.presentation.dialog.modal.ModalCommand;
import com.amazon.rabbit.android.presentation.dialog.modal.ModalEvent;
import com.amazon.rabbit.android.presentation.dialog.modal.ModalState;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModalContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\nH&R \u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/modalmessage/ModalContent;", "", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "getDispatcher", "()Lcom/amazon/simplex/EventDispatcher;", "setDispatcher", "(Lcom/amazon/simplex/EventDispatcher;)V", "render", "", "viewState", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalState;", "handleCommand", LocationCadenceMessageParser.KEY_COMMAND, "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalCommand;", "onDestroy", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ModalContent {
    EventDispatcher<ModalEvent> getDispatcher();

    void handleCommand(ModalCommand command);

    void onDestroy();

    void render(ModalState viewState);

    void setDispatcher(EventDispatcher<? super ModalEvent> eventDispatcher);
}
