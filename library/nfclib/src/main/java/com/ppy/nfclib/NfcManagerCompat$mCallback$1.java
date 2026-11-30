package com.ppy.nfclib;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.ppy.nfclib.exception.ConnectTagException;
import com.ppy.nfclib.exception.ExceptionConstant;
import com.ppy.nfclib.util.Util;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcManagerCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0014\u0010\u0006\u001a\u00020\u00032\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/ppy/nfclib/NfcManagerCompat$mCallback$1", "Lcom/ppy/nfclib/CardReaderInnerCallback;", "onCardConnected", "", "isConnected", "", "onException", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onNfcNotEnable", "onNfcNotExit", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class NfcManagerCompat$mCallback$1 implements CardReaderInnerCallback {
    final /* synthetic */ NfcManagerCompat this$0;

    NfcManagerCompat$mCallback$1(NfcManagerCompat nfcManagerCompat) {
        this.this$0 = nfcManagerCompat;
    }

    @Override // com.ppy.nfclib.CardReaderInnerCallback
    public void onNfcNotExit() {
        CardOperatorListener cardOperatorListener = this.this$0.getCardOperatorListener();
        if (cardOperatorListener == null) {
            return;
        }
        String str = ExceptionConstant.INSTANCE.getMNFCException$nfclib_release().get(0);
        Intrinsics.checkNotNullExpressionValue(str, "ExceptionConstant.mNFCEx…ionConstant.NFC_NOT_EXIT)");
        cardOperatorListener.onException(0, str);
    }

    @Override // com.ppy.nfclib.CardReaderInnerCallback
    public void onNfcNotEnable() {
        CardOperatorListener cardOperatorListener = this.this$0.getCardOperatorListener();
        if (cardOperatorListener == null) {
            return;
        }
        String str = ExceptionConstant.INSTANCE.getMNFCException$nfclib_release().get(1);
        Intrinsics.checkNotNullExpressionValue(str, "ExceptionConstant.mNFCEx…nConstant.NFC_NOT_ENABLE)");
        cardOperatorListener.onException(1, str);
    }

    @Override // com.ppy.nfclib.CardReaderInnerCallback
    public void onCardConnected(boolean isConnected) {
        CardOperatorListener cardOperatorListener = this.this$0.getCardOperatorListener();
        if (cardOperatorListener == null) {
            return;
        }
        cardOperatorListener.onCardConnected(isConnected);
    }

    @Override // com.ppy.nfclib.CardReaderInnerCallback
    public void onException(final Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Util.MainThreadExecutor mainThreadExecutor = new Util.MainThreadExecutor();
        final NfcManagerCompat nfcManagerCompat = this.this$0;
        mainThreadExecutor.execute(new Runnable() { // from class: com.ppy.nfclib.NfcManagerCompat$mCallback$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NfcManagerCompat$mCallback$1.m164onException$lambda0(exception, nfcManagerCompat);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onException$lambda-0, reason: not valid java name */
    public static final void m164onException$lambda0(Exception exception, NfcManagerCompat this$0) {
        CardOperatorListener cardOperatorListener;
        Intrinsics.checkNotNullParameter(exception, "$exception");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!(exception instanceof ConnectTagException) || (cardOperatorListener = this$0.getCardOperatorListener()) == null) {
            return;
        }
        String message = exception.getMessage();
        Intrinsics.checkNotNull(message);
        cardOperatorListener.onException(2, message);
    }
}
