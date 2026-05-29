package com.example.starframe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChatManager {
    private static ChatManager instance;
    private Map<String, List<ChatMessage>> histories;

    private ChatManager() {
        histories = new HashMap<>();
    }

    public static synchronized ChatManager getInstance() {
        if (instance == null) {
            instance = new ChatManager();
        }
        return instance;
    }

    public List<ChatMessage> getHistory(String friendName) {
        if (!histories.containsKey(friendName)) {
            List<ChatMessage> list = new ArrayList<>();
            // Check if this is a group chat
            if (friendName.toLowerCase().contains("community") || 
                friendName.toLowerCase().contains("group") || 
                friendName.toLowerCase().contains("circle") ||
                friendName.toLowerCase().contains("starframe")) {
                
                list.add(new ChatMessage("Welcome to the StarFrame Project group! Use this space to coordinate scene setups, share blocking blueprints, and collaborate on scripts.", false, "System"));
                list.add(new ChatMessage("Hi team! I'm working on the opening shot block. Should we start with a slow track-in master shot or jump straight to OTS dialog coverage?", false, "vijay"));
                list.add(new ChatMessage("I recommend a wide master shot first to establish the standoff spacing. I've designed a layout for that.", false, "dhanush"));
                
                // Add a pre-populated filmmaker blueprint card!
                ChatMessage sharedAsset = new ChatMessage("standoff", "Dramatic Standoff Wide", false);
                sharedAsset.setSenderName("dhanush");
                list.add(sharedAsset);
                
                list.add(new ChatMessage("Excellent standoff preset. Let's make sure the table barrier doesn't violate actor sightlines.", false, "madesh"));
            } else {
                // Populate initial standard mutual follower messages
                list.add(new ChatMessage("Hi! Did you look at the screenplay pacing of Act 1?", false));
                list.add(new ChatMessage("Yes, I think the transition to Act 2 is very clean.", true));
                list.add(new ChatMessage("Awesome. Let's schedule a staging session on the StarFrame Staging Board to block the camera cuts.", false));
            }
            histories.put(friendName, list);
        }
        return histories.get(friendName);
    }

    public void addMessage(String friendName, ChatMessage message) {
        getHistory(friendName).add(message);
    }
}
