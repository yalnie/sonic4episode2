/*
 * This file is auto-generated.  DO NOT MODIFY.
 * Original file: D:\\dev\\GT\\Apps\\GTGameControllerApi\\src\\com\\greenthrottle\\gcs\\api\\IGTControllerCallback.aidl
 */
package com.greenthrottle.gcs.api;
/**
 * Receives controller events
 */
public interface IGTControllerCallback extends android.os.IInterface
{
/** Local-side IPC implementation stub class. */
public static abstract class Stub extends android.os.Binder implements com.greenthrottle.gcs.api.IGTControllerCallback
{
private static final java.lang.String DESCRIPTOR = "com.greenthrottle.gcs.api.IGTControllerCallback";
/** Construct the stub at attach it to the interface. */
public Stub()
{
this.attachInterface(this, DESCRIPTOR);
}
/**
 * Cast an IBinder object into an com.greenthrottle.gcs.api.IGTControllerCallback interface,
 * generating a proxy if needed.
 */
public static com.greenthrottle.gcs.api.IGTControllerCallback asInterface(android.os.IBinder obj)
{
if ((obj==null)) {
return null;
}
android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
if (((iin!=null)&&(iin instanceof com.greenthrottle.gcs.api.IGTControllerCallback))) {
return ((com.greenthrottle.gcs.api.IGTControllerCallback)iin);
}
return new com.greenthrottle.gcs.api.IGTControllerCallback.Stub.Proxy(obj);
}
@Override public android.os.IBinder asBinder()
{
return this;
}
@Override public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException
{
switch (code)
{
case INTERFACE_TRANSACTION:
{
reply.writeString(DESCRIPTOR);
return true;
}
case TRANSACTION_serviceStatusUpdateEvent:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.ServiceStatusEvent _arg0;
if ((0!=data.readInt())) {
_arg0 = com.greenthrottle.gcs.api.ServiceStatusEvent.CREATOR.createFromParcel(data);
}
else {
_arg0 = null;
}
this.serviceStatusUpdateEvent(_arg0);
return true;
}
case TRANSACTION_controllerEvent:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.ControllerEvent _arg0;
if ((0!=data.readInt())) {
_arg0 = com.greenthrottle.gcs.api.ControllerEvent.CREATOR.createFromParcel(data);
}
else {
_arg0 = null;
}
this.controllerEvent(_arg0);
return true;
}
case TRANSACTION_controllerInfo:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.ControllerInfo[] _arg0;
_arg0 = data.createTypedArray(com.greenthrottle.gcs.api.ControllerInfo.CREATOR);
this.controllerInfo(_arg0);
return true;
}
case TRANSACTION_commandAck:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
java.lang.String _arg1;
_arg1 = data.readString();
this.commandAck(_arg0, _arg1);
return true;
}
}
return super.onTransact(code, data, reply, flags);
}
private static class Proxy implements com.greenthrottle.gcs.api.IGTControllerCallback
{
private android.os.IBinder mRemote;
Proxy(android.os.IBinder remote)
{
mRemote = remote;
}
@Override public android.os.IBinder asBinder()
{
return mRemote;
}
public java.lang.String getInterfaceDescriptor()
{
return DESCRIPTOR;
}
/**
	 * Receives events related to controller connect, disconnect
	 */
@Override public void serviceStatusUpdateEvent(com.greenthrottle.gcs.api.ServiceStatusEvent e) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
if ((e!=null)) {
_data.writeInt(1);
e.writeToParcel(_data, 0);
}
else {
_data.writeInt(0);
}
mRemote.transact(Stub.TRANSACTION_serviceStatusUpdateEvent, _data, null, android.os.IBinder.FLAG_ONEWAY);
}
finally {
_data.recycle();
}
}
/**
	 * Receives input events as they occur on a controller
	 */
@Override public void controllerEvent(com.greenthrottle.gcs.api.ControllerEvent e) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
if ((e!=null)) {
_data.writeInt(1);
e.writeToParcel(_data, 0);
}
else {
_data.writeInt(0);
}
mRemote.transact(Stub.TRANSACTION_controllerEvent, _data, null, android.os.IBinder.FLAG_ONEWAY);
}
finally {
_data.recycle();
}
}
/**
	 * Receives information about a controller
	 */
@Override public void controllerInfo(com.greenthrottle.gcs.api.ControllerInfo[] ia) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeTypedArray(ia, 0);
mRemote.transact(Stub.TRANSACTION_controllerInfo, _data, null, android.os.IBinder.FLAG_ONEWAY);
}
finally {
_data.recycle();
}
}
@Override public void commandAck(java.lang.String response, java.lang.String extended_response) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(response);
_data.writeString(extended_response);
mRemote.transact(Stub.TRANSACTION_commandAck, _data, null, android.os.IBinder.FLAG_ONEWAY);
}
finally {
_data.recycle();
}
}
}
static final int TRANSACTION_serviceStatusUpdateEvent = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
static final int TRANSACTION_controllerEvent = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
static final int TRANSACTION_controllerInfo = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
static final int TRANSACTION_commandAck = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
}
/**
	 * Receives events related to controller connect, disconnect
	 */
public void serviceStatusUpdateEvent(com.greenthrottle.gcs.api.ServiceStatusEvent e) throws android.os.RemoteException;
/**
	 * Receives input events as they occur on a controller
	 */
public void controllerEvent(com.greenthrottle.gcs.api.ControllerEvent e) throws android.os.RemoteException;
/**
	 * Receives information about a controller
	 */
public void controllerInfo(com.greenthrottle.gcs.api.ControllerInfo[] ia) throws android.os.RemoteException;
public void commandAck(java.lang.String response, java.lang.String extended_response) throws android.os.RemoteException;
}
