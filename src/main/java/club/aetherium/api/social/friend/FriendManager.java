package club.aetherium.api.social.friend;

import lombok.Getter;

import java.util.HashSet;
import java.util.stream.Collectors;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Getter
public final class FriendManager {
    private final HashSet<Friend> friends = new HashSet<>();

    public FriendManager() {
        // TODO Implement Friend System
        // TODO Connect to HTTP server to retrieve friends.
    }

    public HashSet<Friend> getOnlineFriends() {
        return (HashSet<Friend>) friends.stream().filter(Friend::isOnline).collect(Collectors.toSet());
    }
}