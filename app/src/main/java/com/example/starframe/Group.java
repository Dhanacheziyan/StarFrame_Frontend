package com.example.starframe;

import java.io.Serializable;
import java.util.List;

public class Group implements Serializable {
    private String groupName;
    private List<Friend> members;
    private String whatsappInviteLink;

    public Group(String groupName, List<Friend> members) {
        this.groupName = groupName;
        this.members = members;
    }

    public String getGroupName() { return groupName; }
    public List<Friend> getMembers() { return members; }
    
    public String getWhatsappInviteLink() { return whatsappInviteLink; }
    public void setWhatsappInviteLink(String whatsappInviteLink) { this.whatsappInviteLink = whatsappInviteLink; }
}
