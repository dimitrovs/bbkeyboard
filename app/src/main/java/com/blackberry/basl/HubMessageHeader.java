package com.blackberry.basl;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes.dex */
class HubMessageHeader {
    private final HubMessageID mHubMessageID;
    private final long mState;
    private final long mTimestamp;

    protected HubMessageHeader(long j, HubMessage.Profile profile, long j2, long j3) {
        Preconditions.checkArgument(j >= 0);
        Preconditions.checkArgument(j2 >= 0);
        this.mHubMessageID = new HubMessageID(j, profile);
        this.mTimestamp = j2;
        this.mState = j3;
    }

    protected HubMessageHeader(HubMessageID hubMessageID, long j, long j2) {
        Preconditions.checkNotNull(hubMessageID);
        Preconditions.checkArgument(hubMessageID.getID() >= 0);
        Preconditions.checkArgument(j >= 0);
        this.mHubMessageID = hubMessageID;
        this.mTimestamp = j;
        this.mState = j2;
    }

    protected HubMessageID getHubMessageID() {
        return this.mHubMessageID;
    }

    protected long getTimestamp() {
        return this.mTimestamp;
    }

    protected long getState() {
        return this.mState;
    }

    protected boolean isFullyDownloaded() {
        return (this.mState & 281474976710656L) == 281474976710656L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HubMessageHeader hubMessageHeader = (HubMessageHeader) obj;
        return this.mHubMessageID.getID() == hubMessageHeader.mHubMessageID.getID() && this.mHubMessageID.getProfile() == hubMessageHeader.mHubMessageID.getProfile() && this.mTimestamp == hubMessageHeader.mTimestamp && this.mState == hubMessageHeader.mState;
    }

    public int hashCode() {
        return (((((Longs.hashCode(this.mHubMessageID.getID()) * 31) + Ints.hashCode(this.mHubMessageID.getProfile().getIntValue())) * 31) + Longs.hashCode(this.mTimestamp)) * 31) + Longs.hashCode(this.mState);
    }

    public String toString() {
        return "HubMessageHeader{ID=" + this.mHubMessageID.getID() + ", profile=" + this.mHubMessageID.getProfile().getStringValue() + ", timestamp=" + this.mTimestamp + ", state=" + this.mState + "}";
    }
}
