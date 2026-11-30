package com.ppy.nfclib.exception;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectTagException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ppy/nfclib/exception/ConnectTagException;", "Ljava/io/IOException;", "message", "", "(Ljava/lang/String;)V", "nfclib_release"}, k = 1, mv = {1, 5, 1}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class ConnectTagException extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectTagException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
