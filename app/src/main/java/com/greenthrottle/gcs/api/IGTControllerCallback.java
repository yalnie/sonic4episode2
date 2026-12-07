package com.greenthrottle.gcs.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IGTControllerCallback extends IInterface {
    void commandAck(String str, String str2) throws RemoteException;

    void controllerEvent(ControllerEvent controllerEvent) throws RemoteException;

    void controllerInfo(ControllerInfo[] controllerInfoArr) throws RemoteException;

    void serviceStatusUpdateEvent(ServiceStatusEvent serviceStatusEvent) throws RemoteException;

    public static abstract class Stub extends Binder implements IGTControllerCallback {
        private static final String DESCRIPTOR = "com.greenthrottle.gcs.api.IGTControllerCallback";
        static final int TRANSACTION_commandAck = 4;
        static final int TRANSACTION_controllerEvent = 2;
        static final int TRANSACTION_controllerInfo = 3;
        static final int TRANSACTION_serviceStatusUpdateEvent = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IGTControllerCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGTControllerCallback)) {
                return (IGTControllerCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int r5, Parcel parcel, Parcel parcel2, int r8) throws RemoteException {
            if (r5 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                serviceStatusUpdateEvent(parcel.readInt() != 0 ? ServiceStatusEvent.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (r5 == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                controllerEvent(parcel.readInt() != 0 ? ControllerEvent.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (r5 == 3) {
                parcel.enforceInterface(DESCRIPTOR);
                controllerInfo((ControllerInfo[]) parcel.createTypedArray(ControllerInfo.CREATOR));
                return true;
            }
            if (r5 == 4) {
                parcel.enforceInterface(DESCRIPTOR);
                commandAck(parcel.readString(), parcel.readString());
                return true;
            }
            if (r5 == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            return super.onTransact(r5, parcel, parcel2, r8);
        }

        private static class Proxy implements IGTControllerCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.greenthrottle.gcs.api.IGTControllerCallback
            public void serviceStatusUpdateEvent(ServiceStatusEvent serviceStatusEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (serviceStatusEvent != null) {
                        parcelObtain.writeInt(1);
                        serviceStatusEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.greenthrottle.gcs.api.IGTControllerCallback
            public void controllerEvent(ControllerEvent controllerEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (controllerEvent != null) {
                        parcelObtain.writeInt(1);
                        controllerEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.greenthrottle.gcs.api.IGTControllerCallback
            public void controllerInfo(ControllerInfo[] controllerInfoArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeTypedArray(controllerInfoArr, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.greenthrottle.gcs.api.IGTControllerCallback
            public void commandAck(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
