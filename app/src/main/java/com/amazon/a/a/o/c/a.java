package com.amazon.a.a.o.c;

import com.amazon.a.a.o.c;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: Serializer.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f112a = new c("Serializer");

    public static String a(Serializable serializable) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        if (serializable == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                try {
                    objectOutputStream.writeObject(serializable);
                    String strA = com.amazon.c.a.a.c.a(byteArrayOutputStream.toByteArray());
                    com.amazon.a.a.o.a.a(objectOutputStream);
                    return strA;
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream2 = objectOutputStream;
                    com.amazon.a.a.o.a.a(objectOutputStream2);
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                if (c.b) {
                    f112a.b("Could not serialize object: " + serializable, e);
                }
                com.amazon.a.a.o.a.a(objectOutputStream);
                return null;
            }
        } catch (IOException e2) {
            e = e2;
            objectOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            com.amazon.a.a.o.a.a(objectOutputStream2);
            throw th;
        }
    }

    public static <T> T a(String str) throws Throwable {
        ObjectInputStream objectInputStream;
        Object obj;
        InputStream inputStream = (T) null;
        if (str != null && str.length() != 0) {
            try {
                try {
                    try {
                        objectInputStream = new ObjectInputStream(new ByteArrayInputStream(com.amazon.c.a.a.c.c(str.getBytes())));
                        try {
                            obj = (T) objectInputStream.readObject();
                        } catch (Exception e) {
                            e = e;
                            obj = inputStream;
                            if (c.b) {
                                f112a.b("Could not read object from string: " + str, e);
                                obj = inputStream;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        objectInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        com.amazon.a.a.o.a.a(inputStream);
                        throw th;
                    }
                    com.amazon.a.a.o.a.a(objectInputStream);
                    return (T) obj;
                } catch (IOException e3) {
                    if (c.b) {
                        f112a.b("Could not decode string", e3);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = (T) objectInputStream;
            }
        }
        return null;
    }
}
