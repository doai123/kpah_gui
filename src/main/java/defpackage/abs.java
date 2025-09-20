package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: KPAH_225.jar:abs.class */
public final class abs {
    public byte a;
    private ByteArrayOutputStream b;
    private DataOutputStream c;
    private ByteArrayInputStream d;
    private DataInputStream e;

    public abs() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public abs(byte b) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.a = b;
        this.b = new ByteArrayOutputStream();
        this.c = new DataOutputStream(this.b);
    }

    abs(byte b, byte[] bArr) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.a = b;
        this.d = new ByteArrayInputStream(bArr);
        this.e = new DataInputStream(this.d);
    }

    public final byte[] a() {
        return this.b.toByteArray();
    }

    public final DataInputStream b() {
        return this.e;
    }

    public final DataOutputStream c() {
        return this.c;
    }

    public final void d() {
        try {
            if (this.e != null) {
                this.e.close();
            }
            if (this.c != null) {
                this.c.close();
            }
        } catch (IOException unused) {
        }
    }
}
