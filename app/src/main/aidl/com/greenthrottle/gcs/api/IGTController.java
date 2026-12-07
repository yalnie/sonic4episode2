/*
 * This file is auto-generated.  DO NOT MODIFY.
 * Original file: D:\\dev\\GT\\Apps\\GTGameControllerApi\\src\\com\\greenthrottle\\gcs\\api\\IGTController.aidl
 */
package com.greenthrottle.gcs.api;
public interface IGTController extends android.os.IInterface
{
/** Local-side IPC implementation stub class. */
public static abstract class Stub extends android.os.Binder implements com.greenthrottle.gcs.api.IGTController
{
private static final java.lang.String DESCRIPTOR = "com.greenthrottle.gcs.api.IGTController";
/** Construct the stub at attach it to the interface. */
public Stub()
{
this.attachInterface(this, DESCRIPTOR);
}
/**
 * Cast an IBinder object into an com.greenthrottle.gcs.api.IGTController interface,
 * generating a proxy if needed.
 */
public static com.greenthrottle.gcs.api.IGTController asInterface(android.os.IBinder obj)
{
if ((obj==null)) {
return null;
}
android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
if (((iin!=null)&&(iin instanceof com.greenthrottle.gcs.api.IGTController))) {
return ((com.greenthrottle.gcs.api.IGTController)iin);
}
return new com.greenthrottle.gcs.api.IGTController.Stub.Proxy(obj);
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
case TRANSACTION_registerCallback:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.IGTControllerCallback _arg0;
_arg0 = com.greenthrottle.gcs.api.IGTControllerCallback.Stub.asInterface(data.readStrongBinder());
this.registerCallback(_arg0);
reply.writeNoException();
return true;
}
case TRANSACTION_unregisterCallback:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.IGTControllerCallback _arg0;
_arg0 = com.greenthrottle.gcs.api.IGTControllerCallback.Stub.asInterface(data.readStrongBinder());
this.unregisterCallback(_arg0);
reply.writeNoException();
return true;
}
case TRANSACTION_startAutoconnect:
{
data.enforceInterface(DESCRIPTOR);
this.startAutoconnect();
reply.writeNoException();
return true;
}
case TRANSACTION_queryCurrentBindings:
{
data.enforceInterface(DESCRIPTOR);
this.queryCurrentBindings();
reply.writeNoException();
return true;
}
case TRANSACTION_commandSavedControllersClear:
{
data.enforceInterface(DESCRIPTOR);
this.commandSavedControllersClear();
reply.writeNoException();
return true;
}
case TRANSACTION_commandClearMRUControllersList:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
this.commandClearMRUControllersList(_arg0);
reply.writeNoException();
return true;
}
case TRANSACTION_commandSavedControllerAdd:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
this.commandSavedControllerAdd(_arg0);
reply.writeNoException();
return true;
}
case TRANSACTION_commandSavedControllerRemove:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
this.commandSavedControllerRemove(_arg0);
reply.writeNoException();
return true;
}
case TRANSACTION_querySavedControllers:
{
data.enforceInterface(DESCRIPTOR);
this.querySavedControllers();
reply.writeNoException();
return true;
}
case TRANSACTION_querySavedControllersSync:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.ControllerInfo[] _result = this.querySavedControllersSync();
reply.writeNoException();
reply.writeTypedArray(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
return true;
}
case TRANSACTION_queryMRUState:
{
data.enforceInterface(DESCRIPTOR);
this.queryMRUState();
reply.writeNoException();
return true;
}
case TRANSACTION_querySavedControllersWithBoundStatusSync:
{
data.enforceInterface(DESCRIPTOR);
com.greenthrottle.gcs.api.ControllerInfo[] _result = this.querySavedControllersWithBoundStatusSync();
reply.writeNoException();
reply.writeTypedArray(_result, android.os.Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
return true;
}
case TRANSACTION_commandEnableAutoconnect:
{
data.enforceInterface(DESCRIPTOR);
boolean _arg0;
_arg0 = (0!=data.readInt());
this.commandEnableAutoconnect(_arg0);
reply.writeNoException();
return true;
}
case TRANSACTION_queryAutoconnectEnabled:
{
data.enforceInterface(DESCRIPTOR);
this.queryAutoconnectEnabled();
reply.writeNoException();
return true;
}
case TRANSACTION_queryScan:
{
data.enforceInterface(DESCRIPTOR);
this.queryScan();
reply.writeNoException();
return true;
}
case TRANSACTION_queryRescanOnly:
{
data.enforceInterface(DESCRIPTOR);
this.queryRescanOnly();
reply.writeNoException();
return true;
}
case TRANSACTION_commandConnectController:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
java.lang.String _arg1;
_arg1 = data.readString();
boolean _arg2;
_arg2 = (0!=data.readInt());
this.commandConnectController(_arg0, _arg1, _arg2);
reply.writeNoException();
return true;
}
case TRANSACTION_commandDisconnectController:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
java.lang.String _arg1;
_arg1 = data.readString();
this.commandDisconnectController(_arg0, _arg1);
reply.writeNoException();
return true;
}
case TRANSACTION_commandDisconnectAllControllers:
{
data.enforceInterface(DESCRIPTOR);
java.lang.String _arg0;
_arg0 = data.readString();
this.commandDisconnectAllControllers(_arg0);
reply.writeNoException();
return true;
}
}
return super.onTransact(code, data, reply, flags);
}
private static class Proxy implements com.greenthrottle.gcs.api.IGTController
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
/*** PUBLIC API *//**
	 * Register callback to receive service events
	 */
@Override public void registerCallback(com.greenthrottle.gcs.api.IGTControllerCallback cb) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeStrongBinder((((cb!=null))?(cb.asBinder()):(null)));
mRemote.transact(Stub.TRANSACTION_registerCallback, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
     * Remove a previously registered callback interface.
     */
@Override public void unregisterCallback(com.greenthrottle.gcs.api.IGTControllerCallback cb) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeStrongBinder((((cb!=null))?(cb.asBinder()):(null)));
mRemote.transact(Stub.TRANSACTION_unregisterCallback, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
     * Start connecting to saved controllers.
     */
@Override public void startAutoconnect() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_startAutoconnect, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
     * Receive callbacks indicating controllers currently connected 
     */
@Override public void queryCurrentBindings() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_queryCurrentBindings, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/*** PRIVATE API *//**
     * Clear all saved controllers
     */
@Override public void commandSavedControllersClear() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_commandSavedControllersClear, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
@Override public void commandClearMRUControllersList(java.lang.String tid) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(tid);
mRemote.transact(Stub.TRANSACTION_commandClearMRUControllersList, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
     * Add saved controller
     */
@Override public void commandSavedControllerAdd(java.lang.String controller_bt_address) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(controller_bt_address);
mRemote.transact(Stub.TRANSACTION_commandSavedControllerAdd, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
     * Remove saved controller
     */
@Override public void commandSavedControllerRemove(java.lang.String controller_bt_address) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(controller_bt_address);
mRemote.transact(Stub.TRANSACTION_commandSavedControllerRemove, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
  	 * Enumerate saved controllers
  	 */
@Override public void querySavedControllers() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_querySavedControllers, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
@Override public com.greenthrottle.gcs.api.ControllerInfo[] querySavedControllersSync() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
com.greenthrottle.gcs.api.ControllerInfo[] _result;
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_querySavedControllersSync, _data, _reply, 0);
_reply.readException();
_result = _reply.createTypedArray(com.greenthrottle.gcs.api.ControllerInfo.CREATOR);
}
finally {
_reply.recycle();
_data.recycle();
}
return _result;
}
@Override public void queryMRUState() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_queryMRUState, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
  	 * Enumerate saved controllers along with bound status.
  	 * Bound controllers will be returned with status as ControllerInfo.ControllerState.CONNECTED_BOUND.
  	 * Other controllers will be returned with status as ControllerInfo.ControllerState.DISCONNECTED.
  	 */
@Override public com.greenthrottle.gcs.api.ControllerInfo[] querySavedControllersWithBoundStatusSync() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
com.greenthrottle.gcs.api.ControllerInfo[] _result;
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_querySavedControllersWithBoundStatusSync, _data, _reply, 0);
_reply.readException();
_result = _reply.createTypedArray(com.greenthrottle.gcs.api.ControllerInfo.CREATOR);
}
finally {
_reply.recycle();
_data.recycle();
}
return _result;
}
/**
     * Start or stop automatically connecting to saved controllers 
     */
@Override public void commandEnableAutoconnect(boolean enable) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeInt(((enable)?(1):(0)));
mRemote.transact(Stub.TRANSACTION_commandEnableAutoconnect, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
@Override public void queryAutoconnectEnabled() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_queryAutoconnectEnabled, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/** the following commands require autoconnect to be disabled *//**
     * Start BT discovery for new controllers
     */
@Override public void queryScan() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_queryScan, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
@Override public void queryRescanOnly() throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
mRemote.transact(Stub.TRANSACTION_queryRescanOnly, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
   	 * Connect to a controller with given BT address
   	 */
@Override public void commandConnectController(java.lang.String tid, java.lang.String controller_bt_address, boolean save) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(tid);
_data.writeString(controller_bt_address);
_data.writeInt(((save)?(1):(0)));
mRemote.transact(Stub.TRANSACTION_commandConnectController, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/** 
     * Disconnect from controller with given BT address
     */
@Override public void commandDisconnectController(java.lang.String tid, java.lang.String controller_bt_address) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(tid);
_data.writeString(controller_bt_address);
mRemote.transact(Stub.TRANSACTION_commandDisconnectController, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
/**
     * Disconnect from all controllers
     */
@Override public void commandDisconnectAllControllers(java.lang.String tid) throws android.os.RemoteException
{
android.os.Parcel _data = android.os.Parcel.obtain();
android.os.Parcel _reply = android.os.Parcel.obtain();
try {
_data.writeInterfaceToken(DESCRIPTOR);
_data.writeString(tid);
mRemote.transact(Stub.TRANSACTION_commandDisconnectAllControllers, _data, _reply, 0);
_reply.readException();
}
finally {
_reply.recycle();
_data.recycle();
}
}
}
static final int TRANSACTION_registerCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
static final int TRANSACTION_unregisterCallback = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
static final int TRANSACTION_startAutoconnect = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
static final int TRANSACTION_queryCurrentBindings = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
static final int TRANSACTION_commandSavedControllersClear = (android.os.IBinder.FIRST_CALL_TRANSACTION + 4);
static final int TRANSACTION_commandClearMRUControllersList = (android.os.IBinder.FIRST_CALL_TRANSACTION + 5);
static final int TRANSACTION_commandSavedControllerAdd = (android.os.IBinder.FIRST_CALL_TRANSACTION + 6);
static final int TRANSACTION_commandSavedControllerRemove = (android.os.IBinder.FIRST_CALL_TRANSACTION + 7);
static final int TRANSACTION_querySavedControllers = (android.os.IBinder.FIRST_CALL_TRANSACTION + 8);
static final int TRANSACTION_querySavedControllersSync = (android.os.IBinder.FIRST_CALL_TRANSACTION + 9);
static final int TRANSACTION_queryMRUState = (android.os.IBinder.FIRST_CALL_TRANSACTION + 10);
static final int TRANSACTION_querySavedControllersWithBoundStatusSync = (android.os.IBinder.FIRST_CALL_TRANSACTION + 11);
static final int TRANSACTION_commandEnableAutoconnect = (android.os.IBinder.FIRST_CALL_TRANSACTION + 12);
static final int TRANSACTION_queryAutoconnectEnabled = (android.os.IBinder.FIRST_CALL_TRANSACTION + 13);
static final int TRANSACTION_queryScan = (android.os.IBinder.FIRST_CALL_TRANSACTION + 14);
static final int TRANSACTION_queryRescanOnly = (android.os.IBinder.FIRST_CALL_TRANSACTION + 15);
static final int TRANSACTION_commandConnectController = (android.os.IBinder.FIRST_CALL_TRANSACTION + 16);
static final int TRANSACTION_commandDisconnectController = (android.os.IBinder.FIRST_CALL_TRANSACTION + 17);
static final int TRANSACTION_commandDisconnectAllControllers = (android.os.IBinder.FIRST_CALL_TRANSACTION + 18);
}
/*** PUBLIC API *//**
	 * Register callback to receive service events
	 */
public void registerCallback(com.greenthrottle.gcs.api.IGTControllerCallback cb) throws android.os.RemoteException;
/**
     * Remove a previously registered callback interface.
     */
public void unregisterCallback(com.greenthrottle.gcs.api.IGTControllerCallback cb) throws android.os.RemoteException;
/**
     * Start connecting to saved controllers.
     */
public void startAutoconnect() throws android.os.RemoteException;
/**
     * Receive callbacks indicating controllers currently connected 
     */
public void queryCurrentBindings() throws android.os.RemoteException;
/*** PRIVATE API *//**
     * Clear all saved controllers
     */
public void commandSavedControllersClear() throws android.os.RemoteException;
public void commandClearMRUControllersList(java.lang.String tid) throws android.os.RemoteException;
/**
     * Add saved controller
     */
public void commandSavedControllerAdd(java.lang.String controller_bt_address) throws android.os.RemoteException;
/**
     * Remove saved controller
     */
public void commandSavedControllerRemove(java.lang.String controller_bt_address) throws android.os.RemoteException;
/**
  	 * Enumerate saved controllers
  	 */
public void querySavedControllers() throws android.os.RemoteException;
public com.greenthrottle.gcs.api.ControllerInfo[] querySavedControllersSync() throws android.os.RemoteException;
public void queryMRUState() throws android.os.RemoteException;
/**
  	 * Enumerate saved controllers along with bound status.
  	 * Bound controllers will be returned with status as ControllerInfo.ControllerState.CONNECTED_BOUND.
  	 * Other controllers will be returned with status as ControllerInfo.ControllerState.DISCONNECTED.
  	 */
public com.greenthrottle.gcs.api.ControllerInfo[] querySavedControllersWithBoundStatusSync() throws android.os.RemoteException;
/**
     * Start or stop automatically connecting to saved controllers 
     */
public void commandEnableAutoconnect(boolean enable) throws android.os.RemoteException;
public void queryAutoconnectEnabled() throws android.os.RemoteException;
/** the following commands require autoconnect to be disabled *//**
     * Start BT discovery for new controllers
     */
public void queryScan() throws android.os.RemoteException;
public void queryRescanOnly() throws android.os.RemoteException;
/**
   	 * Connect to a controller with given BT address
   	 */
public void commandConnectController(java.lang.String tid, java.lang.String controller_bt_address, boolean save) throws android.os.RemoteException;
/** 
     * Disconnect from controller with given BT address
     */
public void commandDisconnectController(java.lang.String tid, java.lang.String controller_bt_address) throws android.os.RemoteException;
/**
     * Disconnect from all controllers
     */
public void commandDisconnectAllControllers(java.lang.String tid) throws android.os.RemoteException;
}
