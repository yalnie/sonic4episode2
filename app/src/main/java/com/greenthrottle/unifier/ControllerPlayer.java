package com.greenthrottle.unifier;

/* JADX INFO: loaded from: classes.dex */
public class ControllerPlayer {
    String m_myControllerBtAddress;
    int m_playerNumber;

    public ControllerPlayer(int r1) {
        this.m_playerNumber = r1;
    }

    public int getPlayerNumber() {
        return this.m_playerNumber;
    }

    public String getControllerBtAddress() {
        return this.m_myControllerBtAddress;
    }

    public void setControllerBtAddress(String str) {
        this.m_myControllerBtAddress = str;
    }

    public ControllerPlayer bindControllerToMe(String str) {
        setControllerBtAddress(str);
        return this;
    }
}
