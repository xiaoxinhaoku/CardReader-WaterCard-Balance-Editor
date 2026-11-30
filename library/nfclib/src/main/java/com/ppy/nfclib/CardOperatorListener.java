package com.ppy.nfclib;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardOperatorListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¨\u0006\u0010"}, d2 = {"Lcom/ppy/nfclib/CardOperatorListener;", "", "onCardConnected", "", "isConnected", "", "onCardPay", "onException", "code", "", "message", "", "onNfcEnable", "stateOn", "onNfcTurning", "turningOn", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public interface CardOperatorListener {

    /* JADX INFO: compiled from: CardOperatorListener.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class DefaultImpls {
        public static void onCardPay(CardOperatorListener cardOperatorListener) {
            Intrinsics.checkNotNullParameter(cardOperatorListener, "this");
        }

        public static void onNfcEnable(CardOperatorListener cardOperatorListener, boolean z) {
            Intrinsics.checkNotNullParameter(cardOperatorListener, "this");
        }

        public static void onNfcTurning(CardOperatorListener cardOperatorListener, boolean z) {
            Intrinsics.checkNotNullParameter(cardOperatorListener, "this");
        }
    }

    void onCardConnected(boolean isConnected);

    void onCardPay();

    void onException(int code, String message);

    void onNfcEnable(boolean stateOn);

    void onNfcTurning(boolean turningOn);
}
